package factory_method_pattern;

public class VeggieBurger implements Burger{
    @Override
    public void prepare() {
        //veggie burger-specific code
        System.out.println("Preparing veggie burger...");
    }
}
