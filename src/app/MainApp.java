package app;

import processing.core.PApplet;

/*
 * Aquí se crean los carritos
 * y se controla el teclado .
 */
public class MainApp extends PApplet {

    private Carrito carrito1;
    private Carrito carrito2;

    public static void main(String[] args) {
        PApplet.main("app.MainApp");
    }

    @Override
    public void settings() {
        size(1000, 500);
    }

    @Override
    public void setup() {

        // Creamos dos carritos con diferentes colores
        carrito1 = new Carrito(100, 300, 5, 0, 0, 255);
        carrito2 = new Carrito(600, 300, 5, 255, 0, 0);

        carrito1.setConductor(new Conductor("Carlos"));
        carrito2.setConductor(new Conductor("Luis"));
    }

    @Override
    public void draw() {
        background(220);

        // CONTROLES CARRITO 1 (FLECHAS)
        int dx1 = 0;
        int dy1 = 0;

        if (keyPressed) {
            if (keyCode == LEFT) dx1 = -5;
            if (keyCode == RIGHT) dx1 = 5;
            if (keyCode == UP) dy1 = -5;
            if (keyCode == DOWN) dy1 = 5;
        }

        carrito1.mover(dx1, dy1, this);

        // CONTROLES CARRITO 2 (WASD) 
        int dx2 = 0;
        int dy2 = 0;

        if (keyPressed) {
            if (key == 'a') dx2 = -5;
            if (key == 'd') dx2 = 5;
            if (key == 'w') dy2 = -5;
            if (key == 's') dy2 = 5;
        }

        carrito2.mover(dx2, dy2, this);

        carrito1.dibujar(this);
        carrito2.dibujar(this);

        // Cambia colores cuando haces click
        if (mousePressed) {
            carrito1.setColor((int) random(255), (int) random(255), (int) random(255));
            carrito2.setColor((int) random(255), (int) random(255), (int) random(255));
        }
    }
}
