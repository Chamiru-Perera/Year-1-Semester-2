class Driver {
    private String driverID;
    private String driverName;
    private double baseSalary;
    private int performanceScore;

    public Driver(String driverID, String driverName) {
        this.driverID = driverID;
        this.driverName = driverName;
        this.baseSalary = 0.0;
        this.performanceScore = 1; 
    }

    public Driver(double baseSalary) {
        this.driverID = "D1002"; 
        this.driverName = "Emily Davis"; 
        this.baseSalary = baseSalary;
        this.performanceScore = 1; 
    }

    public Driver(String driverID, String driverName, double baseSalary, int performanceScore) {
        this.driverID = driverID;
        this.driverName = driverName;
        this.baseSalary = 5000;
        setPerformanceScore(performanceScore); 
    }

    public String getDriverID() {
        return driverID;
    }

    public void setDriverID(String driverID) {
        this.driverID = driverID;
    }

    public int getPerformanceScore() {
        return performanceScore;
    }

    public void setPerformanceScore(int performanceScore) {
        if (performanceScore < 1 || performanceScore > 5) {
            this.performanceScore = 1; 
        } else {
            this.performanceScore = performanceScore;
        }
    }

    public double calculateBonus() {
        return calculateBonus(this.performanceScore); 
    }

    public double calculateBonus(int performanceScore) {
        double bonusPercentage = 0.0;
        switch (performanceScore) {
            case 5: 
                bonusPercentage = 0.25; 
                break;
            case 4: 
                bonusPercentage = 0.20; 
                break;
            case 3: 
                bonusPercentage = 0.15; 
                break;
            case 2: 
                bonusPercentage = 0.10; 
                break;
            case 1: 
                bonusPercentage = 0.00; 
                break;
        }
        return baseSalary * bonusPercentage;
    }

    public double calculateTotalSalary() {
        return baseSalary + calculateBonus();
    }

    public void displayDetails() {
        System.out.println("Driver ID: " + driverID);
        System.out.println("Driver Name: " + driverName);
        System.out.println("Base Salary: " + baseSalary);
        System.out.println("Performance Score: " + performanceScore);
        System.out.println("Bonus: " + calculateBonus());
        System.out.println("Total Salary: " + calculateTotalSalary());
    }

    public static void main(String[] args) {
        Driver driver1 = new Driver("D1001", "John Smith", 4000, 5);
        Driver driver2 = new Driver(3500); 
        Driver driver3 = new Driver("D1003", "Michael Johnson",5000, 1); 
        
        driver1.displayDetails();
        System.out.println();
        
        driver2.setDriverID("D1002");
        driver2.setPerformanceScore(3);
        driver2.displayDetails();
        System.out.println();
        
        driver3.setPerformanceScore(1); 
        driver3.displayDetails();
    }
}
