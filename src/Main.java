import java.sql.SQLOutput;
import java.time.LocalDate;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        boolean executando = true;

        System.out.println("ToDo List");

        try (Scanner sc = new Scanner(System.in)) {
            while (executando) {
                System.out.println("===== Menu =====");
                System.out.println("1- Cadastrar tarefa");
                System.out.println("2- Listar tarefas pendentes");
                System.out.println("3- Buscar tarefa por tipo");
                System.out.println("4- Marcar tarefa como concluída");
                System.out.println("5- Excluir tarefa");
                System.out.println("0- Sair");
                System.out.println();

                System.out.println("Digite uma opção: ");
                int opcao = sc.nextInt();
                sc.nextLine();

                System.out.println("A opção escolhida foi: " + opcao);

                if (switch (opcao) {
                    case 1 -> {
                        System.out.println("Digite o Titulo: ");
                        String titulo = sc.nextLine();
                        System.out.println("Digite a descricao: ");
                        String descricao = sc.nextLine();
                        System.out.println("Digite a data de entrega (yyyy-mm-dd): ");
                        LocalDate dataEntrega = LocalDate.parse(sc.nextLine());
                        System.out.println("Cadastrar tarefa");

                        Tarefa novaTarefa = new Tarefa(titulo, descricao, dataEntrega);
                        System.out.println(novaTarefa);
                        yield true;
                    }
                    case 2 -> {
                        System.out.println("Listar tarefas pendentes");
                        yield true;
                    }
                    case 3 -> {
                        System.out.println("Buscar tarefa por tipo");
                        yield true;
                    }
                    case 4 -> {
                        System.out.println("Marcar tarefa como concluída");
                        yield true;
                    }
                    case 5 -> {
                        System.out.println("Excluir tarefa");
                        yield true;
                    }
                    case 0 -> false;
                    default -> {
                        System.out.println("Opção inválida");
                        yield true;
                    }
                }) executando = true;
                else executando = false;
            }
        }

    }
}