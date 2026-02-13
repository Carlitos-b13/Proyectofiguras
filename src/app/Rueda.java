package app;

import processing.core.PApplet;

public class Rueda {

    private int diametro;

    public Rueda(int diametro) {
        this.diametro = diametro;
    }

    public void dibujar(PApplet app, int x, int y) {
        app.ellipse(x, y, diametro, diametro);
    }
}
