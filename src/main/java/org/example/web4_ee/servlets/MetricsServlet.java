package org.example.web4_ee.servlets;

import io.prometheus.jmx.JmxCollector;
import io.prometheus.client.CollectorRegistry;
import io.prometheus.client.exporter.common.TextFormat;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import javax.management.MalformedObjectNameException;
import java.io.*;
import java.util.Collections;

@WebServlet(urlPatterns = "/metrics")
public class MetricsServlet extends HttpServlet {

    private transient JmxCollector collector;

    @Override
    public void init() throws ServletException {
        super.init();
        System.out.println("MetricsServlet инициализирован");

        try (InputStream is = getClass().getClassLoader().getResourceAsStream("config.yaml")) {
            if (is == null) {
                throw new FileNotFoundException("config.yaml not found in resources.");
            }
            collector = new JmxCollector(is);
            collector.register();
        } catch (IOException e) {
            throw new ServletException("Failed to initialize JMX Collector", e);
        } catch (MalformedObjectNameException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setStatus(HttpServletResponse.SC_OK);
        resp.setContentType(TextFormat.CONTENT_TYPE_004);

        try (Writer writer = resp.getWriter()) {
            TextFormat.write004(writer, CollectorRegistry.defaultRegistry.metricFamilySamples());
        }
    }
}
