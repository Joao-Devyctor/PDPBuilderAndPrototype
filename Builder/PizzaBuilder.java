package Builder;

public interface PizzaBuilder {
    void buildMassa();
    void buildMolho();
    void buildQueijo();
    void addCobertura(String cobertura);
    Pizza getPizza();
}
