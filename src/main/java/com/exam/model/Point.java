package com.exam.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Point implements Shape {
    private double x, y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public double area() { return 0; }

    @Override
    public double perimeter() { return 0; }

    @Override
    public double distance(Shape other) {
        if (other instanceof Point) {
            Point p = (Point) other;
            return Math.hypot(x - p.x, y - p.y);
        }
        return 0;
    }

    @Override
    public void move(double dx, double dy) {
        x += dx;
        y += dy;
    }

    @Override
    public void rotate(double angleDegrees, double centerX, double centerY) {
        double radians = Math.toRadians(angleDegrees);
        double tx = x - centerX;
        double ty = y - centerY;
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        double rx = tx * cos - ty * sin;
        double ry = tx * sin + ty * cos;
        x = rx + centerX;
        y = ry + centerY;
    }

    @Override
    public void zoom(double ratio, double centerX, double centerY) {
        x = centerX + (x - centerX) * ratio;
        y = centerY + (y - centerY) * ratio;
    }

    @Override
    public String toString() {
        return String.format("Point(%.2f, %.2f)", x, y);
    }
}
