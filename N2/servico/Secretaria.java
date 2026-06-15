package servico;

import java.util.ArrayList;
import modelo.Pessoa;

public class Secretaria {
    @SuppressWarnings("FieldMayBeFinal")
    private ArrayList<Pessoa> listaPessoas = new ArrayList<>(); 

    public void cadastrarPessoa(Pessoa pessoa) { 
        listaPessoas.add(pessoa);
        System.out.println("Pessoa cadastrada com sucesso."); 
    }

    public void listarPessoas() { 
        for (Pessoa p : listaPessoas) {
            p.mostrarDados(); 
        }
    }
}