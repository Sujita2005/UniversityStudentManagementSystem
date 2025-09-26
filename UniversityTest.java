package Projects;


public class UniversityTest {

	public static void main(String[] args) {
		
		Student s1=new Student(1,"sujita",70);
		 s1.printDetails(1, "Sujita");
		 s1.printDetails(true);
		 s1.checkPassOrFail();
		 s1.showCollege();
		 
		Student s2=new Student(2,"suhani",72);
		s2.printDetails(2, "Suhani");
		 s2.printDetails(true);
		 s2.checkPassOrFail();
		 s2.showCollege();
		 
		Student s3=new Student(3,"sudha");
		s3.printDetails(3, "Sudha");
		 s3.printDetails(true);
		 s3.checkPassOrFail();
		 s3.showCollege();
	}

}
