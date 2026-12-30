package org.example.jpa.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.jpa.ENTITY.Employee;
import org.example.jpa.service.employeeservice;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@Tag(name="Employee API'S" ,  description = "Employee Management System")
@RestController
public class EmployeeController {
    private final employeeservice employeeService;

    public EmployeeController(employeeservice employeeService) {
        this.employeeService = employeeService;
    }

    //addemp
    @Operation(summary = "add all employees")
    @PostMapping("/add")
    public Employee addemp(@RequestBody Employee emp){
        return employeeService.addemp(emp);

    }
    @Operation(summary = "get employyes by name")
    @GetMapping("/getbyname/{name}")
    public Optional<Employee> findEmpByname(@Parameter(description = "Employee name") @PathVariable String name ){
        return employeeService.findByName(name);
    }
    public Optional<Employee> findbyEmail1(@Parameter(description = "Employee name") @PathVariable String email ) {
        return employeeService.findByEmail1(email);
    }

@Operation(summary = "get all employyes")
    @GetMapping("/getallemp")
    public List<Employee> getemp(){
        return employeeService.getEmployee();
    }

    @Operation(summary = "get all employyes by id")
    @GetMapping("/getempbyid/{id}")
    public Optional<Employee> getbyid(@Parameter(description = "Employee id")@PathVariable Long id){
        return employeeService.getEmployeeById(id);
    }


    // Delete employee
    @Operation(summary = "delete  employyes by id")
    @DeleteMapping("/deletebyid/{id}")
    public String deleteEmployee(@Parameter(description = "Employee name") @PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return "Employee deleted successfully";
    }

    @Operation(summary = "update  all employyes")
    @PutMapping("/id/{id}")
   public Employee updateempid(@Parameter(description = "Employee id") @PathVariable Long id, @RequestBody Employee emp){
        return employeeService.updateEmployee(id,emp);
    }
    @GetMapping("/pagination")
    public Page<Employee> getEmployees(
            @RequestParam(required = false ,defaultValue = "0") int page,
            @RequestParam(required = false ,defaultValue = "5") int size,
            @RequestParam(required = false ,defaultValue = "ASC")String direction,
            @RequestParam(required = false ,defaultValue = "name")String field
            )
    {

        return employeeService.getEmployees(page, size,direction,field);
    }
}
