package org.example.web4_ee.controllers;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.example.web4_ee.beans.AccuracyCalculator;
import org.example.web4_ee.beans.MBeanRegister;
import org.example.web4_ee.beans.PointMonitor;
import org.example.web4_ee.dto.PointDTO;
import org.example.web4_ee.services.PointService;
import org.example.web4_ee.utils.Point;
import org.example.web4_ee.utils.User;

import java.util.ArrayList;
import java.util.List;

@Path("/points")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Stateless
public class PointController {

    @EJB
    private PointService pointService;

    @Inject
    MBeanRegister mBeanRegister;

    @GET
    @Path("/user")
    public Response getUserPoints(@Context HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        System.out.println("Сессия: " + session);
        if (session != null) {
            System.out.println("currentUser: " + session.getAttribute("currentUser"));
        }

        if (session == null) {
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity("Вы не авторизованы")
                    .build();
        }

        User user = (User) session.getAttribute("currentUser");
        if (user == null) {
            System.out.println("Упс");
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity("Вы не авторизованы")
                    .build();
        }
        System.out.println("Имя обращающегося к бд"+ user.getUsername());

        List<Point> points = pointService.getPointsByUser(user);
        System.out.println(points.toString());
//        User currentUser = (User) securityContext.getUserPrincipal();
//        List<Point> points = pointService.getPointsByUser(currentUser);
        List<PointDTO> pointDTOS = new ArrayList<>();
        for (Point p: points) {
            pointDTOS.add(new PointDTO(p));
        }
        return Response.ok(pointDTOS).build();
    }

    @POST
    @Path("/add")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addPoint(Point point, @Context HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("currentUser") == null) {
            return Response.status(Response.Status.UNAUTHORIZED).build();
        }
        User user = (User) session.getAttribute("currentUser");
        point.setAuthor(user);
        boolean isInside = pointService.isHit(new Point(null, point.getX(), point.getY(), point.getR()));
        boolean isOutOfBounds = point.getX() < -5 || point.getX() > 5 || point.getY() < -5 || point.getY() > 5;
        PointMonitor pointMonitor = mBeanRegister.getMonitorForUser(user.getId().toString());
        AccuracyCalculator accuracyCalculator = mBeanRegister.getAccuracyCalculatorForUser(user.getId().toString());
//            MBeanRegister.pointMonitor.registerPoint(point.getX(), point.getY(), isInside, isOutOfBounds);
//            MBeanRegister.areaCalculator.addPoint(point.getX(), point.getY());
        pointMonitor.registerPoint(point.getX(), point.getY(), isInside, isOutOfBounds);

        accuracyCalculator.addPoint(point.getX(), point.getY(), isInside);

        if (!isOutOfBounds) {
            MBeanRegister.registerPointMonitor(user.getId().toString(), pointMonitor);
            MBeanRegister.registerAccuracyCalculator(user.getId().toString(), accuracyCalculator);
        }
        try {
            Point savedPoint = pointService.savePoint(point);
            System.out.println(user.getId().toString());
            System.out.println(savedPoint);
            return Response.ok(new PointDTO(savedPoint)).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build();
        }
    }

}
