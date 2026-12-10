class Meal {
    protected String orderID;
    protected String customerName;
    protected int quantity;

    public Meal() {
        this.orderID = "C0";
        this.customerName = "Unknown";
        this.quantity = 0;
    }

    public Meal(String orderID, String customerName, int quantity) {
        this.orderID = orderID;
        this.customerName = customerName;
        this.quantity = quantity;
    }

    public void displayOrderDetails() {
        System.out.println("Order ID: " + orderID);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Quantity: " + quantity);
    }

    public double calculateBill() {
        return 10.00 * quantity;
    }

    public double calculateBill(int couponAmount) {
        double baseBill = calculateBill();
        return baseBill - couponAmount;
    }
}

class RegularMeal extends Meal {
    private boolean isVegetarian;

    public RegularMeal() {
        super();
        this.isVegetarian = false;
    }

    public RegularMeal(String orderID, String customerName, int quantity, boolean isVegetarian) {
        super(orderID, customerName, quantity);
        this.isVegetarian = isVegetarian;
    }

    @Override
    public double calculateBill() {
        return 10.00 * quantity;
    }

    @Override
    public void displayOrderDetails() {
        super.displayOrderDetails();
        System.out.println("Meal Type: " + (isVegetarian ? "Vegetarian" : "Non-Veg"));
        System.out.println("Total Bill: $" + calculateBill());
    }
}

class ComboMeal extends Meal {
    private boolean includesDrinkAndDessert;

    public ComboMeal(String orderID, String customerName, int quantity, boolean includesDrinkAndDessert) {
        super(orderID, customerName, quantity);
        this.includesDrinkAndDessert = includesDrinkAndDessert;
    }

    @Override
    public double calculateBill() {
        double totalCost = 15.00 * quantity;
        if (includesDrinkAndDessert) {
            totalCost += 4.00;
        }
        return totalCost;
    }

    @Override
    public void displayOrderDetails() {
        super.displayOrderDetails();
        System.out.println("Includes Drinks and Dessert: " + (includesDrinkAndDessert ? "Yes" : "No"));
        System.out.println("Total Bill: $" + calculateBill());
    }
}


class RestaurantApp {
    public static void main(String[] args) {
        RegularMeal regularMeal = new RegularMeal("C000", "Guest", 0, true);

        ComboMeal comboMeal = new ComboMeal("C102", "Alice Green", 2, true);

        System.out.println("--- Regular Meal ---");
        regularMeal.displayOrderDetails();
        System.out.println("Bill with $2 coupon: $" + regularMeal.calculateBill(2));
        System.out.println();

        System.out.println("--- Combo Meal ---");
        comboMeal.displayOrderDetails();
        System.out.println("Bill with $3 coupon: $" + comboMeal.calculateBill(3));
        System.out.println();
    }
}