import java.util.ArrayList;

public class Main {

    static ArrayList<Aluno> lista = new ArrayList<>();

    public static void main(String[] args) {

        int op = -1;

        while (op != 0) {

            System.out.println("\n1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("0 - Sair");

            op = EntradaDados.lerInteiro("Opcao: ");

            if (op == 1) {

                String nome = EntradaDados.lerString("Nome: ");
                double nota = EntradaDados.lerDouble("Nota: ");

                lista.add(new Aluno(nome, nota));

            } else if (op == 2) {

                for (Aluno a : lista) {
                    System.out.println(a);
                }

            } else if (op == 0) {

                System.out.println("Fim do programa.");

            } else {

                System.out.println("Opcao invalida.");
            }
        }
    }
}