package ru.ablaeva.geometry;

public class Line {
    private Point A; 
    private Point B;

    public Line(Point A, Point B) {
        setA(A);
        setB(B);
    }

    public Point getA() {
        return A;
    }

    public Point getB() {
        return B;
    }

    public void setA(Point A) {
        if (A == null) {
            throw new IllegalArgumentException("Необходимо задать координаты точки A.");
        }
        this.A = A;
    }

    public void setB(Point B) {
        if (B == null) {
            throw new IllegalArgumentException("Необходимо задать координаты точки B.");
        }
        this.B = B;
    }

    @Override
    public String toString() { 
        return "Линия от " + A + " до " + B;
    }
}
