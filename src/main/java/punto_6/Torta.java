package punto_6;

public abstract class Torta {
    private final double COSTO = 10;

    public double precio() {
        return COSTO;
    }

    public abstract String descripcion();
}
