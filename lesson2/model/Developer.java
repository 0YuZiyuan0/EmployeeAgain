package Lesson2.model;

import Lesson2.builder.EmployeeBuilder;
import Lesson2.interfaces.Reportable;
import Lesson2.interfaces.Workable;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Developer extends Employee implements Workable, Reportable {

    private final String programmingLanguage;

    public Developer(EmployeeBuilder builder) {
        super(builder);
        this.programmingLanguage = ((Builder) builder).programmingLanguage;
    }

    public String getProgrammingLanguage() {
        return programmingLanguage;
    }

    @Override
    public BigDecimal calculateBonus() {
        if (getSalary() != null) {
            return getSalary().multiply(new BigDecimal("0.1"));
        }
        return BigDecimal.ZERO;
    }

    @Override
    public void work() {
        System.out.println(getFullName() + " пишет код на " + programmingLanguage);
    }

    @Override
    public void takeBreak() {
        System.out.println(getFullName() + " пьет кофе");
    }

    @Override
    public String generateReport() {
        String report = "Разработчик: " + getFullName() + "\n";
        report += "Язык: " + programmingLanguage + "\n";
        if (getExperienceYears() == 0) {
            report += "Опыт: нет данных\n";
        } else {
            report += "Опыт: " + getExperienceYears() + " лет\n";
        }
        report += "Бонус: " + String.format("%.2f", calculateBonus().doubleValue()) + " руб.";
        return report;
    }

    @Override
    public String toString() {
        return "Developer{" +
                "programmingLanguage='" + programmingLanguage + '\'' +
                ", id=" + getId() +
                ", firstName='" + getFirstName() + '\'' +
                ", lastName='" + getLastName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", position='" + getPosition() + '\'' +
                ", department='" + getDepartment() + '\'' +
                ", salary=" + getSalary() +
                ", hireDate=" + getHireDate() +
                ", experienceYears=" + getExperienceYears() +
                '}';
    }

    public static class Builder extends EmployeeBuilder {
        private String programmingLanguage;

        public Builder(long id) {
            super(id);
        }

        public Builder programmingLanguage(String programmingLanguage) {
            if (programmingLanguage == null || programmingLanguage.trim().isEmpty()) {
                throw new IllegalArgumentException("Programming language is required");
            }
            this.programmingLanguage = programmingLanguage;
            return this;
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
        public Developer build() {
            if (firstName == null || firstName.trim().isEmpty()) {
                throw new IllegalStateException("firstName is required");
            }
            if (lastName == null || lastName.trim().isEmpty()) {
                throw new IllegalStateException("lastName is required");
            }
            if (email == null || email.trim().isEmpty()) {
                throw new IllegalStateException("email is required");
            }
            if (programmingLanguage == null || programmingLanguage.trim().isEmpty()) {
                throw new IllegalStateException("programmingLanguage is required");
            }
            return new Developer(this);
        }
    }
}