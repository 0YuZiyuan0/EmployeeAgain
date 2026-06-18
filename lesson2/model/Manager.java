package Lesson2.model;

import Lesson2.builder.EmployeeBuilder;
import Lesson2.interfaces.Reportable;
import Lesson2.interfaces.Workable;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Manager extends Employee implements Workable, Reportable {

    private final int teamSize;
    private final String departmentName;

    public Manager(EmployeeBuilder builder) {
        super(builder);
        this.teamSize = ((Builder) builder).teamSize;
        this.departmentName = ((Builder) builder).departmentName;
    }

    public int getTeamSize() {
        return teamSize;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    @Override
    public BigDecimal calculateBonus() {
        if (getSalary() != null) {
            return getSalary().multiply(BigDecimal.valueOf(0.2))
                    .add(BigDecimal.valueOf(teamSize * 50));
        } else {
            return BigDecimal.valueOf(teamSize * 50);
        }
    }

    @Override
    public void work() {
        System.out.println(getFullName() + " управляет отделом " + departmentName +
                " (" + teamSize + " человек)");
    }

    @Override
    public void takeBreak() {
        System.out.println(getFullName() + " проводит встречу с клиентом");
    }

    @Override
    public String generateReport() {
        String report = "Менеджер: " + getFullName() + "\n";
        report += "Отдел: " + departmentName + "\n";
        report += "Команда: " + teamSize + " человек\n";
        if (getExperienceYears() == 0) {
            report += "Опыт: нет данных\n";
        } else {
            report += "Опыт: " + getExperienceYears() + " лет\n";
        }
        report += "Бонус: " + String.format("%.2f", calculateBonus().doubleValue()) + " руб.";
        return report;
    }

    public String getDepartmentInfo() {
        return "Отдел " + departmentName.toUpperCase() +
                " (размер команды: " + teamSize + ")";
    }

    @Override
    public String toString() {
        return "Manager{" +
                "teamSize=" + teamSize +
                ", departmentName='" + departmentName + '\'' +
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
        private int teamSize;
        private String departmentName;

        public Builder(long id) {
            super(id);
        }

        public Builder teamSize(int teamSize) {
            if (teamSize < 0) {
                throw new IllegalArgumentException("teamSize cannot be negative");
            }
            this.teamSize = teamSize;
            return this;
        }

        public Builder departmentName(String departmentName) {
            if (departmentName == null || departmentName.trim().isEmpty()) {
                throw new IllegalArgumentException("departmentName is required");
            }
            this.departmentName = departmentName;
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
        public Manager build() {
            if (firstName == null || firstName.trim().isEmpty()) {
                throw new IllegalStateException("firstName is required");
            }
            if (lastName == null || lastName.trim().isEmpty()) {
                throw new IllegalStateException("lastName is required");
            }
            if (email == null || email.trim().isEmpty()) {
                throw new IllegalStateException("email is required");
            }
            if (departmentName == null || departmentName.trim().isEmpty()) {
                throw new IllegalStateException("departmentName is required");
            }
            return new Manager(this);
        }
    }
}