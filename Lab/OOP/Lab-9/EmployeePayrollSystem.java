public class EmployeePayrollSystem {

    static abstract class Employee {
        protected String empId;
        protected String name;

        public Employee(String empId, String name) {
            this.empId = empId;
            this.name = name;
        }

        public abstract double calculateSalary();
    }

    interface Payable {
        void generatePayslip();
    }

    static class PermanentEmployee extends Employee implements Payable {
        private double monthlySalary;

        public PermanentEmployee(String empId, String name, double monthlySalary) {
            super(empId, name);
            this.monthlySalary = monthlySalary;
        }

        @Override
        public double calculateSalary() {
            return monthlySalary;
        }

        @Override
        public void generatePayslip() {
            System.out.println("Payslip for Permanent Employee");
            System.out.println("ID: " + empId);
            System.out.println("Name: " + name);
            System.out.println("Monthly Salary: $" + calculateSalary());
            System.out.println();
        }
    }

    static class ContractEmployee extends Employee implements Payable {
        private int hoursWorked;
        private double hourlyRate;

        public ContractEmployee(String empId, String name, int hoursWorked, double hourlyRate) {
            super(empId, name);
            this.hoursWorked = hoursWorked;
            this.hourlyRate = hourlyRate;
        }

        @Override
        public double calculateSalary() {
            return hoursWorked * hourlyRate;
        }

        @Override
        public void generatePayslip() {
            System.out.println("Payslip for Contract Employee");
            System.out.println("ID: " + empId);
            System.out.println("Name: " + name);
            System.out.println("Total Hours: " + hoursWorked);
            System.out.println("Hourly Rate: $" + hourlyRate);
            System.out.println("Salary: $" + calculateSalary());
            System.out.println();
        }
    }

    public static void main(String[] args) {
        PermanentEmployee pEmp = new PermanentEmployee("E001", "Perera", 50000);
        ContractEmployee cEmp = new ContractEmployee("E002", "Jayalath", 120, 300);

        pEmp.generatePayslip();
        cEmp.generatePayslip();
    }
}