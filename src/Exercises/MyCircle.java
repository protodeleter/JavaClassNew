package Exercises;

import Point.Point;

public class MyCircle {

    private MyPoint center;
    private double radius;
    private double x;
    private double y;
    final double PI = Math.PI;


    public MyCircle(MyPoint center, int radius) {
        this.center = center;
        this.radius = radius;

    }

    public MyCircle(int x, int y, int radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public MyPoint getCenter() {
        return center;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return PI * this.radius * this.radius;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}


