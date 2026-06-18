package lesson1;

import java.math.BigDecimal;

public class Manager extends Employee implements Workable, Reportable {

    private int teamSize;
    private String departmentName;

    private Manager(Builder builder) {
        super(builder);
        this.teamSize = builder.teamSize;
        this.departmentName = builder.departmentName;
    }

    // ✅ Добавляем метод calculateBonus()
    @Override
    public BigDecimal calculateBonus() {
        return getSalary().multiply(BigDecimal.valueOf(0.2))
                .add(BigDecimal.valueOf(teamSize * 50));
    }

    @Override
    public void work() {
        System.out.println(getFirstName() + " управляет отделом " + departmentName + " (" + teamSize + " человек)");
    }

    @Override
    public void takeBreak() {
        System.out.println(getFirstName() + " проводит встречу с клиентом");
    }

    public String getDepartmentInfo() {
        return "Отдел " + departmentName.toUpperCase() + " (размер команды: " + teamSize + ")";
    }

    @Override
    public String generateReport() {
        String report = "Менеджер: " + getFullName() + "\n";
        report += "Отдел: " + departmentName + "\n";
        report += "Команда: " + teamSize + " человек\n";
        report += "Бонус: " + String.format("%.2f", calculateBonus().doubleValue()) + " руб.";
        return report;
    }

    public static class Builder extends Employee.Builder {
        private int teamSize;
        private String departmentName;

        public Builder(long id) {
            super(id);
        }

        public Builder departmentName(String departmentName) {
            if (departmentName == null || departmentName.trim().length() < 3) {
                throw new IllegalArgumentException("Название отдела должно быть не менее 3 символов");
            }
            this.departmentName = departmentName;
            return this;
        }

        public Builder teamSize(int teamSize) {
            if (teamSize < 0) {
                throw new IllegalArgumentException("Размер команды не может быть отрицательным");
            }
            this.teamSize = teamSize;
            return this;
        }

        @Override
        public Manager build() {
            if (firstName == null || lastName == null || email == null) {
                throw new IllegalStateException("Заполните обязательные поля");
            }
            if (departmentName == null) {
                throw new IllegalStateException("Название отдела необходимо указать для должности менеджера.");
            }
            return new Manager(this);
        }

        @Override
        public String toString() {
            return "Manager{" +
                    super.toString() +
                    ", Размер команды: " + teamSize +
                    '}';
        }
    }
}