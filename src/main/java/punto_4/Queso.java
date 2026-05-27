package punto_4;

public class Queso extends ComboDecorator{
    public Queso(Combo combo) {
        super(combo);
    }

    @Override
    public String descripcion() {
        return super.descripcion() + " + Queso"; // Agrega el queso a la descripción del combo
    }

    @Override
    public double precio() {
        return super.precio() + 500; // Agrega el precio del queso al combo
    }
}
