package com.netflix.loadbalancer;

import com.netflix.client.config.DefaultClientConfigImpl;
import com.netflix.servo.monitor.Monitors;
import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class ZoneAffinityServerListFilterTest {
    @Test
    public void registersFilterUnderClientName() {
        DefaultClientConfigImpl config = new DefaultClientConfigImpl();
        config.loadProperties("zoneAffinityMonitorTest");
        String monitorName = "NIWSServerListFilter_zoneAffinityMonitorTest";
        ZoneAffinityServerListFilter<Server> filter = new ZoneAffinityServerListFilter<Server>(config);
        try {
            assertTrue(Monitors.isObjectRegistered(monitorName, filter));
        } finally {
            Monitors.unregisterObject(monitorName, filter);
        }
    }
}
