package util;
import model.*;
import service.SistemaReservas;
import exception.ReservaException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
public class ArquivoCSV {
    public static void salvar(SistemaReservas sistema) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("equipamentos.csv"))) {
            for (Equipamento e : sistema.getEquipamentos()) {
                writer.write(e.getCodigo() + ";" + e.getNome() + ";" + e.getTipo());
                writer.newLine();
            }
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("reservas.csv"))) {
            for (Reserva r : sistema.getReservas()) {
                writer.write(r.getId() + ";" + r.getEquipamento().getCodigo() + ";"
                    + r.getResponsavel() + ";" + r.getData() + ";" + r.getInicio() + ";" + r.getFim());
                writer.newLine();
            }
        }
    }
    public static void carregar(SistemaReservas sistema) throws IOException, ReservaException {
        File arquivoEquipamentos = new File("equipamentos.csv");
        if (arquivoEquipamentos.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(arquivoEquipamentos))) {
                String linha;
                while ((linha = reader.readLine()) != null) {
                    String[] dados = linha.split(";", -1);
                    if (dados.length != 3) {
                        throw new IOException("Linha invalida em equipamentos.csv");
                    }
                    Equipamento equipamento;
                    switch (dados[2]) {
                        case "Projetor":
                            equipamento = new Projetor(dados[0], dados[1]);
                            break;
                        case "Kit de Notebooks":
                            equipamento = new KitDeNotebooks(dados[0], dados[1]);
                            break;
                        case "Kit de Robotica":
                            equipamento = new KitDeRobotica(dados[0], dados[1]);
                            break;
                        default:
                            throw new IOException("Tipo de equipamento invalido.");
                    }
                    sistema.cadastrarEquipamento(equipamento);
                }
            }
        }
        File arquivoReservas = new File("reservas.csv");
        if (arquivoReservas.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(arquivoReservas))) {
                String linha;
                while ((linha = reader.readLine()) != null) {
                    String[] dados = linha.split(";", -1);
                    if (dados.length != 6) {
                        throw new IOException("Linha invalida em reservas.csv");
                    }
                    Equipamento equipamento = sistema.buscarEquipamento(dados[1]);
                    if (equipamento == null) {
                        throw new IOException("Equipamento da reserva nao encontrado.");
                    }
                    Reserva reserva = new Reserva(Integer.parseInt(dados[0]), equipamento,
                        dados[2], LocalDate.parse(dados[3]), LocalTime.parse(dados[4]), LocalTime.parse(dados[5]));
                    sistema.adicionarReserva(reserva);
                }
            }
        }
    }
}
