package aplicacoes_graficas;
import java.awt.Image;
import javax.swing.*;
import java.awt.Toolkit;
import java.awt.Dimension;

public class CreandoMarcos {

    public static void main(String[] args) {

        MeuMarco marco1 = new MeuMarco();

        marco1.setVisible(true);

        marco1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}

class MeuMarco extends JFrame {

    public MeuMarco() {

        setTitle("Minha primeira janela Java");

        Toolkit minhaTela = Toolkit.getDefaultToolkit();

        Dimension dimensoesTela = minhaTela.getScreenSize();

        int largura = dimensoesTela.width;
        int altura = dimensoesTela.height;

        setSize(largura / 2, altura / 2);

        setResizable(false);

        Image icone = Toolkit.getDefaultToolkit()
        .getImage(getClass().getResource("/recursos/icone.jpeg"));

        setIconImage(icone);

    }
}
