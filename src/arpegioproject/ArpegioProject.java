
package arpegioproject;
import javax.swing.SwingUtilities;
import vista.VentanaJuego;

public class ArpegioProject {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new VentanaJuego();
            }
        });
    }
}
