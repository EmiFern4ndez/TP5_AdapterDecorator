package punto_2;

import java.awt.*;

public class Texto implements Figura {
    private final Coordenada coordenada;
    private String texto;

    public Texto(Coordenada coordenada, String texto) {
        this.texto = texto;
        this.coordenada = coordenada;
    }

    @Override
    public void dibujar(Panel g2d) {
        g2d.dibujartexto(texto, coordenada.x(), coordenada.y());
    }
}
