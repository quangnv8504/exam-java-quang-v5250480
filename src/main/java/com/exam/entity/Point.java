package com.exam.entity;

import com.exam.entity.Shape;

public class Point implements Shape {
    double x, y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distance1(Point p) {
        return Math.hypot(x - p.x, y - p.y);
    }

    @Override
    public double area() { return 0; }

    @Override
    public double perimeter() { return 0; }

    @Override
    public double distance(Point p) {
        return distance1(p);
    }

    @Override
    public void move(double dx, double dy) {
        x += dx;
        y += dy;
    }

    @Override
    public void rotate(double angleDeg) {
    }

    @Override
    public void zoom(double factor) {
    }

    @Override
    public Point getCenter() {
        return this;
    }

    @Override
    public String toString() {
        return "Point(" + x + "," + y + ")";
    }
}