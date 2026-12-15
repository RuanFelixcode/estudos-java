package aplicacoes_graficas;
import javax.swing.*;
import java.awt.*;

public class EscrevendoMarcos {

    public static void main(String[] args) {
        MarcoComTexto meuMarco = new MarcoComTexto();

        meuMarco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        
    }
}

class MarcoComTexto extends JFrame{

    public MarcoComTexto(){
        setVisible(true);
        setSize(600,450);

        setLocation(400,200);
        setTitle("texto legal");

        Lamina lamina = new Lamina();

        add(lamina);

    }


}


class Lamina extends JPanel{

    /* utilizando o metodo da classe pai junto a adição de um novo comportortamento */
    public void paintComponent(Graphics g){
        super.paintComponent(g);

        g.drawString("estou aprendendo java ",100,100);

    }


}


