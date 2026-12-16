class FoodOrder {
    // Method 1: amount based on price only
    double calculateAmount(double price) {
        return price;
    }

    // Method 2: amount based on price and quantity
    double calculateAmount(double price, int quantity) {
        return price * quantity;
    }

    // Method 3: amount based on price, quantity and delivery charge
    double calculateAmount(double price, int quantity, double deliveryCharge) {
        return (price * quantity) + deliveryCharge;
    }

    // Method 4: amount based on price, quantity, delivery charge and discount
    double calculateAmount(double price, int quantity, double deliveryCharge, double discount) {
        double total = (price * quantity) + deliveryCharge;
        return total - discount;
    }
}

public class FoodOrderManagement {
    public static void main(String[] args) {
        FoodOrder order = new FoodOrder();

        System.out.printf("Price only                         : Rs. %.2f%n",
                order.calculateAmount(120));

        System.out.printf("Price x quantity                   : Rs. %.2f%n",
                order.calculateAmount(120, 2));

        System.out.printf("Price x quantity + delivery        : Rs. %.2f%n",
                order.calculateAmount(120, 2, 30));

        System.out.printf("Price x quantity + delivery - discount: Rs. %.2f%n",
                order.calculateAmount(120, 2, 30, 20));
    }
}
