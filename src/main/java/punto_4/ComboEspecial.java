package punto_4;

public class ComboEspecial implements Combo {

    @Override
    public String descripcion() {
        return "Combo especial: Hamburguesa doble + cheddar + papas medianas + gaseosa mediana";
    }

    @Override
    public double precio() {
        return 7500;
    }
}
