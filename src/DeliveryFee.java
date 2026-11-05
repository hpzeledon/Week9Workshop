public class DeliveryFee {
    public static void main(String[] args) {
        double subTotal = 30;
        boolean member = true;

        if (subTotal < 0) {
            System.out.println("Invalid subtotal");
        }
        else {
                boolean freeDelivery = (subTotal >= 50) || (member && subTotal >= 30);
                double deliveryFee;
                if (freeDelivery) {
                    deliveryFee = 0.0;
                } else {
                    deliveryFee = 5.0;
                }
                double total = subTotal + deliveryFee;
                System.out.println("Delivery Fee: " + deliveryFee);
                System.out.println("Total: " + total);
        }
    }
}
