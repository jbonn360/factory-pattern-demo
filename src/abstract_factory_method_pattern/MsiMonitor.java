package abstract_factory_method_pattern;

public class MsiMonitor implements Monitor{
    @Override
    public void assemble() {
        System.out.println("Assembling MSI Monitor...");
    }
}
