public class ContaBancaria {
    String titular;
    int conta;
    double saldo;

    public ContaBancaria(String titular, int conta, double saldo) {
        this.titular = titular;
        this.conta = conta;
        this.saldo = saldo;
    }

    public int getConta() {
        return this.conta;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
        }
    }
}