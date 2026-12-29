package mylab.student.control;

import mylab.student.entity.Student;
import mylab.student.exception.InvalidGradeException;

public class StudentTest {
	public static void main(String[] args) {
		try {
			Student student = new Student(1234,"김민수", "컴퓨터공학 ", 3);
			student.setGrade(5);
			System.out.println("학번: "+student.getStudentId());
			System.out.println("이름: "+student.getName());
			System.out.println("전공: "+student.getMajor());
			System.out.println("학년: "+student.getGrade());
			
		}catch (InvalidGradeException e) {
			// TODO: handle exception
			System.err.println("Error: "+ e.getMessage());
		}
	}

}
