package poo;

public class UsoHeranca {

    public static void main(String[] args) {
        TesteHeranca empregadoFilho = new TesteHeranca();

        empregadoFilho.setNome("ruan");
        empregadoFilho.setSalarioEmpregado(3000);

        System.out.println("nome: " + empregadoFilho.getNome()+ "\n" + "salario: " + empregadoFilho.getSalario());

    }
}