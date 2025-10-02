package Builder;
import java.util.ArrayList;
import java.util.List;

class Pizza {
    private String massa;
    private String molho;
    private String queijo;

    private List<String> coberturas = new ArrayList<>();

    public void setMassa(String massa) { this.massa = massa; }
    public void setMolho(String molho) { this.molho = molho; }
    public void setQueijo(String queijo) { this.queijo = queijo; }
    public void addCobertura(String cobertura) {
        this.coberturas.add(cobertura);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Detalhes da sua Pizza ---\n");
        sb.append("Massa: ").append(massa).append("\n");
        sb.append("Molho: ").append(molho).append("\n");
        sb.append("Queijo: ").append(queijo).append("\n");

        sb.append("Coberturas: ").append(String.join(", ", coberturas)).append("\n");

        sb.append("----------------------------");
        return sb.toString();
    }
}