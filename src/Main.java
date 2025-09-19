public class Main {
    public static void main(String[] args) {
        // Seasonal maintenance costs
        double springCost = 150.00;
        double summerCost = 200.00;
        double fallCost = 175.00;
        double winterCost = 225.00;

        // Total yearly cost
        double totalCost = springCost + summerCost + fallCost + winterCost;

        // Output
        System.out.println("Spring Maintenance Cost: $" + springCost);
        System.out.println("Summer Maintenance Cost: $" + summerCost);
        System.out.println("Fall Maintenance Cost: $" + fallCost);
        System.out.println("Winter Maintenance Cost: $" + winterCost);
        System.out.println("Total Yearly Maintenance Cost: $" + totalCost);
    }
}