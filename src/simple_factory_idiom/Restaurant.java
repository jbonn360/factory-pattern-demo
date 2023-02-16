package simple_factory_idiom;

public class Restaurant {
    private final SimpleBurgerFactory burgerFactory;

    public Restaurant(){
        burgerFactory = new SimpleBurgerFactory();
    }

    public Burger orderBurger(String burgerType){
        Burger burger = burgerFactory.createBurger(burgerType);

        burger.prepare();

        return burger;
    }
}
