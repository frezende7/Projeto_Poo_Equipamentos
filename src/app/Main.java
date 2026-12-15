package app;
import model.*;
import service.SistemaReservas;
import exception.ReservaException;
import util.ArquivoCSV;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.io.IOException;
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static SistemaReservas sistema = new SistemaReservas();
    public static void main(String[] args) {
        try {
            ArquivoCSV.carregar(sistema);
        } catch (Exception e) {
            System.out.println("Erro ao carregar arquivos: " + e.getMessage());
            return;
        }
        int opcao = -1;
        do {
            exibirMenu();
            try {
                if (!scanner.hasNextLine()) break;
                opcao = Integer.parseInt(scanner.nextLine());
                switch (opcao) {
                    case 1:
                        cadastrarEquipamento();
                        ArquivoCSV.salvar(sistema);
                        break;
                    case 2:
                        sistema.listarEquipamentos();
                        break;
                    case 3:
                        realizarReserva();
                        ArquivoCSV.salvar(sistema);
                        break;
                    case 4:
                        consultarAgenda();
                        break;
                    case 5:
                        cancelarReserva();
                        ArquivoCSV.salvar(sistema);
                        break;
                    case 0:
                        ArquivoCSV.salvar(sistema);
                        System.out.println("Programa encerrado.");
                        break;
                    default:
                        System.out.println("Opcao invalida.");
                }
            } catch (ReservaException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Informe um numero valido.");
            } catch (DateTimeParseException e) {
                System.out.println("Data ou horario invalido.");
            } catch (IOException e) {
                System.out.println("Erro ao salvar arquivo: " + e.getMessage());
            }
        } while (opcao != 0);
        scanner.close();
    }
    private static void exibirMenu() {
        System.out.println("\n==============================");
        System.out.println(" SISTEMA DE RESERVAS DO CAMPUS");
        System.out.println("==============================");
        System.out.println("1 - Cadastrar equipamento");
        System.out.println("2 - Listar equipamentos");
        System.out.println("3 - Realizar reserva");
        System.out.println("4 - Consultar agenda do dia");
        System.out.println("5 - Cancelar reserva");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opcao: ");
    }
    private static void cadastrarEquipamento() throws ReservaException {
        System.out.println("\nTipos de equipamento:");
        System.out.println("1 - Projetor");
        System.out.println("2 - Kit de Notebooks");
        System.out.println("3 - Kit de Robotica");
        System.out.print("Tipo: ");
        int tipo = Integer.parseInt(scanner.nextLine());
        System.out.print("Codigo: ");
        String codigo = lerTexto().toUpperCase();
        System.out.print("Nome: ");
        String nome = lerTexto();
        Equipamento equipamento;
        switch (tipo) {
            case 1: equipamento = new Projetor(codigo, nome); break;
            case 2: equipamento = new KitDeNotebooks(codigo, nome); break;
            case 3: equipamento = new KitDeRobotica(codigo, nome); break;
            default: throw new ReservaException("Tipo de equipamento invalido.");
        }
        sistema.cadastrarEquipamento(equipamento);
        System.out.println("Equipamento cadastrado!");
    }
    private static void realizarReserva() throws ReservaException {
        sistema.listarEquipamentos();
        System.out.print("\nCodigo do equipamento: ");
        String codigo = lerTexto().toUpperCase();
        System.out.print("Responsavel: ");
        String responsavel = lerTexto();
        System.out.print("Data (AAAA-MM-DD): ");
        LocalDate data = LocalDate.parse(scanner.nextLine());
        System.out.print("Inicio (HH:MM): ");
        LocalTime inicio = LocalTime.parse(scanner.nextLine());
        System.out.print("Fim (HH:MM): ");
        LocalTime fim = LocalTime.parse(scanner.nextLine());
        sistema.realizarReserva(codigo, responsavel, data, inicio, fim);
    }
    private static void consultarAgenda() {
        System.out.print("Data (AAAA-MM-DD) ou Enter para hoje: ");
        String entrada = scanner.nextLine().trim();
        LocalDate data;
        if (entrada.isEmpty()) {
            data = LocalDate.now();
        } else {
            data = LocalDate.parse(entrada);
        }
        sistema.consultarAgenda(data);
    }
    private static void cancelarReserva() throws ReservaException {
        System.out.print("ID da reserva: ");
        int id = Integer.parseInt(scanner.nextLine());
        sistema.cancelarReserva(id);
    }
    private static String lerTexto() throws ReservaException {
        String texto = scanner.nextLine().trim();
        if (texto.isEmpty() || texto.contains(";")) {
            throw new ReservaException("Texto vazio ou com caractere invalido.");
        }
        return texto;
    }
}
