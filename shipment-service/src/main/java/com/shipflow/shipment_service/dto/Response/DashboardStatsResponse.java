package com.shipflow.shipment_service.dto.Response;

import java.util.Map;

public record DashboardStatsResponse(
        long totalShipments,
        long pendingShipments,
        long pickedUp,
        long inTransitShipments,
        long arrivedAtHub,
        long outForDelivery,
        long deliveredShipments,
        long failedDeliveries,
        long cancelled,
        Map<String, Long> statusDistribution
) {}