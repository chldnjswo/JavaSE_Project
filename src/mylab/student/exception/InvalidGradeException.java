package mylab.student.exception;

public class InvalidGradeException extends Exception {
	private int currentGrade;
	public InvalidGradeException(String errMessage, int currentGrade) {
		// TODO Auto-generated constructor stub
		super(errMessage);
		this.currentGrade=currentGrade;
		
	}
	public int getCurrentGrade() {
		return currentGrade;
	}
	

}
