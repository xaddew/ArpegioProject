package modelo.enemigos;
import java.awt.Rectangle;
public abstract class Enemigo {
 
    private int vida;
    private int vidaMax;
    
    private int posX;
    private int posY;
    
    
    private int ancho;
    private int alto;
    
    private int velocidad;
    private boolean movimientoDerecha;
    
    
    private int limiteIzquierdo;
    private int limiteDerecho;

    public Enemigo(int posX, int posY, int ancho, int alto, int velocidad, 
            boolean movimientoDerecha, int limiteIzquierdo, int limiteDerecho,int vidaMax) {
        this.posX = posX;
        this.posY = posY;
        this.ancho = ancho;
        this.alto = alto;
        this.velocidad = velocidad;
        this.limiteIzquierdo = limiteIzquierdo;
        this.limiteDerecho = limiteDerecho;
        
        this.vidaMax = vidaMax;
        this.vida = vidaMax;
        
        
         this.movimientoDerecha = movimientoDerecha;
    }
    public void mover(){
        
        //Primero comprobamos la direccion
        if (movimientoDerecha){
            //Si es true el enemigo se mueve a la derecha
            posX += velocidad;
            //Se comprueba si alcanzo el limite derecho
            if (posX + ancho >= limiteDerecho){
                movimientoDerecha = false;
                }
            
            }else{
                posX -= velocidad;
                
                if (posX <= limiteIzquierdo){
                    
                    movimientoDerecha = true;
                }
            }
            
        }
    
    public void recibirDanio(int cantidad){
        if (cantidad <= 0 || vida <= 0){
            return ;
            
        }
    
        vida -= cantidad;
        
        if (vida < 0){
            vida = 0;
        }
        
    }
    
        
       
    //AGREGAMOS LOS GETTERS
    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public boolean isMovimientoDerecha() {
        return movimientoDerecha;
    }

    public int getLimiteIzquierdo() {
        return limiteIzquierdo;
    }

    public int getLimiteDerecho() {
        return limiteDerecho;
    }
    public boolean estaVivo(){
        return vida > 0;
    }
    public int getVida(){
        return vida;
    }
    public int getVidaMax(){
        return vidaMax;
        
    }
    public Rectangle getHitBox(){
        return new Rectangle(posX,posY,ancho,alto);
        
    }
    
    
    
}
