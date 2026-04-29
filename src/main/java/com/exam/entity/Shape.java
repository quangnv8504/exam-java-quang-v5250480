package com.exam.entity;

public interface Shape {
    double area();
    double perimeter();
    double distance(Point p);

    void move(double dx, double dy);
    void rotate(double angleDeg);
    void zoom(double ratio);


    Point getCenter();
}
