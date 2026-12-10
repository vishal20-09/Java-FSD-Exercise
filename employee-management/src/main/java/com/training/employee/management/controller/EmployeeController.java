package com.training.employee.management.controller;

import com.training.employee.management.dto.EmployeeRequest;
import com.training.employee.management.dto.EmployeeResponse;
import com.training.employee.management.service.EmployeeService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // 1. Create Employee
    @PostMapping
    public ResponseEntity<EmployeeResponse> createEmployee(
            @Valid @RequestBody EmployeeRequest request) {

        EmployeeResponse response =
                employeeService.createEmployee(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // 2. Get All Employees
    @GetMapping
    public ResponseEntity<List<EmployeeResponse>> getAllEmployees() {

        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    // 3. Get Employee By ID
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getEmployeeById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }

    // 4. Update Employee
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponse> updateEmployee(
            @PathVariable Integer id,
            @Valid @RequestBody EmployeeRequest request) {

        return ResponseEntity.ok(
                employeeService.updateEmployee(id, request));
    }

    // 5. Delete Employee
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(
            @PathVariable Integer id) {

        employeeService.deleteEmployee(id);

        return ResponseEntity.noContent().build();
    }

    // 6. Filter By Department
    @GetMapping("/department/{department}")
    public ResponseEntity<List<EmployeeResponse>> getByDepartment(
            @PathVariable String department) {

        return ResponseEntity.ok(
                employeeService.getByDepartment(department));
    }

    // 7. Filter By Employment Type
    @GetMapping("/type/{type}")
    public ResponseEntity<List<EmployeeResponse>> getByType(
            @PathVariable String type) {

        return ResponseEntity.ok(
                employeeService.getByType(type));
    }
    @GetMapping("/search/{firstName}")
public ResponseEntity<List<EmployeeResponse>> searchByFirstName(
        @PathVariable String firstName) {

    return ResponseEntity.ok(
            employeeService.searchByFirstName(firstName)
    );
}
@GetMapping("/sort/salary")
public ResponseEntity<List<EmployeeResponse>> sortBySalary() {
    return ResponseEntity.ok(
            employeeService.sortBySalaryDescending()
    );
}
@GetMapping("/salary/above/{amount}")
public ResponseEntity<List<EmployeeResponse>> getEmployeesAboveSalary(
        @PathVariable Double amount) {
    return ResponseEntity.ok(
            employeeService.getEmployeesAboveSalary(amount)
    );
}
@GetMapping("/average-salary")
public ResponseEntity<Map<String, Double>> getAverageSalaryByDepartment() {
    return ResponseEntity.ok(
            employeeService.getAverageSalaryByDepartment()
    );
}
}