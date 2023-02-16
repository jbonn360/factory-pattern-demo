package simple_factory_idiom;

public class BeefBurger implements Burger{
    @Override
    public void prepare(){
        // do beef burger-specific stuff here
        System.out.println("Preparing beef burger...");
    }
}
