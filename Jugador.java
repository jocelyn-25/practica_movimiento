import java.awt.Color;
import java.awt.Graphics;

public class Jugador {
    private int x;
    private int y;
    private int ancho;
    private int alto;
    private int velocidad;
    private Color color;

    public Jugador(int x, int y, int ancho, int alto, int velocidad, Color color) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.velocidad = velocidad;
        this.color = color;
    }

    public void mover(int dx, int dy){
        x += dx;
        y += dy;
    }

    public void dibujar(Graphics g){
        g.setColor(color);
        g.fillRect(x, y, ancho, alto);
        g.setColor(Color.WHITE);
        g.drawRect(x, y, ancho, alto);
        g.setColor(Color.RED);
        g.fillRect(x+10, y + 4, 8, 4);
    }

    public int getX(){ return x; }
    public void setX(int x){ this.x = x; }

    public int getY(){ return y; }
    public void setY(int y){ this.y = y; }

    public int getAncho(){ return ancho; }
    public int getAlto(){ return alto; }
    public int getVelocidad(){ return velocidad; }
}