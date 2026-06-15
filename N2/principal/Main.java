package principal;

import java.util.Scanner;
import modelo.Aluno;
import modelo.Professor;
import servico.Secretaria;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Secretaria secretaria = new Secretaria();
            int opcao;
            
            do {
                System.out.println("\n=== MENU SISTEMA ACADÊMICO ===");
                System.out.println("1. Cadastrar Aluno");
                System.out.println("2. Cadastrar Professor");
                System.out.println("3. Listar Pessoas (Secretaria)");
                System.out.println("4. Simular Ações Individuais (Login e Atividades)");
                System.out.println("0. Sair");
                System.out.print("Escolha uma opção: ");
                opcao = scanner.nextInt();
                scanner.nextLine();
                
                switch (opcao) {
                    case 1: {
                        System.out.print("Nome do Aluno: ");
                        String nomeA = scanner.nextLine();
                        System.out.print("CPF do Aluno: ");
                        String cpfA = scanner.nextLine();
                        System.out.print("Curso: ");
                        String curso = scanner.nextLine();
                        System.out.print("Período (número): ");
                        int periodo = scanner.nextInt();
                        scanner.nextLine();
                        
                        Aluno novoAluno = new Aluno(nomeA, cpfA, curso, periodo);
                        secretaria.cadastrarPessoa(novoAluno);
                        break;
                    }
                    case 2: {
                        System.out.print("Nome do Professor: ");
                        String nomeP = scanner.nextLine();
                        System.out.print("CPF do Professor: ");
                        String cpfP = scanner.nextLine();
                        System.out.print("Disciplina: ");
                        String disciplina = scanner.nextLine();
                        System.out.print("Titulação: ");
                        String titulacao = scanner.nextLine();
                        
                        Professor novoProfessor = new Professor(nomeP, cpfP, disciplina, titulacao);
                        secretaria.cadastrarPessoa(novoProfessor);
                        break;
                    }
                    case 3: {
                        System.out.println("\n--- Lista de Cadastrados ---");
                        secretaria.listarPessoas();
                        break;
                    }
                    case 4: {
                        System.out.println("\n--- Simulação Dinâmica ---");
                        System.out.print("Digite o nome de quem deseja testar: ");
                        String nomeBusca = scanner.nextLine();
                        System.out.print("É Aluno (A) ou Professor (P)? ");
                        String tipo = scanner.nextLine().toUpperCase();
                        
                        if (tipo.equals("A")) {
                            System.out.print("CPF: ");
                            String cpf = scanner.nextLine();
                            System.out.print("Curso: ");
                            String c = scanner.nextLine();
                            System.out.print("Período: ");
                            int p = scanner.nextInt();
                            scanner.nextLine();
                            
                            Aluno a = new Aluno(nomeBusca, cpf, c, p);
                            a.login();
                            a.mostrarDados();
                            a.estudar();
                        } else if (tipo.equals("P")) {
                            System.out.print("CPF: ");
                            String cpf = scanner.nextLine();
                            System.out.print("Disciplina: ");
                            String d = scanner.nextLine();
                            System.out.print("Titulação: ");
                            String t = scanner.nextLine();
                            
                            Professor prof = new Professor(nomeBusca, cpf, d, t);
                            prof.login();
                            prof.mostrarDados();
                            prof.ministrarAula();
                        } else {
                            System.out.println("Opção inválida.");
                        }
                        break;
                    }
                    case 0: {
                        System.out.println("Encerrando o sistema...");
                        break;
                    }
                    default: {
                        System.out.println("Opção inválida! Tente novamente.");
                        break;
                    }
                }
            } while (opcao != 0);
        }
    }
}