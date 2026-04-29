package com.exam.model;

public interface Shape {
    double area();
    double perimeter();
    double distance(Shape other);
    void move(double dx, double dy);
    void rotate(double angleDegrees, double centerX, double centerY);
    void zoom(double ratio, double centerX, double centerY);
    String toString();
}
