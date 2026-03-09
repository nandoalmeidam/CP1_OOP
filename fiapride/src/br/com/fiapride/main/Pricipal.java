package br.com.fiapride.main;

import br.com.fiapride.model.Veiculo;

public class Pricipal {

    public static void main(String[] args) {
        System.out.println("--- Iniciando o Sistema FiapRide --- \n");

        Veiculo veiculo1 = new Veiculo("Carlos", "ABC-1234", 50.0, 100.0);
        System.out.println(">>> Adicionando saldo no veiculo 1:");
        veiculo1.adicionarSaldo(20.0);

        Veiculo veiculo2 = new Veiculo("Ana", "XYZ-9876", 15.0, 30.0);
        System.out.println(">>> Adicionando saldo no veiculo 2:");
        veiculo2.adicionarSaldo(10.0);

        System.out.println("\n--- Status dos Veiculos ---");
        System.out.println("Usuario: " + veiculo1.getUsuario() +
                " | Placa: " + veiculo1.getPlaca() +
                " | Combustivel: " + veiculo1.getCombustivel() +
                " litros | Saldo: R$ " + veiculo1.getSaldo());

        System.out.println("Usuario: " + veiculo2.getUsuario() +
                " | Placa: " + veiculo2.getPlaca() +
                " | Combustivel: " + veiculo2.getCombustivel() +
                " litros | Saldo: R$ " + veiculo2.getSaldo());

        System.out.println("\n--- Gastando Combustivel ---");
        veiculo1.gastarCombustivel(10.0);
        veiculo2.gastarCombustivel(20.0);
    }
}