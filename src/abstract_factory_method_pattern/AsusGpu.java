package abstract_factory_method_pattern;

public class AsusGpu implements Gpu{

    @Override
    public void assemble() {
        System.out.println("Assembling ASUS GPU...");
    }
}
