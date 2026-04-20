import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PingPongPOO extends JPanel implements ActionListener, KeyListener {

    private Pelota pelota;
    private Raqueta jugador1;
    private Raqueta jugador2;
    private Timer timer;

    public PingPongPOO() {
        String n1 = JOptionPane.showInputDialog("Nombre Jugador Izquierdo (W/S):");
        String n2 = JOptionPane.showInputDialog("Nombre Jugador Derecho (Flechas):");

        pelota = new Pelota(400, 250);
        jugador1 = new Raqueta(20, 210, (n1 == null || n1.isEmpty()) ? "Jugador 1" : n1);
        jugador2 = new Raqueta(750, 210, (n2 == null || n2.isEmpty()) ? "Jugador 2" : n2);

        this.setFocusable(true);
        this.addKeyListener(this);
        
        timer = new Timer(10, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());

        pelota.dibujar(g);
        jugador1.dibujar(g, true, getWidth());
        jugador2.dibujar(g, false, getWidth());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        pelota.actualizar(getWidth(), getHeight());

        if (pelota.getBordes().intersects(jugador1.getBordes()) || 
            pelota.getBordes().intersects(jugador2.getBordes())) {
            pelota.rebotarHorizontal();
        }

        if (pelota.getX() < 0) {
            jugador2.incrementarPuntos();
            pelota.reiniciar(getWidth() / 2, getHeight() / 2);
        } else if (pelota.getX() > getWidth()) {
            jugador1.incrementarPuntos();
            pelota.reiniciar(getWidth() / 2, getHeight() / 2);
        }

        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_W) jugador1.mover(-25, getHeight());
        if (key == KeyEvent.VK_S) jugador1.mover(25, getHeight());
        if (key == KeyEvent.VK_UP) jugador2.mover(-25, getHeight());
        if (key == KeyEvent.VK_DOWN) jugador2.mover(25, getHeight());
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame ventana = new JFrame("Ping Pong POO");
        PingPongPOO juego = new PingPongPOO();
        
        ventana.add(juego);
        ventana.setSize(800, 500);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setResizable(false);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
}