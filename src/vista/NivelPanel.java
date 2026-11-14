
package vista;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;         //componentes graficos
import java.util.ArrayList;
import javax.swing.JPanel;          //trae el componente de interfaz grafica
import modelo.combate.Proyectil;
import modelo.jugadores.Pianista;

public class NivelPanel extends JPanel {
    
    private Pianista pianista;
    private ArrayList<Proyectil> proyectiles = new ArrayList<>();
    private final int ALTO_SUELO = 510; //este atributo es la linea Y, donde comienza el suelo
    /*final: es como decirle al atributo que será fijo siempre, la constante 450 no se modifica nunca*/   
    
    public NivelPanel(Pianista pianista) {
        this.pianista = pianista;
        this.setBackground((new Color(25, 25, 40))); //Fondo provisional oscuro
        this.setFocusable(true);                    //MOVIMIENTO DE TECLADO
    }
    
    public void actualizarProyectiles(ArrayList<Proyectil> proyectiles) {
        this.proyectiles = proyectiles; //obtenemos el arraylist cargado desde el controlador
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        /*hasta acá lo que se hace es primero llamar al método paintComponente que actualiza la pantalla,
        borra el fotograma anterior para pasar al siguiente. Básicamente el paso a paso de los "fps". */
        
        //fondo
        g2d.setColor(new Color(0, 0, 20)); //azul cielo
        g2d.fillRect(0, 0, 800, 600);
        //suelo
        g2d.setColor(new Color(70, 50, 90));
        g2d.fillRect(0, ALTO_SUELO, getWidth(), getHeight() - ALTO_SUELO); //PINTADO DEL SUELO DONDE CAMINARÁ EL PERSONAJE
        
        //pianista
        if(pianista != null) {
            g2d.setColor(new Color(0, 200, 255));
            g2d.fillRect(pianista.getPosX(), 
                         pianista.getPosY(), 
                         pianista.getAncho(), 
                         pianista.getAlto()
                        );
            
            g2d.setColor(Color.WHITE);
            g2d.fillRect(pianista.getPosX() + 5, pianista.getPosY() + 5, 15, 5);
        }
        
        //proyectil
        for(int i = 0; i < proyectiles.size(); i++) {
            Proyectil p = proyectiles.get(i);
            if(p != null && p.isActivo()) {
                g2d.setColor(Color.BLUE);
                g2d.fillRect(p.getPosX(), p.getPosY(), p.getAncho(), p.getAlto());  //relleno del pryectil
                
                g2d.setColor(Color.WHITE);
                g2d.drawRect(p.getPosX(), p.getPosY(), p.getAncho(), p.getAlto());  //borde blanco para constrastar (por mientras)
            }
        }
    }
    
    public int getAltoSuelo() {
        return ALTO_SUELO;
    }    
}
