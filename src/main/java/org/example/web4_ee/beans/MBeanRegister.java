package org.example.web4_ee.beans;

import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;

import javax.management.ObjectName;
import java.lang.management.ManagementFactory;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Startup
@Singleton
public class MBeanRegister {


    public static AccuracyCalculator getAccuracyCalculator() {
        return accuracyCalculators.getOrDefault(String.valueOf(1), new AccuracyCalculator());
    }

    public static PointMonitor getPointMonitor() {
        return pointMonitors.getOrDefault(String.valueOf(1), new PointMonitor());
    }

    private static Map<String, PointMonitor> pointMonitors = new ConcurrentHashMap<>();
    private static Map<String, AccuracyCalculator> accuracyCalculators = new ConcurrentHashMap<>();


    public PointMonitor getMonitorForUser(String userId) {
        return pointMonitors.getOrDefault(userId, new PointMonitor());
    }
    public AccuracyCalculator getAccuracyCalculatorForUser(String userId) {
        return accuracyCalculators.getOrDefault(userId, new AccuracyCalculator());
    }
    public static void registerPointMonitor(String userId, PointMonitor monitor) {
        try {
            ObjectName name = new ObjectName("my.app:type=PointMonitor,name=" + userId);
            ManagementFactory.getPlatformMBeanServer().registerMBean(monitor, name);
        } catch (Exception e) {
            e.printStackTrace();
        }
        pointMonitors.put(userId, monitor);
    }
    public static void registerAccuracyCalculator(String userId, AccuracyCalculator calculator) {
        try {
            ObjectName name = new ObjectName("my.app:type=AccuracyCalculator, name=" + userId);
            ManagementFactory.getPlatformMBeanServer().registerMBean(calculator, name);
        } catch (Exception e) {
            e.printStackTrace();
        }
        accuracyCalculators.put(userId, calculator);
    }
}

