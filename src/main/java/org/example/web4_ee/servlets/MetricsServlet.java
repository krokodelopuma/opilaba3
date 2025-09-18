package org.example.web4_ee.servlets;

import io.prometheus.client.CollectorRegistry;
import io.prometheus.client.Gauge;
import io.prometheus.client.exporter.common.TextFormat;

import jakarta.inject.Inject;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.example.web4_ee.beans.AccuracyCalculator;
import org.example.web4_ee.beans.MBeanRegister;
import org.example.web4_ee.beans.PointMonitor;
import java.io.IOException;
import java.io.StringWriter;

@WebServlet("/metrics")
public class MetricsServlet extends HttpServlet {

    private PointMonitor pointMonitor;
    private AccuracyCalculator accuracyCalculator;

    private static final CollectorRegistry registry = CollectorRegistry.defaultRegistry;

    private static final Gauge totalPointsGauge = Gauge.build()
            .name("total_points")
            .help("Total points counted")
            .register(registry);

    private static final Gauge hitPointsGauge = Gauge.build()
            .name("hit_points")
            .help("Hit points counted")
            .register(registry);

    private static final Gauge missGauge = Gauge.build()
            .name("accuracy")
            .help("% miss on all points")
            .register(registry);

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        pointMonitor = MBeanRegister.getPointMonitor();
        accuracyCalculator = MBeanRegister.getAccuracyCalculator();
        totalPointsGauge.set(pointMonitor.getTotalPoints());
        hitPointsGauge.set(pointMonitor.getHitPoints());
        missGauge.set(accuracyCalculator.getAccuracy());

        resp.setContentType(TextFormat.CONTENT_TYPE_004);
        StringWriter writer = new StringWriter();
        TextFormat.write004(writer, registry.metricFamilySamples());
        resp.getWriter().write(writer.toString());
    }
}
