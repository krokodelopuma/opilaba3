package org.example.web4_ee.beans;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import javax.management.Notification;
import javax.management.NotificationBroadcasterSupport;

@ApplicationScoped
public class PointMonitor extends NotificationBroadcasterSupport implements PointMonitorMBean {

    private int totalPoints = 0;
    private int hitPoints = 0;
    private long sequenceNumber = 1;
    private int miss = 0;


    public void registerPoint(double x, double y, boolean isInside, boolean isOutOfBounds) {
        if (!isInside) miss++;

        if (miss == 2) {
            Notification notification = new Notification(
                    "points.out.of.bounds",
                    this,
                    sequenceNumber++,
                    System.currentTimeMillis(),
                    "Two points are out of bounds"
            );
            System.out.println("Отправлено уведомление");
            sendNotification(notification);
            miss = 0;
        } else {
            totalPoints++;
            if (isInside) hitPoints++;
        }
    }



    @Override
    public int getTotalPoints() {
        return totalPoints;
    }

    @Override
    public int getHitPoints() {
        return hitPoints;
    }

    @Override
    public int getMiss() {
        return miss;
    }


}
