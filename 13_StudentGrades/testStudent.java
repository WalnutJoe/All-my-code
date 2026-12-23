package lab9;

public class testStudent {
	public static void main(String[] args) {
		student s1 = new student("Jim", "Nastos", 300123456);
		student s2 = new student("Joe", "Kurumi All");
		
		s1.addGrade(45);
		s1.addGrade(95);
		s1.addGrade(65);
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s2.generateEmailAddress());
		System.out.println(s1.getAverage());
		
	}
}
