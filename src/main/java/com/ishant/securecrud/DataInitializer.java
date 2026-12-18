package com.ishant.securecrud;

import com.ishant.securecrud.model.AppUser;
import com.ishant.securecrud.model.Employee;
import com.ishant.securecrud.repository.AppUserRepository;
import com.ishant.securecrud.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

/** Seeds demo users and employees on startup. */
@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seed(AppUserRepository users, EmployeeRepository employees, PasswordEncoder encoder) {
        return args -> {
            if (users.count() == 0) {
                users.save(new AppUser("admin", encoder.encode("admin123"), "ROLE_ADMIN"));
                users.save(new AppUser("user", encoder.encode("user123"), "ROLE_USER"));
            }
            if (employees.count() == 0) {
                employees.save(create("Aarav Sharma", "aarav@example.com", "Engineering", 65000.0));
                employees.save(create("Priya Patil", "priya@example.com", "HR", 48000.0));
                employees.save(create("Rohan Deshmukh", "rohan@example.com", "Finance", 52000.0));
            }
        };
    }

    private Employee create(String name, String email, String dept, Double salary) {
        Employee e = new Employee();
        e.setName(name);
        e.setEmail(email);
        e.setDepartment(dept);
        e.setSalary(salary);
        return e;
    }
}
