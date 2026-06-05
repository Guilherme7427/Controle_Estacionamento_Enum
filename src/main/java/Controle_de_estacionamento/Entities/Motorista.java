package Controle_de_estacionamento.Entities;

import java.lang.reflect.Array;

public class Motorista {
    private String[] placa;
    private String[] modelo;
    private int[] horaDeInicio;

    public Motorista(String[] placa, String[] modelo, int[] horaDeInicio) {
        this.placa = placa;
        this.modelo =modelo;
        this.horaDeInicio = horaDeInicio;
    }

    public String getPlaca(int registrarPlaca) {
        return this.placa[registrarPlaca];
    }
    public String getModelo(int registrarModelo) {
        return this.modelo[registrarModelo];
    }

    public int getHoraDeInicio(int liberarVaga) {
        return this.horaDeInicio[liberarVaga];
    }
}
