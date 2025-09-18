package org.example.web4_ee.beans;

import jakarta.enterprise.context.ApplicationScoped;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class AccuracyCalculator implements AccuracyCalculatorMBean {

    private final List<Point> points = new ArrayList<>();
    private int currentMiss = 0;

    public AccuracyCalculator() {
    }
    public void addPoint(double x, double y, boolean isInside) {
        points.add(new Point(x, y));
        if (!isInside) {
            currentMiss++;
        }
    }


    @Override
    public double getAccuracy() {

        return (double) currentMiss / points.size() * 100;
    }

    private static class Point {
        double x, y;
        Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
        double getX() {
            return x;
        }
        double getY() {
            return y;
        }
    }
}
