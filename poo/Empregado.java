package poo;

public class Empregado {

    private String nome;
    private float salario;

    public void setSalarioEmpregado(float salario) {

        if (salario < 0) {
            System.out.println("Salário inválido");
            return;
        }

        this.salario = salario;
    }

    public float getSalario() {
        return this.salario;
    }

    public void setNome(String nome) {

        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Nome vazio");
            return;
        }

        this.nome = nome;
    }

    public String getNome() {
        return this.nome;
    }
}
