package com.pup.taguig.app;

import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import com.pup.taguig.app.model.Calculator;
import com.pup.taguig.app.model.Student;
import com.pup.taguig.app.model.User;

@SpringBootApplication
@EntityScan("com.pup.taguig.app.model")
public class SpringBootWeb1Application {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootWeb1Application.class, args);
		
		System.out.println("Hello World!");
		
//		User user = new User();
//		user.setFirstName("Dann Kyle");
//		user.setLastName("Jundam");
//		user.setAge(3);
		
		User user = new User("Dann Kyle", "Jundam", 3);
		
		System.out.println(user.toString());
		
//		Calculator calculator = new Calculator(10, 2);
//		
//		System.out.println(calculator.add());
//		System.out.println(calculator.subtract());
//		System.out.println(calculator.multiply());
//		System.out.println(calculator.divide());
//		
//		List<Student> students = new ArrayList<>();
//		
//		Student st1 = new Student((long) 1,"Dann", "Jundam", 87, 92);
//		Student st2 = new Student((long) 2,"Jermaine", "Agulto", 89, 94);
//		Student st3 = new Student((long) 3,"Frankie", "Espinola", 86, 94);
//		Student st4 = new Student((long) 4,"John", "Bautista", 74, 73);
//		Student st5 = new Student((long) 5,"Josh", "Serohijos", 78, 71);
//		
//		students.add(st1);
//		students.add(st2);
//		students.add(st3);
//		students.add(st4);
//		students.add(st5);
//		
////		students.add(new Student("Josh", "Serohijos", 78, 71));
//
//		for (Student student : students) {
//			System.out.println(student.getFirstName() 
//					+ " " 
//					+ student.getLastName() 
//					+ " - "
//					+ student.compute()
//					+ " - "
//					+ student.evaluate());
//		}
	}

}
