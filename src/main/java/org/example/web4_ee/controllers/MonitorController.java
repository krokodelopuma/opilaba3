package org.example.web4_ee.controllers;

import jakarta.inject.Inject;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.example.web4_ee.beans.AccuracyCalculator;
import org.example.web4_ee.beans.MBeanRegister;
import org.example.web4_ee.beans.PointMonitor;
import org.example.web4_ee.utils.User;

import java.util.HashMap;
import java.util.Map;

@Path("/monitor")
@Produces(MediaType.APPLICATION_JSON)
public class MonitorController {
    @Inject
    MBeanRegister mBeanRegistry;

    @Inject
    AccuracyCalculator accuracyCalculator;

    @Inject
    PointMonitor pointMonitor;

    @GET
    @Path("/statistics")
    public Response getStatistics(@Context HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("currentUser") == null) {
            return Response.status(Response.Status.UNAUTHORIZED).build();
        }
        User user = (User) session.getAttribute("currentUser");
        PointMonitor monitor = mBeanRegistry.getMonitorForUser(user.getId().toString());
        AccuracyCalculator calculator = mBeanRegistry.getAccuracyCalculatorForUser(user.getId().toString());

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalPoints", monitor.getTotalPoints());
        stats.put("missedPoints", monitor.getHitPoints());
        stats.put("accuracy", calculator.getAccuracy());

        return Response.ok(stats).build();
    }

}