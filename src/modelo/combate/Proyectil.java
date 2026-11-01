
package modelo.combate;


public class Proyectil {
    private int posX;
    private int posY;
    private int ancho;
    private int alto;
    private int velocidadX;
    private int velocidadY;
    private int danio;
    private String tipo;
    private boolean activo;

    public Proyectil(int posX, int posY, int ancho, int alto, int velocidadX, int velocidadY, int danio, String tipo) {
        this.posX = posX;
        this.posY = posY;
        this.ancho = ancho;
        this.alto = alto;
        this.velocidadX = velocidadX;
        this.velocidadY = velocidadY;
        this.danio = danio;
        this.tipo = tipo;
        this.activo = true; //el proyectil depende de un true para que el controlador no lo borre al instante
    }
    
    public void mover() {
        this.posX += this.velocidadX;
        this.posY += this.velocidadY;
        
        if(this.posX > 800 || this.posX < -20 || this.posY > 600 || this.posY < -20) {    //if para invalidar el proyectil si sale del recuadro de juego
            this.activo = false;
        }
    }

    public int getPosX() {
        return posX;
    }

    public void setPosX(int posX) {
        this.posX = posX;
    }

    public int getPosY() {
        return posY;
    }

    public void setPosY(int posY) {
        this.posY = posY;
    }

    public int getVelocidadX() {
        return velocidadX;
    }

    public void setVelocidadX(int velocidadX) {
        this.velocidadX = velocidadX;
    }

    public int getVelocidadY() {
        return velocidadY;
    }

    public void setVelocidadY(int velocidadY) {
        this.velocidadY = velocidadY;
    }

    public int getDanio() {
        return danio;
    }

    public void setDanio(int danio) {
        this.danio = danio;
    }

    public int getAncho() {
        return ancho;
    }

    public void setAncho(int ancho) {
        this.ancho = ancho;
    }

    public int getAlto() {
        return alto;
    }

    public void setAlto(int alto) {
        this.alto = alto;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

   
}
