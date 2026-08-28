package com.blackwoodhart.portal;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Desktop;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalTime;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public final class LegacyPortalPanel extends JPanel implements AutoCloseable {
  private static final List<Path> CORPUS_ROOTS =
      List.of(
          Path.of("assets", "sample-corpus"),
          Path.of("..", "assets", "sample-corpus"),
          Path.of("..", "..", "assets", "sample-corpus"));
  private static final List<PortalDocument> PORTAL_DOCUMENTS =
      List.of(
          new PortalDocument(
              "Harborline MSA (incoming)",
              "documents/harborline-msa-v1.md",
              "clients/CL-118/matters/MAT-2026-0417/incoming/harborline-msa-v1.md"),
          new PortalDocument(
              "Harborline proposed redlines",
              "redlines/harborline-proposed-redlines.md",
              "clients/CL-118/matters/MAT-2026-0417/work-product/harborline-proposed-redlines.md"),
          new PortalDocument(
              "Redwood managed services (executed)",
              "documents/redwood-managed-services.md",
              "clients/CL-118/matters/MAT-2024-0615/executed/redwood-managed-services.md"),
          new PortalDocument(
              "ClearSpan cloud MSA (executed)",
              "documents/clearspan-cloud-msa.md",
              "clients/CL-118/matters/MAT-2023-0440/executed/clearspan-cloud-msa.md"),
          new PortalDocument(
              "Atlas services MSA (executed)",
              "documents/atlas-services-msa.md",
              "clients/CL-093/matters/MAT-2021-0318/executed/atlas-services-msa.md"),
          new PortalDocument(
              "Vantage DPA (executed)",
              "documents/vantage-dpa.md",
              "clients/CL-072/matters/MAT-2020-0774/executed/vantage-dpa.md"),
          new PortalDocument(
              "Orion SaaS MSA (executed)",
              "documents/orion-saas-msa.md",
              "clients/CL-044/matters/MAT-2019-0112/executed/orion-saas-msa.md"),
          new PortalDocument(
              "Pinegate supplier MSA (deal lost)",
              "documents/pinegate-supplier-msa-final-draft.md",
              "clients/CL-107/matters/MAT-2022-0901/closed/pinegate-supplier-msa-final-draft.md"),
          new PortalDocument(
              "Redwood privileged negotiation note",
              "documents/mat-2024-0615-privileged-negotiation-note.md",
              "clients/CL-118/matters/MAT-2024-0615/notes/privileged-negotiation-note.md"));

  private final DefaultListModel<PortalDocument> documents = new DefaultListModel<>();
  private final JTextArea viewer = new JTextArea();
  private final JTextArea audit = new JTextArea();
  private final JTextField solutionUrl = new JTextField("http://127.0.0.1:3000");
  private PortalBridgeServer bridge;

  public LegacyPortalPanel() {
    buildUi();
  }

  private void buildUi() {
    setLayout(new BorderLayout());
    setBackground(new Color(238, 235, 226));
    add(header(), BorderLayout.NORTH);

    JTabbedPane tabs = new JTabbedPane();
    tabs.addTab("Matter Documents", documentsPanel());
    tabs.addTab("Legal Research", researchPanel());
    tabs.addTab("AI Assistant", assistantPanel());
    tabs.addTab("Audit Log", new JScrollPane(audit));
    add(tabs, BorderLayout.CENTER);

    try {
      bridge = new PortalBridgeServer(this::log);
      bridge.start();
    } catch (Exception exception) {
      log("Bridge failed: " + exception.getMessage());
    }
  }

  private JComponent header() {
    JPanel panel = new JPanel(new BorderLayout());
    panel.setBackground(new Color(16, 42, 69));
    panel.setBorder(new EmptyBorder(12, 16, 12, 16));

    JLabel brand = new JLabel("BLACKWOOD & HART  |  LEGAL WORKSPACE");
    brand.setForeground(new Color(226, 195, 125));
    brand.setFont(new Font("Serif", Font.BOLD, 17));
    panel.add(brand, BorderLayout.WEST);

    JLabel user = new JLabel("Eleanor Price · Partner · MAT-2026-0417");
    user.setForeground(Color.WHITE);
    panel.add(user, BorderLayout.EAST);
    return panel;
  }

  private JComponent documentsPanel() {
    PORTAL_DOCUMENTS.forEach(documents::addElement);

    JList<PortalDocument> list = new JList<>(documents);
    list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    list.setSelectedIndex(0);
    viewer.setLineWrap(true);
    viewer.setWrapStyleWord(true);
    viewer.setEditable(false);
    viewer.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
    showDocument(PORTAL_DOCUMENTS.get(0));
    list.addListSelectionListener(
        event -> {
          if (event.getValueIsAdjusting()) {
            return;
          }
          PortalDocument document = list.getSelectedValue();
          if (document != null) {
            showDocument(document);
          }
        });

    JSplitPane split =
        new JSplitPane(
            JSplitPane.HORIZONTAL_SPLIT, new JScrollPane(list), new JScrollPane(viewer));
    split.setDividerLocation(330);
    return split;
  }

  private JComponent researchPanel() {
    JPanel panel = new JPanel(new GridBagLayout());
    JTextArea text =
        new JTextArea(
            "LexisNexis connector: AVAILABLE\n"
                + "Regulatory library: AVAILABLE\n"
                + "Court docket search: AVAILABLE\n\n"
                + "This mock simulates these secure research connections.");
    text.setEditable(false);
    text.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
    text.setBackground(panel.getBackground());
    panel.add(text);
    return panel;
  }

  private JComponent assistantPanel() {
    JPanel panel = new JPanel(new BorderLayout(12, 12));
    panel.setBorder(new EmptyBorder(20, 20, 20, 20));
    JTextArea info =
        new JTextArea(
            "Candidate integration sandbox\n\n"
                + "The portal exposes GET /portal/context and POST /portal/events on loopback "
                + "port 8765. Configure your solution URL below. The launcher opens the "
                + "solution in an external browser. During the "
                + "presentation, explain how you would integrate it securely in production.");
    info.setEditable(false);
    info.setLineWrap(true);
    info.setWrapStyleWord(true);
    info.setBackground(panel.getBackground());
    info.setFont(new Font("SansSerif", Font.PLAIN, 15));
    panel.add(info, BorderLayout.CENTER);

    JPanel controls = new JPanel(new BorderLayout(8, 8));
    controls.add(solutionUrl, BorderLayout.CENTER);
    JButton launch = new JButton("Open candidate solution");
    launch.addActionListener(event -> launchSolution());
    controls.add(launch, BorderLayout.EAST);
    panel.add(controls, BorderLayout.SOUTH);
    return panel;
  }

  private void launchSolution() {
    try {
      URI uri =
          URI.create(
              solutionUrl.getText().trim()
                  + "?portalContext=http%3A%2F%2F127.0.0.1%3A8765%2Fportal%2Fcontext");
      Desktop.getDesktop().browse(uri);
      log("Opened candidate solution: " + uri.getHost());
    } catch (Exception exception) {
      JOptionPane.showMessageDialog(
          this,
          exception.getMessage(),
          "Unable to launch",
          JOptionPane.ERROR_MESSAGE);
    }
  }

  private void showDocument(PortalDocument document) {
    try {
      Path path = resolveDocument(document.relativePath());
      viewer.setText(Files.readString(path, StandardCharsets.UTF_8));
      viewer.setCaretPosition(0);
      if (bridge != null) {
        bridge.setSelectedObject(document.objectKey());
      }
      log("Viewed " + document.label() + " from " + path);
    } catch (IOException exception) {
      viewer.setText(
          "Unable to load the selected fixture.\n\nExpected file: "
              + document.relativePath()
              + "\n\n"
              + exception.getMessage());
      viewer.setCaretPosition(0);
      log("Fixture load failed for " + document.relativePath() + ": " + exception.getMessage());
    }
  }

  private Path resolveDocument(String relativePath) throws IOException {
    for (Path root : CORPUS_ROOTS) {
      Path candidate = root.resolve(relativePath).normalize().toAbsolutePath();
      if (Files.isRegularFile(candidate)) {
        return candidate;
      }
    }
    throw new IOException("Start the portal from the kit root or the legacy-portal directory.");
  }

  private void log(String message) {
    SwingUtilities.invokeLater(
        () -> audit.append(LocalTime.now().withNano(0) + "  " + message + "\n"));
  }

  @Override
  public void close() {
    if (bridge == null) {
      return;
    }
    bridge.close();
    bridge = null;
  }

  private record PortalDocument(String label, String relativePath, String objectKey) {
    @Override
    public String toString() {
      return label;
    }
  }
}
