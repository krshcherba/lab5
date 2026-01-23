package ru.ablaeva.geometry;

import java.util.*;
import java.util.stream.Collectors;

public class PolylineBuilder {

    public static Polyline buildPolyline(List<Point> points) {
        Set<String> seen = new HashSet<>();

        Point[] uniqueSortedPoints = points.stream()
                .filter(p -> seen.add(p.getX() + "," + p.getY()))
                .map(p -> new Point(p.getX(), Math.abs(p.getY())))
                .sorted(Comparator.comparingInt(Point::getX))
                .toArray(Point[]::new);

        if (uniqueSortedPoints.length < 2) {
            throw new IllegalArgumentException("Недостаточно уникальных точек для построения ломаной");
        }

        return new Polyline(uniqueSortedPoints);
    }
}
