package punto_6;

public class BanioChocolate extends TortaDecorator {

    public BanioChocolate(Torta torta) {
        super(torta);
    }

    @Override
    public double precio() {
        return super.precio() * 1.15;
    }

    @Override
    public String descripcion() {
        return super.descripcion() + " con baño de chocolate";
    }
}
