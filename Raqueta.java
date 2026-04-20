import java.awt.*;

public class Raqueta {
    private int x, y, puntos = 0;
    private String nombre;
    private final int ANCHO = 15, ALTO = 90;

    public Raqueta(int x, int y, String nombre) {
        this.x = x;
        this.y = y;
        this.nombre = nombre;
    }

    public void mover(int desplazamiento, int limiteAlto) {
        int nuevaY = y + desplazamiento;
        if (nuevaY >= 0 && nuevaY <= limiteAlto - ALTO) {
            y = nuevaY;
        }
    }

    public void incrementarPuntos() { puntos++; }

    public void dibujar(Graphics g, boolean esIzquierda, int anchoPantalla) {
        g.setColor(Color.BLUE);
        g.fillRect(x, y, ANCHO, ALTO);
        
        g.setColor(Color.WHITE);
        g.setFont(new Font("Consolas", Font.BOLD, 16));
        String info = nombre + ": " + puntos;
        
        if (esIzquierda) {
            g.drawString(info, 40, 30);
        } else {
            int anchoTexto = g.getFontMetrics().stringWidth(info);
            g.drawString(info, anchoPantalla - anchoTexto - 40, 30);
        }
    }

    public Rectangle getBordes() { return new Rectangle(x, y, ANCHO, ALTO); }
}