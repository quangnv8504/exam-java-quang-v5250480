package com.exam.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Circle implements Shape {
    private Point center;
    private double radius;

    public Circle(Point center, double radius) {
        this.center = center;
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public double distance(Shape other) {
        if (other instanceof Circle) {
            Circle c = (Circle) other;
            return center.distance(c.center);
        }
        return 0;
    }

    @Override
    public void move(double dx, double dy) {
        center.move(dx, dy);
    }

    @Override
    public void rotate(double angleDegrees, double centerX, double centerY) {
        center.rotate(angleDegrees, centerX, centerY);
    }

    @Override
    public void zoom(double ratio, double centerX, double centerY) {
        center.zoom(ratio, centerX, centerY);
        radius *= ratio;
    }

    @Override
    public String toString() {
        return String.format("Circle[center=%s, r=%.2f]", center, radius);
    }
}
