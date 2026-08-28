package com.blackwoodhart.portal;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public final class PortalDesktopLauncher {
  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
      try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch(Exception ignored) {}
      JFrame frame=new JFrame("Blackwood & Hart Legal Workspace: Legacy Portal Mock");
      LegacyPortalPanel portal=new LegacyPortalPanel();
      frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);frame.setContentPane(portal);frame.setMinimumSize(new Dimension(980,650));frame.setSize(1180,760);frame.setLocationRelativeTo(null);
      frame.addWindowListener(new WindowAdapter() { @Override public void windowClosing(WindowEvent event) { portal.close(); } });
      frame.setVisible(true);
      Runtime.getRuntime().addShutdownHook(new Thread(portal::close));
    });
  }
}
