import com.classes.entity.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SistemaRH sistema = new SistemaRH();

        int opcao;

        do {

            System.out.println("1-Cadastrar");
            System.out.println("2-Registrar horário");
            System.out.println("3-Buscar");
            System.out.println("4-Remover");
            System.out.println("5-Listar funcionários");
            System.out.println("6-Listar registros");
            System.out.println("0-Sair");

            opcao = sc.nextInt();

            switch (opcao) {

                case 1:

                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.println("1-Gerente");
                    System.out.println("2-Coordenador");
                    System.out.println("3-Analista");
                    System.out.println("4-Assistente");
                    System.out.println("5-Estagiário");

                    int tipo = sc.nextInt();

                    switch (tipo) {
                        case 1:
                            sistema.cadastrar(new Gerente(id,nome));
                            break;

                        case 2:
                            sistema.cadastrar(new Coordenador(id,nome));
                            break;

                        case 3:
                            sistema.cadastrar(new Analista(id,nome));
                            break;

                        case 4:
                            sistema.cadastrar(new Assistente(id,nome));
                            break;

                        case 5:
                            sistema.cadastrar(new Estagiario(id,nome));
                            break;
                    }

                    break;

                case 2:

                    System.out.print("ID funcionário: ");
                    int codigo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Data (AAAA-MM-DD): ");
                    LocalDate data = LocalDate.parse(sc.nextLine());

                    System.out.print("Entrada (HH:mm): ");
                    LocalTime entrada = LocalTime.parse(sc.nextLine());

                    System.out.print("Saída (HH:mm): ");
                    LocalTime saida = LocalTime.parse(sc.nextLine());

                    sistema.registrarHorario(codigo, data, entrada, saida);

                    break;

                case 3:

                    System.out.print("ID: ");

                    Funcionario f = sistema.buscar(sc.nextInt());

                    System.out.println(f != null ? f : "Não encontrado");

                    break;

                case 4:

                    System.out.print("ID: ");

                    sistema.remover(sc.nextInt());

                    break;

                case 5:

                    sistema.listarFuncionarios();
                    break;

                case 6:

                    System.out.print("ID: ");
                    sistema.listarRegistros(sc.nextInt());

                    break;
            }

        } while (opcao != 0);

        sc.close();
    }
}