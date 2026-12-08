
package edu.haramaya.cosc3053.day09;

public class PayrollEngine {

    // Parent abstract class
    public static abstract class Employee {
        private final String id;
        private final String name;

        public Employee(String id, String name) {
            this.id = id;
            this.name = name;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public abstract double calculatePay();
    }

    // TODO 9.1: Full-time employee
    public static class FullTimeEmployee extends Employee {
        private final double monthlySalary;

        public FullTimeEmployee(String id, String name, double monthlySalary) {
            super(id, name);
            if (!Double.isFinite(monthlySalary) || monthlySalary < 0) {
                throw new IllegalArgumentException("Invalid monthly salary.");
            }
            this.monthlySalary = monthlySalary;
        }

        @Override
        public double calculatePay() {
            return monthlySalary;
        }
    }

    // TODO 9.2: Contract employee
    public static class ContractEmployee extends Employee {
        private final double hourlyRate;
        private final double hoursWorked;

        public ContractEmployee(String id, String name,
                                double hourlyRate, double hoursWorked) {
            super(id, name);

            if (!Double.isFinite(hourlyRate) || hourlyRate < 0 ||
                    !Double.isFinite(hoursWorked) || hoursWorked < 0) {
                throw new IllegalArgumentException("Invalid contract payment details.");
            }

            this.hourlyRate = hourlyRate;
            this.hoursWorked = hoursWorked;
        }

        @Override
        public double calculatePay() {
            return hourlyRate * hoursWorked;
        }
    }

    // TODO 9.3: Polymorphic payroll processor
    public static void processPayroll(Employee[] employees) {
        for (Employee employee : employees) {
            if (employee == null) {
                continue;
            }

            System.out.printf(
                    "Employee ID: %s | Name: %s | Pay: %.2f%n",
                    employee.getId(),
                    employee.getName(),
                    employee.calculatePay()
            );
        }
    }

    public static void main(String[] args) {
        System.out.println("Day 09 Payroll Hierarchy Challenge");

        // Optional test: uncomment to test the payroll processor.
        /*
        Employee[] employees = {
            new FullTimeEmployee("EMP001", "Abebe", 25000.00),
            new ContractEmployee("EMP002", "Kebede", 300.00, 80)
        };

        processPayroll(employees);
        */
    }
}
