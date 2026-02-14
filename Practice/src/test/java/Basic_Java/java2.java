package Basic_Java;

class Student{
	String name;
	int id;
	long marks;
	
	public Student(String string) {
		// TODO Auto-generated constructor stub
	}

	public void score() {
		System.out.println(this.name);
	}
	
	public void Student(String name) {
		this.name=name;
	}
}




public class java2 {
	
	public static void main(String[] args) {
		
		
		Student s1 = new Student("hello");
		System.out.println(s1.name);
	}
	


}
