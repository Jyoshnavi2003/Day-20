package com.codegnan.oop;

public class Perimeter {
public static void rectanglePerimeter(double l,double w) {
	double peri=2*(l+w);
	System.out.println("Rectangle Perimeter : "+peri);
}
public static void squarePerimeter(double s) {
	double peri=2*s;
	System.out.println("Square Perimeter : "+peri);
}
public static void circlePerimeter(double r) {
	double peri=2*(3.14)*r;
	System.out.println("circle Perimeter : "+peri);
}
public static void trianglePerimeter(double a,double b,double c) {
	double peri=a+b+c;
	System.out.println("Triangle Perimeter : "+peri);
}
public static void parallelogramPerimeter(double base,double side) {
	double peri=2*(base+side);
	System.out.println("Parallelogram Perimeter : "+peri);
}
	public static void main(String[] args) {
		rectanglePerimeter(12.5,14.5);
		squarePerimeter(6);
		circlePerimeter(4);
		trianglePerimeter(3.5,6,4);
		parallelogramPerimeter(3.7,6);

	}

}
