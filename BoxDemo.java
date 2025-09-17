package com.codegnan.oop;

public class BoxDemo {
double height;
double width;
double depth;

public BoxDemo(double height, double width, double depth) {
	super();
	this.height = height;
	this.width = width;
	this.depth = depth;
}
//instance without return without parameters 
public void volume(){
	System.out.print("Box volume is : ");
	System.out.println(height*depth*width);
}
//without return with parameters
public void setDim(double h,double w,double d) {
	double volume=h*w*d;
	System.out.println("Volume is : "+volume);
}
//with return without parameters
public double vol() {
	return height*width*depth;
}
//with return with parameters
public double calVol(double h,double d,double w) {
	return h*w*d;
}
	public static void main(String[] args) {
      BoxDemo b1=new BoxDemo(3.0,2.0,2.0);
      b1.volume();
      b1.setDim(10.0,2.0,4.7);
      BoxDemo b2=new BoxDemo(4.0,5.0,3.0);
      System.out.println("Box2 volume is : "+b2.vol());
      System.out.println("Volume : " +b2.calVol(2.0, 3.0,6.0));
	}

}
