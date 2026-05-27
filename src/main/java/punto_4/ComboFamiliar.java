package punto_4;

public class ComboFamiliar implements Combo {

    @Override
    public String descripcion() {
        return "Combo familiar: 2 hamburguesas + papas grandes + gaseosa grande";
    }

    @Override
    public double precio() {
        return 10000;
    }
}
