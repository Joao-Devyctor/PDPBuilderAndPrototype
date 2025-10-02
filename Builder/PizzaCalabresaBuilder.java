package Builder;

import java.sql.SQLOutput;

public class PizzaCalabresaBuilder implements PizzaBuilder{
    private Pizza pizza = new Pizza();

    public void buildMassa() {
        pizza.setMassa("Fina");
    }

    public void buildMolho() {
        pizza.setMolho("Tomate");
    }

    public void buildQueijo() {
        pizza.setQueijo("Mussarela");
    }

    public void addCobertura(String cobertura) {

    }

    public Pizza getPizza() {
        return pizza;
    }
}



