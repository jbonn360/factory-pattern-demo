package abstract_factory_method_pattern;

public class MsiManufacturer extends Company{

    @Override
    public Monitor createMonitor() {
        return new MsiMonitor();
    }

    @Override
    public Gpu createGpu() {
        return new MsiGpu();
    }
}
