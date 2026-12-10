
package com.training.employee.management.repository;

import com.training.employee.management.model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepository
        extends MongoRepository<Employee, String> {

    Optional<Employee> findByEmail(String email);

    Optional<Employee> findByMobileNumber(String mobileNumber);

    Optional<Employee> findByEmployeeId(Integer employeeId);

    Optional<Employee> findTopByOrderByEmployeeIdDesc();
}
