package com.codegnan.oop;

public class Student {
  String name;
  int[] marks=new int[5];
  int sum;
  double average;
  public void setDetails(String n,int[] m) {
	  this.name=n;
	  this.marks=m;
  }
  public int calculateTotal() {
	  sum=0;
	  for(int mark:marks) {
		  sum+=mark;
	  }
	  return sum;
  }
  public double calculateAverage() {
	  average=(double)sum/5;
	  return average;
  }
  public void displayDetails() {
	  System.out.println("Name : "+name);
	  System.out.println("Total Marks : "+sum);
	  System.out.println("Average Marks : "+average);
  }
	public static void main(String[] args) {
		Student s=new Student();
		int[] marks= {50,50,48};
		s.setDetails("jyoshnavi",marks);
		s.calculateTotal();
		s.calculateAverage();
		s.displayDetails();

	}

}
