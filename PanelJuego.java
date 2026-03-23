import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.JPanel;
import java.awt.event.*;
import javax.swing.Timer;

public class PanelJuego extends JPanel implements KeyListener, ActionListener {

    public static final int ANCHO = 640;
    public static final int ALTO = 320;

    private Jugador jugador;
    private Jugador npc; 

    private Timer timer;

    private boolean arriba;
    private boolean abajo;
    private boolean izquierda;
    private boolean derecha;

    public PanelJuego() {
        setPreferredSize(new Dimension(ANCHO, ALTO));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        // Jugador principal 
        jugador = new Jugador(100, 100, 40, 40, 5, Color.CYAN);

        // NPC (otro jugador)
        npc = new Jugador(400, 150, 30, 30, 0, Color.RED);

        timer = new Timer(16, this);
        timer.start();
    }

    public void actualizar() {
        if (arriba) jugador.mover(0, -jugador.getVelocidad());
        if (abajo) jugador.mover(0, jugador.getVelocidad());
        if (izquierda) jugador.mover(-jugador.getVelocidad(), 0);
        if (derecha) jugador.mover(jugador.getVelocidad(), 0);

        // Límites
        if (jugador.getX() < 0) jugador.setX(0);
        if (jugador.getY() < 0) jugador.setY(0);
        if (jugador.getX() + jugador.getAncho() > ANCHO)
            jugador.setX(ANCHO - jugador.getAncho());
        if (jugador.getY() + jugador.getAlto() > ALTO)
            jugador.setY(ALTO - jugador.getAlto());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // ===== CANCHA =====
        g.setColor(new Color(0, 255, 0));
        g.fillRect(0, 0, ANCHO, ALTO);

        g.setColor(Color.WHITE);

        // Línea central
        g.drawLine(ANCHO/2, 0, ANCHO/2, ALTO);

        // Círculo central
        g.drawOval(ANCHO/2 - 40, ALTO/2 - 40, 80, 80);

        // Porterías
        g.drawRect(0, ALTO/2 - 30, 15, 60);
        g.drawRect(ANCHO - 15, ALTO/2 - 30, 15, 60);

        // Líneas de referencia 
        g.setColor(new Color(50, 150, 50));
        for(int i = 0; i < ANCHO; i+=40){
            g.drawLine(i, 0, i, ALTO);
        }
        for(int i = 0; i < ALTO; i+=40){
            g.drawLine(0, i, ANCHO, i);
        }

        // ===== JUGADORES =====
        jugador.dibujar(g);
        npc.dibujar(g);

        // ===== TEXTO =====
        g.setColor(Color.WHITE);
        g.drawString("Mover W A S D o flechas", 20, 20);
        g.drawString("Coordenadas: (" + jugador.getX() + ", " + jugador.getY() + ")", 20, 40);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int codigo = e.getKeyCode();

        if (codigo == KeyEvent.VK_W || codigo == KeyEvent.VK_UP) arriba = true;
        if (codigo == KeyEvent.VK_S || codigo == KeyEvent.VK_DOWN) abajo = true;
        if (codigo == KeyEvent.VK_A || codigo == KeyEvent.VK_LEFT) izquierda = true;
        if (codigo == KeyEvent.VK_D || codigo == KeyEvent.VK_RIGHT) derecha = true;
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int codigo = e.getKeyCode();

        if (codigo == KeyEvent.VK_W || codigo == KeyEvent.VK_UP) arriba = false;
        if (codigo == KeyEvent.VK_S || codigo == KeyEvent.VK_DOWN) abajo = false;
        if (codigo == KeyEvent.VK_A || codigo == KeyEvent.VK_LEFT) izquierda = false;
        if (codigo == KeyEvent.VK_D || codigo == KeyEvent.VK_RIGHT) derecha = false;
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void actionPerformed(ActionEvent e) {
        actualizar();
        repaint();
    }
}