
package com.training.employee.management.service;

import com.training.employee.management.dto.EmployeeRequest;
import com.training.employee.management.dto.EmployeeResponse;
import com.training.employee.management.exception.DuplicateEmployeeException;
import com.training.employee.management.exception.ResourceNotFoundException;
import com.training.employee.management.model.Employee;
import com.training.employee.management.repository.EmployeeRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    private static final Set<String> DEPARTMENTS =
            Set.of("IT", "HR", "FINANCE", "SALES", "MARKETING");

    private static final Set<String> GENDERS =
            Set.of("MALE", "FEMALE", "OTHER");

    private static final Set<String> TYPES =
            Set.of("FULL_TIME", "PART_TIME", "CONTRACT");

    public EmployeeResponse createEmployee(EmployeeRequest r) {

        validateBusinessRules(r);
        checkDuplicates(r, null);

        Integer nextId = employeeRepository
                .findTopByOrderByEmployeeIdDesc()
                .map(e -> e.getEmployeeId() + 1)
                .orElse(1);

        Employee e = new Employee(
                nextId,
                r.getFirstName().trim(),
                r.getLastName().trim(),
                normalize(r.getEmail()),
                r.getMobileNumber(),
                r.getDateOfBirth(),
                upper(r.getGender()),
                upper(r.getDepartment()),
                r.getDesignation().trim(),
                r.getSalary(),
                r.getJoiningDate(),
                upper(r.getEmploymentType()),
                r.getExperience(),
                List.copyOf(r.getSkills()),
                r.getPinCode(),
                r.getAddress().trim()
        );

        return toResponse(employeeRepository.save(e));
    }

    public List<EmployeeResponse> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public EmployeeResponse getEmployeeById(Integer id) {
        return toResponse(findEmployee(id));
    }

    public EmployeeResponse updateEmployee(Integer id, EmployeeRequest r) {

        Employee e = findEmployee(id);

        validateBusinessRules(r);
        checkDuplicates(r, id);

        e.setFirstName(r.getFirstName().trim());
        e.setLastName(r.getLastName().trim());
        e.setEmail(normalize(r.getEmail()));
        e.setMobileNumber(r.getMobileNumber());
        e.setDateOfBirth(r.getDateOfBirth());
        e.setGender(upper(r.getGender()));
        e.setDepartment(upper(r.getDepartment()));
        e.setDesignation(r.getDesignation().trim());
        e.setSalary(r.getSalary());
        e.setJoiningDate(r.getJoiningDate());
        e.setEmploymentType(upper(r.getEmploymentType()));
        e.setExperience(r.getExperience());
        e.setSkills(List.copyOf(r.getSkills()));
        e.setPinCode(r.getPinCode());
        e.setAddress(r.getAddress().trim());

        return toResponse(employeeRepository.save(e));
    }

    public void deleteEmployee(Integer id) {
        employeeRepository.delete(findEmployee(id));
    }

    public List<EmployeeResponse> getByDepartment(String department) {

        String d = upper(department);

        if (!DEPARTMENTS.contains(d))
            throw new IllegalArgumentException("Invalid department");

        return employeeRepository.findAll()
                .stream()
                .filter(e -> e.getDepartment().equals(d))
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<EmployeeResponse> getByType(String type) {

        String t = upper(type);

        if (!TYPES.contains(t))
            throw new IllegalArgumentException("Invalid employment type");

        return employeeRepository.findAll()
                .stream()
                .filter(e -> e.getEmploymentType().equals(t))
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private Employee findEmployee(Integer id) {

        return employeeRepository.findByEmployeeId(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found"));
    }

    private void validateBusinessRules(EmployeeRequest r) {

        if (!GENDERS.contains(upper(r.getGender())))
            throw new IllegalArgumentException("Invalid gender");

        if (!DEPARTMENTS.contains(upper(r.getDepartment())))
            throw new IllegalArgumentException("Invalid department");

        if (!TYPES.contains(upper(r.getEmploymentType())))
            throw new IllegalArgumentException("Invalid employment type");

        int age = Period.between(
                r.getDateOfBirth(),
                LocalDate.now()
        ).getYears();

        if (age < 18)
            throw new IllegalArgumentException(
                    "Employee must be at least 18 years old");

        if (r.getSkills().size() != r.getSkills().stream().distinct().count()) {
            throw new IllegalArgumentException(
                    "Duplicate skills are not allowed");
        }

        if (r.getJoiningDate().isBefore(r.getDateOfBirth())) {
            throw new IllegalArgumentException(
                    "Joining date cannot be earlier than date of birth");
        }
    }

    private void checkDuplicates(EmployeeRequest r, Integer currentId) {

        String email = normalize(r.getEmail());

        boolean emailExists = employeeRepository.findByEmail(email)
                .filter(e -> !Objects.equals(e.getEmployeeId(), currentId))
                .isPresent();

        if (emailExists)
            throw new DuplicateEmployeeException(
                    "Email is already registered");

        boolean mobileExists = employeeRepository
                .findByMobileNumber(r.getMobileNumber())
                .filter(e -> !Objects.equals(e.getEmployeeId(), currentId))
                .isPresent();

        if (mobileExists)
            throw new DuplicateEmployeeException(
                    "Mobile number is already registered");
    }

    private String normalize(String value) {
        return value.trim().toLowerCase(Locale.ROOT);
    }

    private String upper(String value) {
        return value.trim().toUpperCase(Locale.ROOT);
    }

    private EmployeeResponse toResponse(Employee e) {

        return new EmployeeResponse(
                e.getEmployeeId(),
                e.getFirstName(),
                e.getLastName(),
                e.getEmail(),
                e.getMobileNumber(),
                e.getDateOfBirth(),
                e.getGender(),
                e.getDepartment(),
                e.getDesignation(),
                e.getSalary(),
                e.getJoiningDate(),
                e.getEmploymentType(),
                e.getExperience(),
                e.getSkills(),
                e.getPinCode(),
                e.getAddress()
        );
    }

    public List<EmployeeResponse> searchByFirstName(String firstName) {
        return employeeRepository.findAll()
                .stream()
                .filter(e -> e.getFirstName().equalsIgnoreCase(firstName))
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<EmployeeResponse> sortBySalaryDescending() {
        return employeeRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<EmployeeResponse> getEmployeesAboveSalary(Double amount) {
        return employeeRepository.findAll()
                .stream()
                .filter(e -> e.getSalary() > amount)
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public Map<String, Double> getAverageSalaryByDepartment() {
        return employeeRepository.findAll()
                .stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)
                ));
    }

    public EmployeeResponse getHighestPaidEmployee() {
        return employeeRepository.findAll()
                .stream()
                .max(Comparator.comparing(Employee::getSalary))
                .map(this::toResponse)
                .orElseThrow(() ->
                        new ResourceNotFoundException("No employees found"));
    }

    public List<EmployeeResponse> getEmployeesJoinedBetween(
            LocalDate startDate, LocalDate endDate) {

        return employeeRepository.findAll()
                .stream()
                .filter(e -> !e.getJoiningDate().isBefore(startDate)
                        && !e.getJoiningDate().isAfter(endDate))
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
}
