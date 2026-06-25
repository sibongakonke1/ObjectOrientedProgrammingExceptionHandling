package OOPPart3;

public class Student {
	private String name;
	private int age;
	private String course;
	
	
	public Student(String name,int age,String course) {
		this.name=name;
		this.age=age;
		this.course=course; }
				
		public String getName(){
			return name;
		}
		
		public int getAge() {
			if(age<=0  || age>120) {
				System.out.println("Invalid age, age has to be greater than 0, and less than 129");
			return age;
		} else {
			
		return age; }
		}
			
		public String getCourse(){
			return course;
		}
			
		public static void main (String[] args){
			Student details= new Student("Angel",126, "Computer Science");
			System.out.println("Student name: "+details.getName());
			System.out.println("Age: "+details.getAge());
			System.out.println("Course: "+ details.getCourse());						
		}
					
	}


