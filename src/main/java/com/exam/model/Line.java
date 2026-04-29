package com.exam.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Line implements Shape {
    private Point start, end;

    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public double area() { return 0; }

    @Override
    public double perimeter() { return length(); }

    public double length() {
        return start.distance(end);
    }

    @Override
    public double distance(Shape other) {
        if (other instanceof Line) {
            Line l = (Line) other;
            return Math.min(start.distance(l.start), end.distance(l.end));
        }
        return 0;
    }

    @Override
    public void move(double dx, double dy) {
        start.move(dx, dy);
        end.move(dx, dy);
    }

    @Override
    public void rotate(double angleDegrees, double centerX, double centerY) {
        start.rotate(angleDegrees, centerX, centerY);
        end.rotate(angleDegrees, centerX, centerY);
    }

    @Override
    public void zoom(double ratio, double centerX, double centerY) {
        start.zoom(ratio, centerX, centerY);
        end.zoom(ratio, centerX, centerY);
    }

    @Override
    public String toString() {
        return String.format("Line[%s, %s]", start, end);
    }
}
