import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class JuegoMonedas extends JPanel implements KeyListener {

    // Jugador
    int jugadorX = 200;
    int jugadorY = 200;
    int tamañoJugador = 30;

    // Moneda
    int monedaX;
    int monedaY;
    int tamañoMoneda = 20;

    // Contador
    int monedas = 0;
    int monedasParaGanar = 10;

    boolean juegoTerminado = false;

    Random random = new Random();

    public JuegoMonedas() {

        JFrame ventana = new JFrame("Juego de Monedas");
        ventana.setSize(800, 500);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.add(this);
        ventana.setVisible(true);

        ventana.addKeyListener(this);

        generarMoneda();
    }

    // Genera moneda en posición aleatoria
    public void generarMoneda() {
        monedaX = random.nextInt(750);
        monedaY = random.nextInt(450);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        // Fondo
        g2.setColor(new Color(40, 120, 40));
        g2.fillRect(0, 0, getWidth(), getHeight());

        if(!juegoTerminado){

            // Jugador
            g2.setColor(Color.BLUE);
            g2.fillOval(jugadorX, jugadorY, tamañoJugador, tamañoJugador);

            // Moneda
            g2.setColor(Color.YELLOW);
            g2.fillOval(monedaX, monedaY, tamañoMoneda, tamañoMoneda);

            // Texto contador
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            g2.drawString("Monedas: " + monedas, 20, 20);

            // Coordenadas jugador
            g2.drawString("X: " + jugadorX + " Y: " + jugadorY, 20, 40);

        } else {

            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Arial", Font.BOLD, 40));
            g2.drawString("¡GANASTE!", 300, 250);
        }
    }

    // Detectar colisión
    public void verificarColision(){

        Rectangle jugador = new Rectangle(jugadorX, jugadorY, tamañoJugador, tamañoJugador);
        Rectangle moneda = new Rectangle(monedaX, monedaY, tamañoMoneda, tamañoMoneda);

        if(jugador.intersects(moneda)){

            monedas++;

            if(monedas >= monedasParaGanar){
                juegoTerminado = true;
            }else{
                generarMoneda();
            }
        }
    }

    public void keyPressed(KeyEvent e) {

        int velocidad = 10;

        if(e.getKeyCode() == KeyEvent.VK_W){
            jugadorY -= velocidad;
        }

        if(e.getKeyCode() == KeyEvent.VK_S){
            jugadorY += velocidad;
        }

        if(e.getKeyCode() == KeyEvent.VK_A){
            jugadorX -= velocidad;
        }

        if(e.getKeyCode() == KeyEvent.VK_D){
            jugadorX += velocidad;
        }

        verificarColision();

        repaint();
    }

    public void keyReleased(KeyEvent e) {}

    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {

        new JuegoMonedas();

    }
}