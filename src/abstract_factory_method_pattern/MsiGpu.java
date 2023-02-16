package abstract_factory_method_pattern;

public class MsiGpu implements Gpu{
    @Override
    public void assemble(){
        System.out.println("Assembling MSI GPU...");
    }
}
