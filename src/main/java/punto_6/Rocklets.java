package punto_6;

public class Rocklets extends TortaDecorator {

    public Rocklets(Torta torta) {
        super(torta);
    }

    @Override
    public double precio() {
        return super.precio() + 5;
    }

    @Override
    public String descripcion() {
        return super.descripcion() + " con rocklets";
    }
}
