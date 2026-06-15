package net.java.springboot_backend;

import net.java.springboot_backend.model.Employee;
import net.java.springboot_backend.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringbootBackendApplication implements CommandLineRunner {

	@Autowired
	private EmployeeRepository employeeRepository;

	public static void main(String[] args) {
		SpringApplication.run(SpringbootBackendApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Employee employee = new Employee(); // obj
		employee.setFirstName("Ritesh");
		employee.setLastName("Singh");
		employee.setEmailId("singhritesh@gmail.com");
		employeeRepository.save(employee);

		Employee employee1 = new Employee(); // obj
		employee1.setFirstName("Ganesh");
		employee1.setLastName("Bijay");
		employee1.setEmailId("ganesh@gmail.com");
		employeeRepository.save(employee1);
	}
}