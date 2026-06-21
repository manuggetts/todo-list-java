import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Tarefa> tarefas = new ArrayList<>();

        System.out.println("ToDo List");

        try (Scanner sc = new Scanner(System.in)) {
            boolean executando = true;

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

                switch (opcao) {
                    case 1 -> cadastrarTarefa(sc, tarefas);
                    case 2 -> listarTarefasPendentes(tarefas);
                    case 3 -> buscarTarefaPorTipo(sc, tarefas);
                    case 4 -> marcarTarefaComoConcluida(sc, tarefas);
                    case 5 -> excluirTarefa(sc, tarefas);
                    case 0 -> executando = false;
                    default -> System.out.println("Opção inválida");
                }
            }
        }

    }

    private static void cadastrarTarefa(Scanner sc, List<Tarefa> tarefas) {
        System.out.println("Digite o tipo: ");
        String tipo = sc.nextLine();
        System.out.println("Digite o Titulo: ");
        String titulo = sc.nextLine();
        System.out.println("Digite a descricao: ");
        String descricao = sc.nextLine();
        System.out.println("Digite a data de entrega (yyyy-mm-dd): ");
        LocalDate dataEntrega = LocalDate.parse(sc.nextLine());

        tarefas.add(new Tarefa(tipo, titulo, descricao, dataEntrega));
        System.out.println("Tarefa cadastrada com sucesso");
    }

    private static void listarTarefasPendentes(List<Tarefa> tarefas) {
        boolean encontrou = false;

        for (int i = 0; i < tarefas.size(); i++) {
            Tarefa tarefa = tarefas.get(i);

            if (!tarefa.isConcluida()) {
                System.out.println("--- Tarefa " + (i + 1) + " ---");
                System.out.println(tarefa);
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhuma tarefa pendente encontrada");
        }
    }

    private static void buscarTarefaPorTipo(Scanner sc, List<Tarefa> tarefas) {
        System.out.println("Digite o tipo para buscar: ");
        String tipoBuscado = sc.nextLine();
        boolean encontrou = false;

        for (int i = 0; i < tarefas.size(); i++) {
            Tarefa tarefa = tarefas.get(i);

            if (tarefa.getTipo().equalsIgnoreCase(tipoBuscado)) {
                System.out.println("--- Tarefa " + (i + 1) + " ---");
                System.out.println(tarefa);
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhuma tarefa encontrada para esse tipo");
        }
    }

    private static void marcarTarefaComoConcluida(Scanner sc, List<Tarefa> tarefas) {
        int indice = lerIndiceTarefa(sc, tarefas, "marcar como concluída");

        if (indice == -1) {
            return;
        }

        tarefas.get(indice).setConcluida(true);
        System.out.println("Tarefa marcada como concluída");
    }

    private static void excluirTarefa(Scanner sc, List<Tarefa> tarefas) {
        int indice = lerIndiceTarefa(sc, tarefas, "excluir");

        if (indice == -1) {
            return;
        }

        tarefas.remove(indice);
        System.out.println("Tarefa excluída");
    }

    private static int lerIndiceTarefa(Scanner sc, List<Tarefa> tarefas, String acao) {
        if (tarefas.isEmpty()) {
            System.out.println("Não há tarefas cadastradas");
            return -1;
        }

        for (int i = 0; i < tarefas.size(); i++) {
            System.out.println((i + 1) + " - " + tarefas.get(i).getTitulo());
        }

        System.out.println("Digite o número da tarefa para " + acao + ": ");
        int numeroTarefa = sc.nextInt();
        sc.nextLine();

        int indice = numeroTarefa - 1;

        if (indice < 0 || indice >= tarefas.size()) {
            System.out.println("Tarefa inválida");
            return -1;
        }

        return indice;
    }
}