package simple_factory_idiom;

public class SimpleBurgerFactory {
    public Burger createBurger(String burgerType){
        Burger burger;

        if("beef".equals(burgerType))
            burger = new BeefBurger();
        else if("veggie".equals(burgerType))
            burger = new VeggieBurger();
        else
            throw new Error("Unrecognised burger type");

        return burger;
    }
}
