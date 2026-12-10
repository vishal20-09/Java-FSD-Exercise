package com.training.employee.management.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.util.List;

public class EmployeeRequest {

    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 50)
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 50)
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email")
    private String email;

    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "^[0-9]{10}$")
    private String mobileNumber;

    @NotNull
    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;

    @NotBlank
    private String gender;

    @NotBlank
    private String department;

    @NotBlank
    @Size(min = 3, max = 50)
    private String designation;

    @NotNull
    @DecimalMin(value = "10000.00")
    private Double salary;

    @NotNull
    @FutureOrPresent
    private LocalDate joiningDate;

    @NotBlank
    private String employmentType;

    @NotNull
    @Min(0)
    @Max(40)
    private Integer experience;

    @NotEmpty
    @Size(max = 5)
    private List<@NotBlank String> skills;

    @NotBlank
    @Pattern(regexp = "^[0-9]{6}$")
    private String pinCode;

    @NotBlank
    @Size(min = 10, max = 200)
    private String address;

    // Getters and Setters

    public String getFirstName() { return firstName; }
    public void setFirstName(String v) { firstName = v; }

    public String getLastName() { return lastName; }
    public void setLastName(String v) { lastName = v; }

    public String getEmail() { return email; }
    public void setEmail(String v) { email = v; }

    public String getMobileNumber() { return mobileNumber; }
    public void setMobileNumber(String v) { mobileNumber = v; }

    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate v) { dateOfBirth = v; }

    public String getGender() { return gender; }
    public void setGender(String v) { gender = v; }

    public String getDepartment() { return department; }
    public void setDepartment(String v) { department = v; }

    public String getDesignation() { return designation; }
    public void setDesignation(String v) { designation = v; }

    public Double getSalary() { return salary; }
    public void setSalary(Double v) { salary = v; }

    public LocalDate getJoiningDate() { return joiningDate; }
    public void setJoiningDate(LocalDate v) { joiningDate = v; }

    public String getEmploymentType() { return employmentType; }
    public void setEmploymentType(String v) { employmentType = v; }

    public Integer getExperience() { return experience; }
    public void setExperience(Integer v) { experience = v; }

    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> v) { skills = v; }

    public String getPinCode() { return pinCode; }
    public void setPinCode(String v) { pinCode = v; }

    public String getAddress() { return address; }
    public void setAddress(String v) { address = v; }
}
