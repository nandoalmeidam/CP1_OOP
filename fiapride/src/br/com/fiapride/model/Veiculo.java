package br.com.fiapride.model;

public class Veiculo {

    private String usuario;
    private String placa;
    private double combustivel;
    private double saldo;

    public Veiculo(String usuario, String placa, double combustivel, double saldo) {
        this.setUsuario(usuario);
        this.setPlaca(placa);
        this.setCombustivel(combustivel);
        this.setSaldo(saldo);
    }

    public void adicionarSaldo(double valor) {
        if (valor <= 0) {
            System.out.println("Erro: o valor da recarga deve ser maior que zero.");
            return;
        }

        this.setSaldo(this.saldo + valor);
        System.out.println("Recarga realizada. Novo saldo: R$ " + this.saldo);
    }

    public void gastarCombustivel(double litros) {
        if (litros <= 0) {
            System.out.println("Erro: a quantidade de combustivel deve ser maior que zero.");
            return;
        }

        if (this.combustivel < litros) {
            System.out.println("Erro: combustivel insuficiente.");
            return;
        }

        this.setCombustivel(this.combustivel - litros);
        System.out.println("Combustivel restante: " + this.combustivel + " litros.");
    }

    public String getUsuario() {
        return this.usuario;
    }

    public String getPlaca() {
        return this.placa;
    }

    public double getCombustivel() {
        return this.combustivel;
    }

    public double getSaldo() {
        return this.saldo;
    }

    private void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    private void setPlaca(String placa) {
        this.placa = placa;
    }

    private void setCombustivel(double combustivel) {
        if (combustivel >= 0) {
            this.combustivel = combustivel;
        } else {
            System.out.println("Erro de seguranca: combustivel negativo bloqueado!");
        }
    }

    private void setSaldo(double saldo) {
        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            System.out.println("Erro de seguranca: saldo negativo bloqueado!");
        }
    }
}