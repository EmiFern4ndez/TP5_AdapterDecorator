package punto_6;

public class Main {
    public static void main(String[] args) {
        Orden orden = new Orden();

        Torta torta1 = new BanioChocolate(
                new TortaChocolate()
        );
        Torta torta2 = new Rocklets(
                new TortaVainilla()
        );
        Torta torta3 = new Rocklets(
                new BanioChocolate(
                        new TortaFrutilla()
                )
        );

        orden.agregarTorta(torta1);
        orden.agregarTorta(torta2);
        orden.agregarTorta(torta3);
        orden.imprimirOrden();
    }
}
