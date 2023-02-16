package factory_method_pattern;

public abstract class Restaurant {
    public Burger orderBurger(){
        Burger burger = createBurger();
        burger.prepare();
        return burger;
    }

    // this is the factory method that everything's based on
    public abstract Burger createBurger();
}
