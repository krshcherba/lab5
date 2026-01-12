package ru.ablaeva.geometry;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class Polyline {
    private List<Point> points;
    
    public Polyline(Point... points) {
        if (points == null || points.length < 2) {
            throw new IllegalArgumentException("Ломаная должна содержать минимум 2 точки");
        }
        
        for (Point point : points) {
            if (point == null) {
                throw new IllegalArgumentException("Точка не может быть null");
            }
        }
        
        this.points = new ArrayList<>(Arrays.asList(points));
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Линия [");
        for (int i = 0; i < points.size(); i++) {
            sb.append(points.get(i));
            if (i < points.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}