package punto_4;

public class Main {
    public static void main(String[] args) {

        Combo combo1 = new ComboBuilder()
                .comboBasico()
                .agregarQueso()
                .agregarPapas()
                .build();

        Combo combo2 = new ComboBuilder()
                .comboEspecial()
                .agregarCarne()
                .agregarTomate()
                .agregarQueso()
                .build();

        System.out.println("Pedido 1:");
        System.out.println(combo1.descripcion());
        System.out.println("Precio total: $" + combo1.precio());
        System.out.println("\nPedido 2:");
        System.out.println(combo2.descripcion());
        System.out.println("Precio total: $" + combo2.precio());
    }
}
