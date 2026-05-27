package punto_6;

public class TortaFrutilla extends Torta {

    @Override
    public double precio() {
        return super.precio() * 2;
    }

    @Override
    public String descripcion() {
        return "Torta de frutilla";
    }
}
