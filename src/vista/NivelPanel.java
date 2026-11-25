package vista;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;         //componentes graficos
import java.awt.Rectangle;
import java.util.ArrayList;
import javax.swing.JPanel;          //trae el componente de interfaz grafica
import modelo.combate.Proyectil;
import modelo.jugadores.Pianista;
import modelo.enemigos.Enemigo;


public class NivelPanel extends JPanel {
    
    private Pianista pianista;
    private ArrayList<Proyectil> proyectiles = new ArrayList<>();
    private ArrayList<Rectangle> plataformas = new ArrayList<>();
    private ArrayList<Rectangle> bloquesDanio = new ArrayList<>();
    private ArrayList<Rectangle> bloquesMuerte = new ArrayList<>();
    private ArrayList<Enemigo> enemigos = new ArrayList<>();
    private ArrayList<Rectangle> monedas = new ArrayList<>();
    
    private final int anchoPanel = 800;
    private final int altoPanel = 600;
    private final int sueloY = 520;
    
    private int puntaje = 0;
    
    
    public NivelPanel(Pianista pianista, ArrayList<Rectangle> plataformas, ArrayList<Proyectil> proyectiles) {
        this.pianista = pianista;
        this.plataformas = plataformas;
        this.proyectiles = proyectiles;
        setPreferredSize(new Dimension(anchoPanel, altoPanel));
    }
    
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        //Dibujamos los enemigos
      
      
        
        //fondo
        g2d.setColor(new Color(25, 25, 45));
        g2d.fillRect(0, 0, getWidth(), getHeight());
        
        //plataformas
        if(plataformas != null) {
            for(Rectangle p : plataformas) {
                g2d.setColor(new Color(190, 140, 40));
                g2d.fillRect(p.x, p.y, p.width, p.height);
                
                g2d.setColor(new Color(240, 190, 80));
                g2d.fillRect(p.x, p.y, p.width, 4);
                
                g2d.setColor(new Color(90, 60, 15));
                g2d.drawRect(p.x, p.y, p.width, p.height);
            }
        }
        
        //bloqueDanio
        if(bloquesDanio != null) {
            for(Rectangle p : bloquesDanio) {
                g2d.setColor(new Color(220, 60, 40));
                g2d.fillRect(p.x, p.y, p.width, p.height);
                
                g2d.setColor(new Color(255, 130, 110));
                g2d.fillRect(p.x, p.y, p.width, 4);
                
                g2d.setColor(new Color(120, 20, 10));
                g2d.drawRect(p.x, p.y, p.width, p.height);
            }
        }
     
        //bloqueMuerte
        if(bloquesMuerte != null) {
            for(Rectangle p : bloquesMuerte) {
                g2d.setColor(new Color(90, 15, 25, 80));
                g2d.fillRect(p.x, p.y, p.width, p.height);
                
                g2d.setColor(new Color(160, 30, 45, 120));
                g2d.fillRect(p.x, p.y, p.width, p.height);

            }
        }
        
        // Dibujar Monedas (Círculos dorados)
        if (monedas != null) {
            for (Rectangle m : monedas) {
                g2d.setColor(new Color(255, 215, 0)); // Dorado
                g2d.fillOval(m.x, m.y, m.width, m.height);

                g2d.setColor(new Color(218, 165, 32)); // Borde dorado oscuro
                g2d.drawOval(m.x, m.y, m.width, m.height);
            }
        }
        
        //proyectiles
        if(proyectiles != null) {
            for(Proyectil p : proyectiles) {
                if(p.isActivo()) {
                    g2d.setColor(p.getColor());
                    g2d.fillOval(p.getPosX(), p.getPosY(), p.getAncho(), p.getAlto());
                    g2d.setColor(Color.WHITE);
                    g2d.drawOval(p.getPosX(), p.getPosY(), p.getAncho(), p.getAlto());
                }
            }
        }
        
