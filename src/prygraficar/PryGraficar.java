/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prygraficar;
import java.awt.Color;
import java.awt.Graphics2D;
import javax.swing.JPanel;

/**
 *
 * @author archito
 */
public class PryGraficar {
    private JPanel p;
    private int w;
    private int h;
    
    
    public PryGraficar(JPanel p){
        this.p=p;
        w=p.getWidth(); // Este va a ser el ancho
        h=p.getHeight(); // Este va a ser el alto
        
    }
    public void dibujar(){
        Graphics2D g=(Graphics2D) p.getGraphics();
        g.drawLine(w/2, 0, w/2, h);
        g.drawLine(0, h/2, w, h/2);
        int x2=w/2;
        
        
        for(int x=w/2;x<w;x+=10){
            g.drawLine(x, 0, x, h);
            g.drawLine(x2, 0, x2, h);
            x2=x2-10;
            
        }
        int y2=h/2;

        for(int y=h/2;y<h;y+=10){
            g.drawLine(0, y, w, y);
            g.drawLine(0, y2, w, y2);
            y2=y2-10;   
    }
        g.setColor(Color.yellow);
        g.drawLine(w/2, 0, w/2, h);
        g.drawLine(0, h/2, w, h/2);
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}

