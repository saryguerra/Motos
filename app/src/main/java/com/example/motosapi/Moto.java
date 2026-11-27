package com.example.motosapi;

public class Moto {
        private String marca;
        private String modelo;
        private String anio;
        private String tipo;
        private String motor;

        public Moto(String marca, String modelo, String anio, String tipo, String motor) {
            this.marca = marca;
            this.modelo = modelo;
            this.anio = anio;
            this.tipo = tipo;
            this.motor = motor;
        }

        public String getMarca() {
            return marca;
        }

        public String getModelo() {
            return modelo;
        }

        public String getAnio() {
            return anio;
        }

        public String getTipo() {
            return tipo;
        }

        public String getMotor() {
            return motor;
        }
    }

