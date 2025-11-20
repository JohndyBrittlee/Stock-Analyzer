package com.stock.analyzer;

import org.apache.catalina.Context;
import org.apache.catalina.startup.Tomcat;

import java.io.File;

public class AnalyzerApplication {

    public static void main(String[] args) throws Exception {
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(8080);
        tomcat.getConnector();

        // Static frontend path
        String webappDir = new File("../frontend").getAbsolutePath();
        Context ctx = tomcat.addWebapp("", webappDir);

        // Register Jersey servlet
        Tomcat.addServlet(ctx, "jersey-servlet", "org.glassfish.jersey.servlet.ServletContainer")
                .addInitParameter("jakarta.ws.rs.Application", "com.stock.analyzer.RestApplication");
        ctx.addServletMappingDecoded("/api/*", "jersey-servlet");

        tomcat.start();
        tomcat.getServer().await();
    }
}
