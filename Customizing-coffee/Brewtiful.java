public class Brewtiful {
    public static void main(String[] args) {
        // 1. Plain Black Coffee
        Coffee order1 = new BlackCoffee();
        System.out.println("Order: " + order1.getDescription());
        System.out.printf("Total Cost: ₱ %.2f%n%n", order1.getCost());

        // 2. Black Coffee with Milk and Caramel Syrup
        Coffee order2 = new BlackCoffee();
        order2 = new Milk(order2);
        order2 = new CaramelSyrup(order2);

        System.out.println("Order: " + order2.getDescription());
        System.out.printf("Total Cost: ₱ %.2f%n", order2.getCost());
    }
}