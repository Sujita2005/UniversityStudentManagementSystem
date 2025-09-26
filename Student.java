package Projects;

public class Student {
  
	static String collegeName;
	 int rollNo;
	 String name;
	double marks;
	 
	 
	 static {
		 collegeName="SDSM college,Palghar";
		 
		 System.out.println("static block: College name initialized ");
	 }
	 
	 {
		 System.out.println("---------------------------------");
		 System.out.println("Non-static Block: Student object is created");
	 }
	 
	 public Student(int rollNo,String name) {
		 this.rollNo=rollNo;
		 this.name=name;
		 
	 }
	 
	 public Student(int rollNo,String name,double marks) {
		 this.rollNo=rollNo;
		 this.name=name;
		 this.marks=marks;
		 
	 }
	 public Student(double marks) {
		 this.marks=marks;
	 }
	 
	 public void printDetails(int rollNo,String name) {
		 System.out.println("Roll No " +this.rollNo);
		 System.out.println("Name "+this.name);
	 }
	 
	 public void printDetails(boolean showMarks) {
		 if(showMarks == true) {
			 System.out.println("rollNo "+ this.rollNo);
			 System.out.println("Name "+this.name);
			 System.out.println("Marks "+this.marks);
		 }
		 else {
			 printDetails(rollNo, name);
		 }
	 }
	 
	 public static void showCollege() {
		 System.out.println(collegeName);
	 }
	
	 public void checkPassOrFail() {
		 if(marks >= 35) {
			 System.out.println("passed");
		 }
		 
		 else {
			 System.out.println("Failed");
		 }
	 }
	 
	 
}
