package factory_method_pattern;

public class BeefBurger implements Burger {
    @Override
    public void prepare(){
        //beef burger-specific code
        System.out.println("Preparing beef burger...");
    }
}
