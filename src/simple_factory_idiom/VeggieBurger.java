package simple_factory_idiom;

public class VeggieBurger implements Burger{
    @Override
    public void prepare(){
        // do veggie burger-specific stuff here
        System.out.println("Preparing veggie burger...");
    }
}
