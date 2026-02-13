package app;

import processing.core.PApplet;

/*
 * Carrito es un tipo de Vehiculo.
 * Hereda posición y velocidad.
 * 
 * Tiene:
 * - Color propio
 * - Dos ruedas (composición)
 * - Un conductor opcional (agregación)
 */
public class Carrito extends Vehiculo {

    // Color del carrito
    private int r, g, b;

    // Dimensiones del carrito
    private final int anchoCarroceria = 200;
    private final int altoCarroceria = 60;

    private final int anchoTecho = 120;
    private final int altoTecho = 50;

    // Composición
    private Rueda rueda1;
    private Rueda rueda2;

    // Agregación
    private Conductor conductor;

    /*
     * Constructor completo:
     * posición, velocidad y color.
     */
    public Carrito(int x, int y, int velocidad, int r, int g, int b) {
        super(x, y, velocidad);

        this.r = r;
        this.g = g;
        this.b = b;

        rueda1 = new Rueda(50);
        rueda2 = new Rueda(50);
    }

    /*
     * Aquí es donde realmente se dibuja el carrito.
     * Se usa el color guardado en r,g,b.
     */
    @Override
    public void dibujar(PApplet app) {

        // Carrocería
        app.fill(r, g, b);
        app.rect(x, y, anchoCarroceria, altoCarroceria);

        // Techo
        app.fill(0);
        app.rect(x + 40, y - altoTecho, anchoTecho, altoTecho);

        // Ruedas
        app.fill(50);
        rueda1.dibujar(app, x + 40, y + altoCarroceria);
        rueda2.dibujar(app, x + 120, y + altoCarroceria);
    }

    /*
     * Movimiento con límites de pantalla.
     * Evita que el carrito se salga.
     */
    public void mover(int dx, int dy, PApplet app) {

        int nuevoX = x + dx;
        int nuevoY = y + dy;

        int limiteIzquierdo = nuevoX;
        int limiteDerecho = nuevoX + anchoCarroceria;

        int limiteSuperior = nuevoY - altoTecho;
        int limiteInferior = nuevoY + altoCarroceria + 50;

        if (limiteIzquierdo >= 0 && limiteDerecho <= app.width) {
            x = nuevoX;
        }

        if (limiteSuperior >= 0 && limiteInferior <= app.height) {
            y = nuevoY;
        }
    }

    /*
     * Permite cambiar el color desde MainApp (draw).
     */
    public void setColor(int r, int g, int b) {
        this.r = r;
        this.g = g;
        this.b = b;
    }

    public void setConductor(Conductor conductor) {
        this.conductor = conductor;
    }
}
