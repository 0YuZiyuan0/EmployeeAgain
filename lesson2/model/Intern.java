package Lesson2.model;

import Lesson2.builder.EmployeeBuilder;
import Lesson2.interfaces.Reportable;
import Lesson2.interfaces.Workable;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Intern extends Employee implements Workable, Reportable {

    private final String mentorName;
    private final String internshipTopic;

    public Intern(EmployeeBuilder builder) {
        super(builder);
        this.mentorName = ((Builder) builder).mentorName;
        this.internshipTopic = ((Builder) builder).internshipTopic;
    }

    public String getMentorName() {
        return mentorName;
    }

    public String getInternshipTopic() {
        return internshipTopic;
    }

    @Override
    public BigDecimal calculateBonus() {
        return BigDecimal.ZERO;
    }

    @Override
    public void work() {
        System.out.println(getFullName() + " изучает " + internshipTopic +
                " под руководством " + mentorName);
    }

    @Override
    public void takeBreak() {
        System.out.println(getFullName() + " обедает с " + mentorName);
    }

    @Override
    public String generateReport() {
        String report = "Стажер: " + getFullName() + "\n";
        report += "Тема: " + internshipTopic.toLowerCase() + "\n";
        report += "Наставник: " + mentorName + "\n";
        report += "Бонус: " + String.format("%.2f", calculateBonus().doubleValue()) + " руб.";
        return report;
    }

    public String getInternshipDescription() {
        return "Стажёр " + getFullName() + " изучает " + internshipTopic.toLowerCase() +
                ", наставник: " + mentorName;
    }

    @Override
    public String toString() {
        return "Intern{" +
                "mentorName='" + mentorName + '\'' +
                ", internshipTopic='" + internshipTopic + '\'' +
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
        private String mentorName;
        private String internshipTopic;

        public Builder(long id) {
            super(id);
        }

        public Builder mentorName(String mentorName) {
            if (mentorName == null || mentorName.trim().isEmpty()) {
                throw new IllegalArgumentException("Mentor name is required");
            }
            this.mentorName = mentorName;
            return this;
        }

        public Builder internshipTopic(String internshipTopic) {
            if (internshipTopic == null || internshipTopic.trim().isEmpty()) {
                throw new IllegalArgumentException("Internship topic is required");
            }
            this.internshipTopic = internshipTopic;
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
        public Intern build() {
            if (firstName == null || firstName.trim().isEmpty()) {
                throw new IllegalStateException("firstName is required");
            }
            if (lastName == null || lastName.trim().isEmpty()) {
                throw new IllegalStateException("lastName is required");
            }
            if (email == null || email.trim().isEmpty()) {
                throw new IllegalStateException("email is required");
            }
            if (mentorName == null || mentorName.trim().isEmpty()) {
                throw new IllegalStateException("mentorName is required");
            }
            if (internshipTopic == null || internshipTopic.trim().isEmpty()) {
                throw new IllegalStateException("internshipTopic is required");
            }
            return new Intern(this);
        }
    }
}