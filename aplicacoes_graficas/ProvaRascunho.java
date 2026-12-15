package aplicacoes_graficas;
import javax.swing.*;
import java.awt.*;


public class ProvaRascunho {
    public static void main(String[] ags ){
        MarcoRascunhos marcoRascunho = new MarcoRascunhos();

        marcoRascunho.setVisible(true);

        marcoRascunho.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);



    }
    
}


class MarcoRascunhos extends JFrame {

    public MarcoRascunhos(){
        setTitle("prova rascunho");
        setSize(400,400);

        LaminasFiguras lamina = new LaminasFiguras();

        add(lamina);
        

    }



}


class LaminasFiguras extends JPanel {

    public void paintComponent(Graphics g){
        super.paintComponent(g);

        g.drawRect(50,50,200,200);
    
    
    
    }



}
