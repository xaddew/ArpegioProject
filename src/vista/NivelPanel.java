
package vista;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;         //componentes graficos
import javax.swing.JPanel;          //trae el componente de interfaz grafica
import modelo.combate.Proyectil;
import modelo.jugadores.Pianista;

public class NivelPanel extends JPanel {
    private Pianista pianista;
    private final int ALTO_SUELO = 450; //este atributo es la linea Y, donde comienza el suelo
    /*final es como decirle al atributo que será fijo siempre, la constante 450 no se modifica nunca*/                                    
    public NivelPanel(Pianista pianista) {
        this.pianista = pianista;
        this.setBackground((new Color(25, 25, 40))); //Fondo provisional oscuro
        this.setFocusable(true);                    //MOVIMIENTO DE TECLADO
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        /*hasta acá lo que se hace es primero llamar al método paintComponente que actualiza la pantalla,
        borra el fotograma anterior para pasar al siguiente. Básicamente el paso a paso de los "fps". */
        
        g2d.setColor(new Color(70, 50, 90));
        g2d.fillRect(0, ALTO_SUELO, getWidth(), getHeight() - ALTO_SUELO); //PINTADO DEL SUELO DONDE CAMINARÁ EL PERSONAJE
        
        if(pianista != null) {
            g2d.setColor(new Color(0, 200, 255));
            g2d.fillRect(pianista.getPosX(), pianista.getPosY(), pianista.getAncho(), pianista.getAlto());
            g2d.setColor((Color.WHITE));
            g2d.fillRect(pianista.getPosX() + 5, pianista.getPosY() + 10, 30, 10);
        }
        
        g2d.setColor(Color.YELLOW);

    }
    
    public int getAltoSuelo() {
        return ALTO_SUELO;
    }
    
    
}
