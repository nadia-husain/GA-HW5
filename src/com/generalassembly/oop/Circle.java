package com.generalassembly.oop;

public class Circle extends Shapes{
    private double radius;

    public Circle(double radius){
        this.radius = radius;
    }

    @Override
    public double getCircumference () {
        return Math.PI*radius*2;
    }

    @Override
    public double getArea () {
        return Math.PI*Math.pow(radius, 2);
    }
}
