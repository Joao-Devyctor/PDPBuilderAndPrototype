package Builder;

public class Main {
        public static void main(String[] args) {
            PizzaBuilder builder = new PizzaCalabresaBuilder();

            builder.buildMassa();
            builder.buildMolho();
            builder.buildQueijo();
            builder.addCobertura("Calabresa Fatiada");
            builder.addCobertura("Cebola");

            Pizza pizzaDeCalabresa = builder.getPizza();

            System.out.println(pizzaDeCalabresa);
        }
    }


