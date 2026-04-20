import java.awt.*;

public class Pelota {
    private int x, y, vX = 4, vY = 4;
    private final int TAM = 30;

    public Pelota(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void actualizar(int ancho, int alto) {
        x += vX;
        y += vY;
        // Rebote vertical
        if (y <= 0 || y >= alto - TAM) vY *= -1;
    }

    public void rebotarHorizontal() { vX *= -1; }

    public void reiniciar(int x, int y) {
        this.x = x;
        this.y = y;
        rebotarHorizontal();
    }

    public void dibujar(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(x, y, TAM, TAM);
    }

    public Rectangle getBordes() { return new Rectangle(x, y, TAM, TAM); }
    public int getX() { return x; }
}