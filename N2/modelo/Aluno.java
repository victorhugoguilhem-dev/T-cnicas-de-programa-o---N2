package modelo;

public class Aluno extends Pessoa implements Autenticavel { 
    @SuppressWarnings("FieldMayBeFinal")
    private String curso; 
    @SuppressWarnings("FieldMayBeFinal")
    private int periodo; 

    public Aluno(String nome, String cpf, String curso, int periodo) {
        super(nome, cpf);
        this.curso = curso;
        this.periodo = periodo;
    }

    @Override
    public void mostrarDados() { 
        System.out.println("=== ALUNO ==="); 
        System.out.println("Nome: " + getNome()); 
        System.out.println("CPF: " + getCpf()); 
        System.out.println("Curso: " + this.curso); 
        System.out.println("Período: " + this.periodo); 
    }

    @Override
    public void login() { 
        System.out.println("Aluno " + getNome() + " acessou o sistema acadêmico."); 
    }

    public void estudar() { 
        System.out.println(getNome() + " está estudando."); 
    }
}