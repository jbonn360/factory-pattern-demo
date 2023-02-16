package factory_method_pattern;

public class Main {
    private static Restaurant restaurant;

    // > this pattern should be used when you have no idea of
    // the exact types of the objects your code will work with
    // > this pattern makes it easy to extend the product construction
    // code independently of the rest of the application
    // > allows introduction of new products without breaking
    //existing code (open/close principle)
    // > centralizes the product creation code in one place in
    // the program
    public static void main(String[] args) {
        restaurant = new BeefBurgerRestaurant();
        Burger beefBurger = restaurant.orderBurger();

        restaurant = new VeggieBurgerRestaurant();
        Burger veggieBurger = restaurant.orderBurger();
    }
}