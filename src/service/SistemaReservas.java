package service;
import model.*;
import exception.ReservaException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Duration;
public class SistemaReservas {
    private HashMap<String, Equipamento> equipamentos = new HashMap<>();
    private ArrayList<Reserva> reservas = new ArrayList<>();
    private HashSet<Integer> idsReservas = new HashSet<>();
    private int proximoId = 1;
    private static final LocalTime ABERTURA = LocalTime.of(8, 0);
    private static final LocalTime FECHAMENTO = LocalTime.of(18, 0);

    public void cadastrarEquipamento(Equipamento equipamento) throws ReservaException {
        if (equipamento.getCodigo().isBlank() || equipamento.getNome().isBlank()) {
            throw new ReservaException("Codigo e nome sao obrigatorios.");
        }
        if (equipamentos.containsKey(equipamento.getCodigo())) {
            throw new ReservaException("Codigo de equipamento ja cadastrado.");
        }
        equipamentos.put(equipamento.getCodigo(), equipamento);
    }
    public void listarEquipamentos() {
        if (equipamentos.isEmpty()) {
            System.out.println("Nenhum equipamento cadastrado.");
            return;
        }
        for (Equipamento equipamento : equipamentos.values()) {
            System.out.println(equipamento);
        }
    }
    public void realizarReserva(String codigo, String responsavel, LocalDate data,
                                LocalTime inicio, LocalTime fim) throws ReservaException {
        Equipamento equipamento = equipamentos.get(codigo);
        if (equipamento == null) {
            throw new ReservaException("Equipamento nao encontrado.");
        }
        if (responsavel.isBlank()) {
            throw new ReservaException("Informe o nome do responsavel.");
        }
        if (data.isBefore(LocalDate.now())) {
            throw new ReservaException("Nao e permitido reservar em datas passadas.");
        }
        validarHorarios(equipamento, inicio, fim);
        validarConflito(codigo, data, inicio, fim);
        Reserva reserva = new Reserva(proximoId, equipamento, responsavel, data, inicio, fim);
        adicionarReserva(reserva);
        System.out.println("Reserva realizada! ID: " + reserva.getId());
    }
    private void validarHorarios(Equipamento equipamento, LocalTime inicio, LocalTime fim)
            throws ReservaException {
        if (!fim.isAfter(inicio)) {
            throw new ReservaException("O termino deve ser posterior ao inicio.");
        }
        if (inicio.isBefore(ABERTURA) || fim.isAfter(FECHAMENTO)) {
            throw new ReservaException("Horario permitido: 08:00 ate 18:00.");
        }
        Duration duracao = Duration.between(inicio, fim);
        Duration limite = Duration.ofHours(equipamento.getDuracaoMaxima());
        if (duracao.compareTo(limite) > 0) {
            throw new ReservaException("Duracao maxima permitida: "
                    + equipamento.getDuracaoMaxima() + " horas.");
        }
    }
    private void validarConflito(String codigo, LocalDate data, LocalTime inicio, LocalTime fim)
            throws ReservaException {
        for (Reserva reserva : reservas) {
            boolean mesmoEquipamento = reserva.getEquipamento().getCodigo().equals(codigo);
            boolean mesmaData = reserva.getData().equals(data);
            if (mesmoEquipamento && mesmaData && reserva.possuiConflito(inicio, fim)) {
                throw new ReservaException("Equipamento ja reservado neste horario.");
            }
        }
    }
    public void consultarAgenda(LocalDate data) {
        boolean encontrou = false;
        ArrayList<Reserva> agenda = new ArrayList<>();
        for (Reserva reserva : reservas) {
            if (reserva.getData().equals(data)) {
                agenda.add(reserva);
                encontrou = true;
            }
        }
        agenda.sort((a, b) -> a.getInicio().compareTo(b.getInicio()));
        System.out.println("\nAgenda do dia: " + data);
        for (Reserva reserva : agenda) {
            System.out.println(reserva);
        }
        if (!encontrou) {
            System.out.println("Nenhuma reserva encontrada.");
        }
    }
    public void cancelarReserva(int id) throws ReservaException {
        if (!idsReservas.contains(id)) {
            throw new ReservaException("Reserva nao encontrada.");
        }
        for (int i = 0; i < reservas.size(); i++) {
            if (reservas.get(i).getId() == id) {
                reservas.remove(i);
                idsReservas.remove(id);
                System.out.println("Reserva cancelada.");
                return;
            }
        }
    }
    public void adicionarReserva(Reserva reserva) throws ReservaException {
        if (!idsReservas.add(reserva.getId())) {
            throw new ReservaException("ID de reserva duplicado.");
        }
        reservas.add(reserva);
        if (reserva.getId() >= proximoId) {
            proximoId = reserva.getId() + 1;
        }
    }
    public Equipamento buscarEquipamento(String codigo) { return equipamentos.get(codigo); }
    public ArrayList<Equipamento> getEquipamentos() { return new ArrayList<>(equipamentos.values()); }
    public ArrayList<Reserva> getReservas() { return new ArrayList<>(reservas); }
}
