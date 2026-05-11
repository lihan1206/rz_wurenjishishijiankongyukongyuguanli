package com.ruanzhu.uavmonitor.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

public final class PolygonUtils {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private PolygonUtils() {
    }

    public static List<double[]> parsePolygon(String polygonJson) {
        try {
            JsonNode root = MAPPER.readTree(polygonJson);
            List<double[]> points = new ArrayList<>();
            for (JsonNode node : root) {
                if (node.size() >= 2) {
                    points.add(new double[]{node.get(0).asDouble(), node.get(1).asDouble()});
                }
            }
            return points;
        } catch (Exception ex) {
            return List.of();
        }
    }

    public static boolean containsPoint(double lng, double lat, List<double[]> polygon) {
        if (polygon == null || polygon.size() < 3) {
            return false;
        }
        boolean inside = false;
        int j = polygon.size() - 1;
        for (int i = 0; i < polygon.size(); i++) {
            double xi = polygon.get(i)[0];
            double yi = polygon.get(i)[1];
            double xj = polygon.get(j)[0];
            double yj = polygon.get(j)[1];

            boolean intersects = ((yi > lat) != (yj > lat))
                    && (lng < (xj - xi) * (lat - yi) / ((yj - yi) == 0 ? 1e-12 : (yj - yi)) + xi);
            if (intersects) {
                inside = !inside;
            }
            j = i;
        }
        return inside;
    }
}

