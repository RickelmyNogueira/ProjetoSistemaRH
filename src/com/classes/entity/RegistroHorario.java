package com.classes.entity;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

public class RegistroHorario {
    private LocalDate data;
    private LocalTime entrada;
    private LocalTime saida;

    public RegistroHorario(LocalDate data, LocalTime entrada, LocalTime saida) {
        this.data = data;
        this.entrada = entrada;
        this.saida = saida;
    }

    public double calcularHoras() {

        long minutos = Duration.between(entrada, saida).toMinutes();

        minutos = minutos - 60;

        return minutos / 60.0;
    }

    @Override
    public String toString() {
        return "Data: " + data + " | Entrada: " + entrada + " | Saída: " + saida + " | Horas: " + calcularHoras();
    }
}