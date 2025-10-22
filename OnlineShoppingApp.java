public class OnlineShoppingApp {
    // Item class to store the product details
    static class Item {
        String name;
        double price;

        Item(String name, double price) {
            this.name = name;
            this.price = price;
        }

        @Override
        pu addItem(Item item) {
            cart.add(item);
        }

        void viewCart() {
            if (cart.isEmpty()) {
                System.out.println("Your shopping cart is empty.");
            } else {
                double total = 0;
                System.o