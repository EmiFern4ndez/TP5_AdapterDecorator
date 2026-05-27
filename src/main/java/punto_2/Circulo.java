package punto_2;

import java.awt.*;

public class Circulo implements Figura {
    private int radio;
    private Coordenada coordenada;

    public Circulo(Coordenada coordenada, int radio) {
        this.radio = radio;
        this.coordenada = coordenada;
    }

    @Override
    public void dibujar(Panel g2d) {
        g2d.dibujarCirculo(coordenada.x(), coordenada.y(), radio);
    }
}
