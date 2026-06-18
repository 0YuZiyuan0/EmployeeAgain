package Lesson2.model;

import Lesson2.builder.EmployeeBuilder;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Employee {

    private final long id;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String position;
    private final String department;
    private final BigDecimal salary;
    private final LocalDate hireDate;
    private final int experienceYears;

    protected Employee(EmployeeBuilder builder) {
        this.id = builder.getId();
        this.firstName = builder.getFirstName();
        this.lastName = builder.getLastName();
        this.email = builder.getEmail();
        this.position = builder.getPosition();
        this.department = builder.getDepartment();
        this.salary = builder.getSalary();
        this.hireDate = builder.getHireDate();
        this.experienceYears = builder.getExperienceYears();
    }

    public long getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPosition() { return position; }
    public String getDepartment() { return department; }
    public BigDecimal getSalary() { return salary; }
    public LocalDate getHireDate() { return hireDate; }
    public int getExperienceYears() { return experienceYears; }

    public BigDecimal calculateBonus() {
        return BigDecimal.ZERO;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", position='" + position + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                ", hireDate=" + hireDate +
                ", experienceYears=" + experienceYears +
                '}';
    }

    public static class Builder extends EmployeeBuilder {
        public Builder(long id) {
            super(id);
        }

        @Override
        public Builder firstName(String firstName) {
            super.firstName(firstName);
            return this;
        }

        @Override
        public Builder lastName(String lastName) {
            super.lastName(lastName);
            return this;
        }

        @Override
        public Builder email(String email) {
            super.email(email);
            return this;
        }

        @Override
        public Builder position(String position) {
            super.position(position);
            return this;
        }

        @Override
        public Builder department(String department) {
            super.department(department);
            return this;
        }

        @Override
        public Builder salary(BigDecimal salary) {
            super.salary(salary);
            return this;
        }

        @Override
        public Builder hireDate(LocalDate hireDate) {
            super.hireDate(hireDate);
            return this;
        }

        @Override
        public Builder experienceYears(int experienceYears) {
            super.experienceYears(experienceYears);
            return this;
        }

        @Override
        public Employee build() {
            if (firstName == null || firstName.trim().isEmpty()) {
                throw new IllegalStateException("firstName is required");
            }
            if (lastName == null || lastName.trim().isEmpty()) {
                throw new IllegalStateException("lastName is required");
            }
            if (email == null || email.trim().isEmpty()) {
                throw new IllegalStateException("email is required");
            }
            return new Employee(this);
        }
    }
}