import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        try (Scanner sc = new Scanner(System.in)) {
            ArrayList<Estudante> lista = new ArrayList<>();
            
            int opcao = 0;
            
            while(opcao != 3) {
                System.out.println("\n--- MENU DE CADASTRO ---");
                System.out.println("1. Cadastrar Estudante");
                System.out.println("2. Listar Estudante");
                System.out.println("3. Sair");
                System.out.print("\nDigite a opção desejada: ");
                
                opcao = sc.nextInt();
                sc.nextLine();
                
                switch(opcao) {
                    case 1 -> {
                        System.out.print("Digite o nome do estudante: ");
                        String nomeInformado = sc.nextLine();
                        System.out.print("Digite a idade do estudante: ");
                        int idadeInformada = sc.nextInt();
                        System.out.print("Digite a matrícula do estudante: ");
                        int matriculaInformada = sc.nextInt();
                        sc.nextLine();
                        Estudante novoEstudante = new Estudante(nomeInformado, idadeInformada, matriculaInformada);
                        lista.add(novoEstudante);
                    }
                    case 2 -> {
                        if(lista.isEmpty()) {
                            System.out.println("A lista de estudantes está vazia!");
                        } else {
                            System.out.println("\n--- Lista de Estudantes ---");
                            
                            System.out.println("NOME\t\t| IDADE\t| MATRÍCULA");
                            for(Estudante e : lista) {
                                System.out.println(e.getNome() + "\t\t| " + e.getIdade() + "\t|" + e.getMatricula());
                            }
                        }
                    }
                    case 3 -> System.out.println("Encerrando o sistema de estudantes... Até logo!");
                    default -> System.out.println("Digite um valor válido.");
                }
            }
        }
    }
}