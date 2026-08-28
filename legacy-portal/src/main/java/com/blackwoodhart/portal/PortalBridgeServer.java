package com.blackwoodhart.portal;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public final class PortalBridgeServer implements AutoCloseable {
  private final HttpServer server;
  private final Consumer<String> audit;
  private volatile String selectedObject = "clients/CL-118/matters/MAT-2026-0417/incoming/harborline-msa-v1.md";

  public PortalBridgeServer(Consumer<String> audit) throws IOException {
    this.audit = audit;
    server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 8765), 0);
    server.createContext("/health", x -> reply(x, 200, "{\"status\":\"ready\",\"time\":\""+Instant.now()+"\"}"));
    server.createContext("/portal/context", x -> {
      if (!"GET".equals(x.getRequestMethod())) { reply(x,405,"{\"error\":\"method_not_allowed\"}"); return; }
      String json = "{\"schema_version\":\"1.0\",\"user\":{\"id\":\"usr-1042\",\"display_name\":\"Eleanor Price\",\"role\":\"PARTNER\"},"+
        "\"matter\":{\"id\":\"MAT-2026-0417\",\"client_id\":\"CL-118\",\"name\":\"Northstar / Harborline Strategic Services\",\"access_groups\":[\"COMMERCIAL-PARTNERS\",\"MAT-2026-0417\"]},"+
        "\"permissions\":[\"DOCUMENT_READ\",\"AI_ANALYSIS_REQUEST\",\"PRECEDENT_CROSS_MATTER_APPROVED\"],\"document\":{\"object_key\":\""+escape(selectedObject)+"\",\"viewer_uri\":\"bhviewer://MAT-2026-0417/harborline-msa-v1\"},\"expires_in_seconds\":300}";
      audit.accept("Context issued to loopback client for " + selectedObject); reply(x,200,json);
    });
    server.createContext("/portal/events", x -> {
      if (!"POST".equals(x.getRequestMethod())) { reply(x,405,"{\"error\":\"method_not_allowed\"}"); return; }
      String body = new String(x.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
      audit.accept("Candidate event: " + body.substring(0, Math.min(180, body.length()))); reply(x,202,"{\"accepted\":true}");
    });
    server.setExecutor(Executors.newFixedThreadPool(3));
  }
  public void setSelectedObject(String value) { selectedObject = value; }
  public void start() { server.start(); audit.accept("Portal bridge listening on http://127.0.0.1:8765"); }
  public void close() { server.stop(0); }
  private static void reply(HttpExchange x, int status, String body) throws IOException {
    byte[] bytes=body.getBytes(StandardCharsets.UTF_8); x.getResponseHeaders().set("Content-Type","application/json; charset=utf-8"); x.getResponseHeaders().set("Access-Control-Allow-Origin","http://127.0.0.1"); x.sendResponseHeaders(status,bytes.length); try(OutputStream out=x.getResponseBody()){out.write(bytes);}
  }
  private static String escape(String s){return s.replace("\\","\\\\").replace("\"","\\\"");}
}
