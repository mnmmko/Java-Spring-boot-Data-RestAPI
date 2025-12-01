package com.example.spring.data.repository;

import com.example.spring.data.model.entity.Employee.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmpRepo extends JpaRepository<Employee, Integer> {



    List<Employee> findByFirstnameIgnoreCase(String firstname);


    List<Employee> findByLastnameIgnoreCase(String lastname);


    List<Employee> findByFirstnameIgnoreCaseAndLastnameIgnoreCase(String firstname, String lastname);
}