        //pianista
        if(pianista != null && pianista.estaVivo()) {
            boolean dibujable = true;
            
            if(pianista.esInvulnerable()) {
                dibujable = (System.currentTimeMillis() / 100) % 2 == 0;
            }
            
            if(dibujable) {
                g2d.setColor(new Color(40, 130, 230));
                g2d.fillRect(pianista.getPosX(), pianista.getPosY(), pianista.getAncho(), pianista.getAlto());
            
                g2d.setColor(new Color(15, 60, 130));
                g2d.fillRect(pianista.getPosX(), pianista.getPosY(), pianista.getAncho(), pianista.getAlto());
            
                g2d.setColor(Color.WHITE);
                int ojoX = pianista.isMirandoDer() ? (pianista.getPosX() + pianista.getAncho() - 8) : (pianista.getPosX() + 3);
                g2d.fillRect(ojoX, pianista.getPosY() + 8, 5, 5);
            }
        }
        dibujarHUD(g2d);
        
        for (Enemigo e : enemigos) {
            if (e.estaVivo()) {
                g2d.setColor(Color.RED);
                g2d.fillRect(
                    e.getPosX(),
                    e.getPosY(),
                    e.getAncho(),
                    e.getAlto()
                );
                // Barra de vida
                int anchoBarra = e.getAncho();
                int vidaActual = e.getVida();
                int vidaMaxima = e.getVidaMax();

                int anchoVida = (anchoBarra * vidaActual) / vidaMaxima;

                g2d.setColor(Color.BLACK);
                g2d.fillRect(e.getPosX(), e.getPosY() - 10, anchoBarra, 5);

                g2d.setColor(Color.GREEN);
                g2d.fillRect(e.getPosX(), e.getPosY() - 10, anchoVida, 5);
                
                
            }
        }
    }

    public void setEnemigos(ArrayList<Enemigo> enemigos) {
        this.enemigos = enemigos;
    }
    
    public void setMonedas(ArrayList<Rectangle> monedas) {
        this.monedas = monedas;
    }
    
    private void dibujarHUD(Graphics2D g2d) {
        if(pianista == null) {
            return;
        }
        
        g2d.setColor(new Color(0, 0, 0, 180));
        g2d.fillRect(15, 535, 340, 55);
        
        g2d.setColor(Color.WHITE);
        g2d.drawString("Vidas", 25, 555);
        
        for (int i = 0; i < pianista.getVidaMax(); i++) {
            int blockX = 75 + (i * 24);
            int blockY = 542;
            
            if(i < pianista.getVida()) {
                g2d.setColor(new Color(230, 50, 50));
                g2d.fillRect(blockX, blockY, 20, 20);
                g2d.setColor(new Color(255, 120, 120));
                g2d.fillRect(blockX, blockY, 20, 3);
            }
            else {
                g2d.setColor(new Color(50, 50, 50));
                g2d.fillRect(blockX, blockY, 20, 20);
            }
            //puntaje
            g2d.setColor(Color.CYAN);
            g2d.drawString("Puntos: " + puntaje, 160, 555);
            
            //modo instrumento
            g2d.setColor(Color.YELLOW);
            g2d.drawString("Modo [Q]: " + pianista.getNombreIntrumentoActual(), 25, 578);
                
        }
    }
    
    public int getSueloY() {
        return sueloY;
    }
    
    public void setPlataformas(ArrayList<Rectangle> plataformas) {
        this.plataformas = plataformas;
    }
    
    public void setProyectiles(ArrayList<Proyectil> proyectiles) {
        this.proyectiles = proyectiles;
    }
    
    public void setBloquesDanio(ArrayList<Rectangle> bloquesDanio) {
        this.bloquesDanio = bloquesDanio;
    }
    
    public void setBloquesMuerte(ArrayList<Rectangle> bloquesMuerte) {
        this.bloquesMuerte = bloquesMuerte;
    }
    


    public void setPuntaje(int puntaje) {
        this.puntaje = puntaje;
    }
}
