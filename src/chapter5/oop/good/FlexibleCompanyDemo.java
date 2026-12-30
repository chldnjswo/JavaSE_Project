package chapter5.oop.good;

public class FlexibleCompanyDemo {
    public static void main(String[] args) {
        Manager manager = new Manager("hi", 300);
        manager.getDepartment();
        Employee manager2 = new Manager("hi2", 200 );
        
        Manager m = (Manager)manager2;
        m.getDepartment();
        Employee[] emps = new Employee[3];
        emps[0] = new MereClerk("철수", 200);
        emps[1] = new MereClerk("영희", 100);
        emps[2] = new Manager("홍길동", 200);
        for (Employee employee : emps) {
        	System.out.println("현재 월급입니다.");
        	System.out.println(employee.getName()+"의 현재 월급은 "+ employee.getSalary() + " 만원 입니다.");
        	 System.out.println("올린 후의 월급입니다.");
             
             employee.manageSalary(10);
             System.out.println(employee.getName() + "의 현재 월급은 " + employee.getSalary() + " 만원 입니다.");
		}
        
        
        
   }
}

