package org.example.jpa.service;

import org.example.jpa.ENTITY.Employee;
import org.example.jpa.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class employeeservice {

    private  final EmployeeRepository employeeRepository;

    public employeeservice(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }


    //addemployees
    public Employee addemp(Employee emp){
        return employeeRepository.save(emp);
    }

    //getallEmployees
    public List<Employee> getEmployee(){
        return employeeRepository.findAll();
    }

    //getbyid
    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }


    // Delete employee
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
    //update employee
    // Update employee
    public Employee updateEmployee(Long id, Employee updatedEmp) {

        Employee existingEmp = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        existingEmp.setName(updatedEmp.getName());
        existingEmp.setEmail(updatedEmp.getEmail());


        return employeeRepository.save(existingEmp);
    }
    public Optional<Employee> findByName(String Name)
    {
        return employeeRepository.findByName(Name);
    }
    public Optional<Employee> findByEmail1(String email){
        return employeeRepository.findByEmail(email);
    }
    public Page<Employee> getEmployees(int page, int size,String direction,String field) {
        Sort by = Sort.by(Sort.Direction.fromString(direction), field);
        Pageable pageable = PageRequest.of(page, size,by);
//        Sort.by(Sort.Direction.ASC,"id");

        return employeeRepository.findAll(pageable);
    }
}

