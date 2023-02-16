package abstract_factory_method_pattern;

public class Main {
    private static Company company;

    // > abstract factory method pattern is used when your code
    // needs to work with various families of related products
    // > many designs start using the factory method design and
    // later evolve to use the abstract factory design
    // > follows the open-closed and single responsibility principles
    // > centralizes the product creation code in one place in the program
    public static void main(String... args){
        company = new AsusManufacturer();
        Monitor asusMonitor = company.assembleMonitor();

        company = new MsiManufacturer();
        Gpu msiGpu = company.assembleGpu();
    }
}
