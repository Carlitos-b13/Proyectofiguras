package app;

import processing.core.PApplet;

public abstract class Vehiculo {

    protected int x;
    protected int y;
    protected int velocidad;

    public Vehiculo(int x, int y, int velocidad) {
        this.x = x;
        this.y = y;
        this.velocidad = velocidad;
    }

    public void mover(int dx, int dy) {
        x += dx;
        y += dy;
    }

    public abstract void dibujar(PApplet app);
}
