package punto_4;

public class Papas extends ComboDecorator {
    public Papas(Combo combo) {
        super(combo);
    }

    @Override
    public String descripcion() {
        return super.descripcion() + " + Papas"; // Agrega papas a la descripción del combo
    }

    @Override
    public double precio() {
        return super.precio() + 500; // Agrega el precio de las papas al combo
    }
}
