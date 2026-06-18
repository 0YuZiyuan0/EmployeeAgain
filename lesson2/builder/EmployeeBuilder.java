package Lesson2.builder;

import Lesson2.model.Employee;
import java.math.BigDecimal;
import java.time.LocalDate;

public abstract class EmployeeBuilder {
    protected long id;
    protected String firstName;
    protected String lastName;
    protected String email;


    protected String position;
    protected String department;
    protected BigDecimal salary;
    protected LocalDate hireDate;
    protected int experienceYears;

    // КОНСТРУКТОР с id (обязательное поле)
    public EmployeeBuilder(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID не может быть меньше 1");
        }
        this.id = id;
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


    public EmployeeBuilder firstName(String firstName) {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("First Name cannot be null or empty");
        }
        this.firstName = firstName;
        return this;
    }
    // мкетоды сеттеры (возвращают this для цепочки вызовов)
    //return this  > позволяет писать цепочки: .firstName("John").lastName("Doe").email("john@example.com")
    public EmployeeBuilder lastName(String lastName) {
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("Last Name cannot be null or empty");
        }
        this.lastName = lastName;
        return this;
    }

    public EmployeeBuilder email(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        this.email = email;
        return this;
    }

    public EmployeeBuilder position(String position) {
        this.position = position;
        return this;
    }

    public EmployeeBuilder department(String department) {
        this.department = department;
        return this;
    }

    public EmployeeBuilder salary(BigDecimal salary) {
        if (salary != null && salary.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }
        this.salary = salary;
        return this;
    }

    public EmployeeBuilder hireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
        return this;
    }

    public EmployeeBuilder experienceYears(int experienceYears) {
        if (experienceYears < 0) {
            throw new IllegalArgumentException("Experience years cannot be negative");
        }
        this.experienceYears = experienceYears;
        return this;
    }

    public abstract Employee build();
    //каждый наследник сам решает, как создавать свой тип сотрудника
}