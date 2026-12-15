package poo;

import javax.swing.JOptionPane;

public class UsoEmpregado {

    public static void main(String[] args) {

        String nome;
        String salarioTexto;
        float salario;

        
        Empregado[] empregado = new Empregado[3];

        for (int i = 0; i < 3; i++) {

            // Criando o objeto
            empregado[i] = new Empregado();

            // Recebendo o nome
            nome = JOptionPane.showInputDialog(
                String.format("Qual é o nome do %dº empregado?", i + 1)
            );

            empregado[i].setNome(nome);

            // Recebendo o salário como String
            salarioTexto = JOptionPane.showInputDialog(
                String.format("Qual é o salário do %dº empregado?", i + 1)
            );

            // Convertendo String para float
            salario = Float.parseFloat(salarioTexto);

            empregado[i].setSalarioEmpregado(salario);

            JOptionPane.showMessageDialog(
                null,
                "Sucesso! Você cadastrou o funcionário: " + nome
            );
        }

        // Exibindo os funcionários cadastrados
        for (Empregado funcionario : empregado) {

            System.out.println("Nome: " + funcionario.getNome());
            System.out.println("Salário: " + funcionario.getSalario());
            System.out.println("--------------------");

        }
    }
}

