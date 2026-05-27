package punto_6;

public class TortaDecorator extends Torta {
    protected Torta torta;

    public TortaDecorator(Torta torta) {
        this.torta = torta;
    }

    @Override
    public double precio() {
        return torta.precio();
    }

    @Override
    public String descripcion() {
        return torta.descripcion();
    }
}
