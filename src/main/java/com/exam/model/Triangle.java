package com.exam.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Triangle implements Shape {
    private Point a, b, c;

    public Triangle(Point a, Point b, Point c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double area() {
        double ab = a.distance(b);
        double bc = b.distance(c);
        double ca = c.distance(a);
        double s = (ab + bc + ca) / 2;
        return Math.sqrt(s * (s - ab) * (s - bc) * (s - ca));
    }

    @Override
    public double perimeter() {
        return a.distance(b) + b.distance(c) + c.distance(a);
    }

    @Override
    public double distance(Shape other) {
        if (other instanceof Triangle) {
            Triangle t = (Triangle) other;
            return a.distance(t.a);
        }
        return 0;
    }

    @Override
    public void move(double dx, double dy) {
        a.move(dx, dy);
        b.move(dx, dy);
        c.move(dx, dy);
    }

    @Override
    public void rotate(double angleDegrees, double centerX, double centerY) {
        a.rotate(angleDegrees, centerX, centerY);
        b.rotate(angleDegrees, centerX, centerY);
        c.rotate(angleDegrees, centerX, centerY);
    }

    @Override
    public void zoom(double ratio, double centerX, double centerY) {
        a.zoom(ratio, centerX, centerY);
        b.zoom(ratio, centerX, centerY);
        c.zoom(ratio, centerX, centerY);
    }

    @Override
    public String toString() {
        return String.format("Triangle[%s, %s, %s]", a, b, c);
    }
}
