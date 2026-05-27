package punto_4;

public class Carne extends ComboDecorator {
    public Carne(Combo combo) {
        super(combo);
    }

    @Override
    public String descripcion() {
        return super.descripcion() + " + Carne"; // Agrega la carne a la descripción del combo
    }

    @Override
    public double precio() {
        return super.precio() + 500; // Agrega el precio de la carne al combo
    }
}
