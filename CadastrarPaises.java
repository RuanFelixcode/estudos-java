import javax.swing.JOptionPane;
public class CadastrarPaises {

    public static void main(String[] args) {
        String [] meu_array = new String[8];
        System.out.println("digite 8 paises");
        String nome;
        for (int i=0; i<8; i++){
            nome = JOptionPane.showInputDialog("Qual é o nome do pais?");
            JOptionPane.showMessageDialog(null, "sucesso vc cadastrou o pais: " + nome);
            meu_array[i] = nome;


        };
        for (String elemento : meu_array){
            System.out.println("paises: " + elemento);
        };
        
    }
}