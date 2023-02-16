package simple_factory_idiom;

import simple_factory_idiom.Burger;
import simple_factory_idiom.Restaurant;

public class Main {

    private static Restaurant restasurant = new Restaurant();

    public static void main(String[] args) {
        Burger burger;

        burger = restasurant.orderBurger("beef");
    }
}