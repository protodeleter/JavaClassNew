package Exercises;

import Point.Point;

public class MyPoint {

    private int x;
    private int y;


    public MyPoint( int x, int y) {
        this.x = x;
        this.y = y;
    }

    public MyPoint( MyPoint o) {

        this.x = o.getX();
        this.y = o.getY();
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
