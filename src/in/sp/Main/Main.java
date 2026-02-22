package in.sp.Main;

import in.sp.Student.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		
		String path = "in/sp/resources/applicationContext.xml";
		ApplicationContext context = new ClassPathXmlApplicationContext(path);
		
		Student student = context.getBean("student", Student.class);
		student.display();
	}
}
