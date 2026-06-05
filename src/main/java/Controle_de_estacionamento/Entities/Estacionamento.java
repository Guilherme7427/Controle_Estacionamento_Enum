package Controle_de_estacionamento.Entities;

import Controle_de_estacionamento.Enums.Status_Vaga;

public class Estacionamento {

    private Status_Vaga[] vagasDisponiveis;

    public Estacionamento(Status_Vaga[] vagasDisponiveis) {
        this.vagasDisponiveis = vagasDisponiveis;
    }

    public boolean verificarVagas(int vagaDesejada) {
        return vagasDisponiveis[vagaDesejada] == Status_Vaga.DISPONIVEL;
    }

    public void ocuparVaga(int numeroDaVaga) {
        vagasDisponiveis[numeroDaVaga] = Status_Vaga.OCUPADA;
    }

    public void liberarVaga(int numeroDaVaga) {
        vagasDisponiveis[numeroDaVaga] = Status_Vaga.DISPONIVEL;
    }

    public double registrarSaida(int horaEntrada, int horaSaida) {
        int tempoTotal = horaSaida - horaEntrada;
        double valor = 10.0;
        if (tempoTotal > 1) {
            valor += (tempoTotal - 1) * 5.0;
        }
        return valor;
    }
}

