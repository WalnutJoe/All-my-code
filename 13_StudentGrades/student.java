package lab9;

import java.util.Arrays;

public class student {
	
	private String first;
	private String surname;
	private int studentId;
	
	private int numCourses;
	private int[] grades;
	
	public student(String f, String s, int i) {
		first = f;
		surname = s;
		if (i >= 10_000_000 && i <= 999_999_999) {
			studentId = i;
		} else {
			int a = 10_000_000;
			int b = 99_999_999;
			studentId = (int)((b-a+1)*Math.random())+a;
		}
	}
	
	public student(String f, String s) {
		int a = 10_000_000;
		int b = 99_999_999;
		studentId = (int)((b-a+1)*Math.random())+a;
		this.first = f;
		this.surname = s;
	}
	public void addGrade(int g) {
		if (numCourses == 0) {
			numCourses++;
			grades = new int[1];
			grades[0] = g;
		} else {
			numCourses++;
			int[] newGrades = new int[numCourses];
			for (int i = 0; i < grades.length; i++) {
				newGrades[i] = grades[i];
			}
			newGrades[numCourses - 1] = g;
			grades = newGrades;
		}
	}
	public double getAverage() {
		System.out.println(Arrays.toString(grades));
		if (numCourses == 0)
			return 0;
		double sum = 0;
		for (int g : grades) {
			sum += g;
		}
	    double average = sum / numCourses;
		return average;
	}
	public String generateEmailAddress() {
		String mail1 = first.substring(0, 1).toLowerCase();
		String mail2 = surname.substring(surname.lastIndexOf(" ")+1).toLowerCase();
		String alias = mail1 + mail2 + "@alumni.ubc.ca";
		return alias;
	}
}

