package model;
import java.time.LocalDate;
import java.time.LocalTime;
public class Reserva {
    private int id;
    private Equipamento equipamento;
    private String responsavel;
    private LocalDate data;
    private LocalTime inicio;
    private LocalTime fim;
    public Reserva(int id, Equipamento equipamento, String responsavel,
                   LocalDate data, LocalTime inicio, LocalTime fim) {
        this.id = id;
        this.equipamento = equipamento;
        this.responsavel = responsavel;
        this.data = data;
        this.inicio = inicio;
        this.fim = fim;
    }
    public int getId() { return id; }
    public Equipamento getEquipamento() { return equipamento; }
    public String getResponsavel() { return responsavel; }
    public LocalDate getData() { return data; }
    public LocalTime getInicio() { return inicio; }
    public LocalTime getFim() { return fim; }
    public boolean possuiConflito(LocalTime novoInicio, LocalTime novoFim) {
        return novoInicio.isBefore(fim) && novoFim.isAfter(inicio);
    }
    @Override
    public String toString() {
        return "Reserva: " + id + " | Equipamento: " + equipamento.getNome()
            + " | Responsavel: " + responsavel + " | Data: " + data
            + " | Horario: " + inicio + " - " + fim;
    }
}
