package Lesson2.model;

import Lesson2.model.Employee;
import java.math.BigDecimal;
import java.time.LocalDate;

public class MainEmployee {
    public static void main(String[] args) {

        String csvData = "John,Doe,john.doe@company.com,Software Engineer,IT,75000.50,2023-01-15\n" +
                "Jane,Smith,jane.smith@company.com,Team Lead,Finance,95000.00,2022-06-01\n" +
                "Bob,Johnson,bob.j@company.com,,Sales,,2024-03-10";

        String[] lines = csvData.split("\n");
        long id = 1;

        for (String line : lines) {
            String[] parts = line.split(",");

            if (parts.length < 7) {
                System.out.println("Ошибка: недостаточно данных: " + line);
                continue;
            }
            Employee employee = new Employee.Builder(id)
                    .firstName(parts[0].trim())
                    .lastName(parts[1].trim())
                    .email(parts[2].trim())
                    .position(parts[3].trim().isEmpty() ? null : parts[3].trim())
                    .department(parts[4].trim().isEmpty() ? null : parts[4].trim())
                    .salary(parts[5].trim().isEmpty() ? null : new BigDecimal(parts[5].trim()))
                    .hireDate(parts[6].trim().isEmpty() ? null : LocalDate.parse(parts[6].trim()))
                    .build();

            System.out.println(employee.getFirstName() + " " + employee.getLastName());
        }
    }
}