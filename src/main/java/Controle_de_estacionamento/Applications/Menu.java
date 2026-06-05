package Controle_de_estacionamento.Applications;

import Controle_de_estacionamento.Enums.Status_Vaga; // Ajustado para o nome correto
import Controle_de_estacionamento.Entities.Estacionamento;
import Controle_de_estacionamento.Entities.Motorista;
import java.util.Scanner;

public class Menu {

    Scanner sc = new Scanner(System.in);

    // Ajustado de StatusVaga para Status_Vaga
    Status_Vaga[] listaDeVagas = new Status_Vaga[5];
    Estacionamento estacionamento = new Estacionamento(listaDeVagas);

    String[] placas = new String[5];
    String[] modelos = new String[5];
    int[] horas = new int[5];
    Motorista motorista = new Motorista(placas, modelos, horas);

    public Menu() {
        for (int i = 0; i < listaDeVagas.length; i++) {
            listaDeVagas[i] = Status_Vaga.DISPONIVEL; // Ajustado aqui
        }
    }

    public void menuPrincipal() {
        System.out.println("===== BEM VINDO AO SISTEMA DE ESTACIONAMENTO! =====");

        int quantVeiculos = 0;
        int opcao = 0;

        while (opcao != 3) {
            System.out.println(
                    "\n Selecione a açao que deseja ser feita" +
                            "\n [1] Ocupar vaga" +
                            "\n [2] Liberar vaga" +
                            "\n [3] Sair"
            );
            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                System.out.println("Qual vaga você quer ocupar?");
                int vagaDesejada = sc.nextInt();
                sc.nextLine();

                if (estacionamento.verificarVagas(vagaDesejada)) {
                    System.out.println("Vaga disponivel!");
                    System.out.println("Informe a placa do veiculo");
                    placas[vagaDesejada] = sc.nextLine();

                    System.out.println("Informe o modelo do veiculo");
                    modelos[vagaDesejada] = sc.nextLine();

                    System.out.println("Informe o horario de entrada");
                    horas[vagaDesejada] = sc.nextInt();

                    estacionamento.ocuparVaga(vagaDesejada);
                    System.out.println("Vaga OCUPADA pelo veiculo " + motorista.getModelo(vagaDesejada) + " Placa: " + motorista.getPlaca(vagaDesejada));
                    System.out.println("Horario de entrada: " + motorista.getHoraDeInicio(vagaDesejada) + "Horas");
                    quantVeiculos++;
                } else {
                    System.out.println("Esta vaga não esta disponivel");
                }
            }
            else if (opcao == 2) {
                System.out.println("Qual vaga deseja liberar");
                int liberarVaga = sc.nextInt();
                sc.nextLine();

                if (!estacionamento.verificarVagas(liberarVaga)) {
                    System.out.println("Veiculo "+ motorista.getModelo(liberarVaga) + " Placa: "+motorista.getPlaca(liberarVaga));
                    System.out.println("Informe o horario de saida do veiculo");
                    int horaSaida = sc.nextInt();
                    sc.nextLine();

                    int horaDeEntrada = motorista.getHoraDeInicio(liberarVaga);
                    double valorFinal = estacionamento.registrarSaida(horaDeEntrada, horaSaida);

                    System.out.println("Valor a pagar: "+valorFinal);
                    estacionamento.liberarVaga(liberarVaga);
                    System.out.println("Vaga liberada com sucesso!");
                }
                else {
                    System.out.println("Essa vaga ja esta vazia");
                }
            }
        }
    }
}