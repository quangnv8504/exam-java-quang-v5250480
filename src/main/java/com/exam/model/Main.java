package com.exam.model;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        List<Shape> shapes = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            int type = rand.nextInt(5);
            switch (type) {
                case 0: 
                    shapes.add(new Point(rand.nextInt(100), rand.nextInt(100)));
                    break;
                case 1: 
                    shapes.add(new Line(
                        new Point(rand.nextInt(100), rand.nextInt(100)),
                        new Point(rand.nextInt(100), rand.nextInt(100))));
                    break;
                case 2: 
                    shapes.add(new Circle(
                        new Point(rand.nextInt(100), rand.nextInt(100)),
                        rand.nextInt(50) + 1));
                    break;
                case 3: 
                    shapes.add(new Rectangle(
                        new Point(rand.nextInt(100), rand.nextInt(100)),
                        rand.nextInt(50) + 1, rand.nextInt(50) + 1));
                    break;
                case 4: 
                    shapes.add(new Triangle(
                        new Point(rand.nextInt(100), rand.nextInt(100)),
                        new Point(rand.nextInt(100), rand.nextInt(100)),
                        new Point(rand.nextInt(100), rand.nextInt(100))));
                    break;
            }
        }
        System.out.println("Danh sách các hình:");
        for (Shape s : shapes) {
            System.out.println(s);
        }
        double totalArea = 0, totalPerimeter = 0;
        for (Shape s : shapes) {
            totalArea += s.area();
            totalPerimeter += s.perimeter();
        }
        System.out.printf("\nTổng diện tích: %.2f\n", totalArea);
        System.out.printf("Tổng chu vi: %.2f\n", totalPerimeter);
        Shape maxArea = null, minArea = null;
        for (Shape s : shapes) {
            if (maxArea == null || s.area() > maxArea.area()) maxArea = s;
            if (minArea == null || s.area() < minArea.area()) minArea = s;
        }
        System.out.println("\nHình có diện tích lớn nhất: " + maxArea);
        System.out.println("Hình có diện tích nhỏ nhất: " + minArea);
        for (Shape s : shapes) {
            s.zoom(2, 0, 0);
        }
        System.out.println("\nSau khi phóng to 2 lần quanh gốc tọa độ:");
        for (Shape s : shapes) {
            System.out.println(s);
        }
    }
}
