package com.classes.entity;
import java.util.ArrayList;
import java.util.List;

public abstract class Funcionario {
    protected int id;
    protected String nome;
    protected List<RegistroHorario> registros;

    public Funcionario(int id, String nome) {
        this.id = id;
        this.nome = nome;
        this.registros = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public List<RegistroHorario> getRegistros() {
        return registros;
    }

    public abstract boolean podeBaterPonto();

    public abstract int limiteHoraExtra();

    public void adicionarRegistro(RegistroHorario registro) {
        registros.add(registro);
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Nome: " + nome + " | Cargo: " + this.getClass().getSimpleName();
    }
}