package abstract_factory_method_pattern;

// this is the abstract factory class
public abstract class Company {
    public Gpu assembleGpu(){
        Gpu gpu = createGpu();
        gpu.assemble();
        return gpu;
    }

    public Monitor assembleMonitor(){
        Monitor monitor = createMonitor();
        monitor.assemble();
        return monitor;
    }

    public abstract Monitor createMonitor();
    public abstract Gpu createGpu();
}
