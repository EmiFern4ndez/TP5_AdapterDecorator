package punto_4;

public class Tomate extends ComboDecorator {
    public Tomate(Combo combo) {
        super(combo);
    }

    @Override
    public String descripcion() {
        return super.descripcion() + " + Tomate"; // Agrega el tomate a la descripción del combo
    }

    @Override
    public double precio() {
        return super.precio() + 500; // Agrega el precio del tomate al combo
    }
}
