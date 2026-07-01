package com.classes.entity;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class SistemaRH {

    private List<Funcionario> funcionarios = new ArrayList<>();

    public void cadastrar(Funcionario funcionario) {
        funcionarios.add(funcionario);
    }

    public Funcionario buscar(int id) {

        for (Funcionario f : funcionarios) {
            if (f.getId() == id)
                return f;
        }

        return null;
    }

    public void remover(int id) {
        funcionarios.removeIf(f -> f.getId() == id);
    }

    public void listarFuncionarios() {

        for (Funcionario f : funcionarios) {
            System.out.println(f);
        }
    }

    public void listarRegistros(int id) {

        Funcionario f = buscar(id);

        if (f == null) {
            System.out.println("Funcionário não encontrado.");
            return;
        }

        for (RegistroHorario r : f.getRegistros()) {
            System.out.println(r);
        }
    }

    public void registrarHorario(int id, LocalDate data, LocalTime entrada, LocalTime saida) {

        Funcionario f = buscar(id);

        if (f == null) {
            System.out.println("Funcionário inexistente.");
            return;
        }

        if (!f.podeBaterPonto()) {
            System.out.println("Este tipo de funcionário não bate ponto.");
            return;
        }

        if (entrada.isBefore(LocalTime.of(6,0))) {
            System.out.println("Entrada antes das 06:00.");
            return;
        }

        if (saida.isAfter(LocalTime.of(22,0))) {
            System.out.println("Saída após 22:00.");
            return;
        }

        if (!saida.isAfter(entrada)) {
            System.out.println("Saída deve ser maior que entrada.");
            return;
        }

        long horas = ChronoUnit.HOURS.between(entrada, saida) - 9;

        long extras = Math.max(0, horas);

        if (extras > f.limiteHoraExtra()) {
            System.out.println("Limite de hora extra excedido.");
            return;
        }

        f.adicionarRegistro(new RegistroHorario(data, entrada, saida));

        System.out.println("Registro realizado com sucesso.");
    }
}