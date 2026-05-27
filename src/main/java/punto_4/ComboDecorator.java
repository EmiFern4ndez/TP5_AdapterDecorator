package punto_4;

public class ComboDecorator implements Combo {
    private Combo combo;

    public ComboDecorator(Combo combo) {
        this.combo = combo;
    }

    @Override
    public String descripcion() {
        return combo.descripcion();
    }

    @Override
    public double precio() {
        return combo.precio();
    }

}
