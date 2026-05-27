package punto_4;

public class ComboBasico implements Combo {
    @Override
    public String descripcion() {
        return "Combo Básico: Hamburguesa, papas fritas.";
    }

    @Override
    public double precio() {
        return 5000;
    }
}
