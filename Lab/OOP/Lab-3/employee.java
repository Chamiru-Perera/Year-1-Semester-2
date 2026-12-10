import java.util.Scanner;

public class Employee {
    
    private int id;
    private String name;
    private double basicSalary;
    private int performanceRating;
    
    public Employee(int id, String name, double basicSalary, int performanceRating) {
        
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
        
        if (performanceRating < 1 || performanceRating > 5) {
            
        }
        this.performanceRating = performanceRating;
    }

    public double calculateBonus() {
        double bonusPercentage = 0.0;

        switch (performanceRating) {
            case 5:
                bonusPercentage = 0.20; //20% 
                break;
            case 4:
                bonusPercentage = 0.15; //15% 
                break;
            case 3:
                bonusPercentage = 0.10; //10% 
                break;
            case 2:
                bonusPercentage = 0.05; //5% 
                break;
            case 1:
                bonusPercentage = 0.00; //No bonus 
                break;
            default:
                System.out.print("Unexpected performance rating: " );
        }

        return basicSalary * bonusPercentage;
    }

    public double calculateTotalSalary() {
        double bonus = calculateBonus();
        return basicSalary + bonus;
    }

    public void displayDetails() {
        System.out.println("\nEmployee Details:");
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Performance Rating: " + performanceRating);
        System.out.println("Bonus: " + calculateBonus());
        System.out.println("Total Salary: " + calculateTotalSalary());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
            System.out.print("Enter employee ID: ");
            int id = scanner.nextInt();

            scanner.nextLine();

            System.out.print("Enter employee name: ");
            String name = scanner.nextLine();

            System.out.print("Enter employee basic salary: ");
            double basicSalary = scanner.nextDouble();

            System.out.print("Enter employee performance rating (1-5): ");
            int performanceRating = scanner.nextInt();

            Employee employee = new Employee(id, name, basicSalary, performanceRating);

            employee.displayDetails();

            scanner.close();
    }
}