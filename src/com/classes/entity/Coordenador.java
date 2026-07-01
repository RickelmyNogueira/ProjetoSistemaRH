package com.classes.entity;
public class Coordenador extends Funcionario {
        public Coordenador(int id, String nome) {
            super(id, nome);
        }

        @Override
        public boolean podeBaterPonto() {
            return false;
        }

        @Override
        public int limiteHoraExtra() {
            return 5;
        }
    }