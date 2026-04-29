package com.exam.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Rectangle implements Shape {
    private Point topLeft;
    private double width, height;

    public Rectangle(Point topLeft, double width, double height) {
        this.topLeft = topLeft;
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public double perimeter() {
        return 2 * (width + height);
    }

    @Override
    public double distance(Shape other) {
        if (other instanceof Rectangle) {
            Rectangle r = (Rectangle) other;
            return topLeft.distance(r.topLeft);
        }
        return 0;
    }

    @Override
    public void move(double dx, double dy) {
        topLeft.move(dx, dy);
    }

    @Override
    public void rotate(double angleDegrees, double centerX, double centerY) {
        topLeft.rotate(angleDegrees, centerX, centerY);
    }

    @Override
    public void zoom(double ratio, double centerX, double centerY) {
        topLeft.zoom(ratio, centerX, centerY);
        width *= ratio;
        height *= ratio;
    }

    @Override
    public String toString() {
        return String.format("Rectangle[topLeft=%s, w=%.2f, h=%.2f]", topLeft, width, height);
    }
}
