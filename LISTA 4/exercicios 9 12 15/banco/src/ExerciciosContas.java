import java.util.Locale;

public class ExerciciosContas {

    // Método auxiliar para gerar o vetor original com as 4 contas de teste
    public static ContaBancaria[] criarContasTeste() {
        return new ContaBancaria[] {
                new ContaBancaria("José Almeida", 10011, 400.0),
                new ContaBancaria("Francisca Lima", 10022, 1200.0),
                new ContaBancaria("Raimundo Costa", 20011, 300.0),
                new ContaBancaria("Valéria Nunes", 20022, 150.0)
        };
    }

    // --- EXERCÍCIO 12: Busca linear pelo número da conta ---
    public static int buscarPorConta(ContaBancaria[] contas, int numero) {
        for (int i = 0; i < contas.length; i++) {
            if (contas[i].getConta() == numero) {
                return i;
            }
        }
        return -1;
    }

    // --- EXERCÍCIO 12: Buscar e depositar pelo número da conta ---
    public static void depositarPorNumero(ContaBancaria[] contas, int numero, double valor) {
        int pos = buscarPorConta(contas, numero);

        if (pos == -1) {
            System.out.println("Conta " + numero + " não encontrada.");
        } else {
            System.out.println("Conta " + numero + " encontrada na posição " + pos + ".");
            contas[pos].depositar(valor);
            System.out.println(contas[pos].titular + " | " + contas[pos].saldo);
        }
    }

    // --- EXERCÍCIO 15: Contar contas com saldo dentro de uma faixa (inclusiva) ---
    public static int contarNaFaixa(ContaBancaria[] contas, double minimo, double maximo) {
        int contador = 0;
        for (int i = 0; i < contas.length; i++) {
            if (contas[i].saldo >= minimo && contas[i].saldo <= maximo) {
                contador++;
            }
        }
        return contador;
    }

    public static void main(String[] args) {
        Locale ptBR = Locale.forLanguageTag("pt-BR");

        // =====================================================================
        // EXERCÍCIO 9: Depositar 100.0 em contas com saldo < 500.0
        // =====================================================================
        System.out.println("=== Exercício 9 ===");
        ContaBancaria[] contasEx9 = criarContasTeste();

        for (int i = 0; i < contasEx9.length; i++) {
            if (contasEx9[i].saldo < 500.0) {
                contasEx9[i].depositar(100.0);
            }
        }

        for (int i = 0; i < contasEx9.length; i++) {
            System.out.println(contasEx9[i].titular + " | " + contasEx9[i].saldo);
        }

        System.out.println();

        // =====================================================================
        // EXERCÍCIO 12: Buscar por número da conta e depositar
        // =====================================================================
        System.out.println("=== Exercício 12 ===");
        ContaBancaria[] contasEx12 = criarContasTeste();

        depositarPorNumero(contasEx12, 20011, 250.0);
        depositarPorNumero(contasEx12, 55555, 100.0);

        System.out.println();

        // =====================================================================
        // EXERCÍCIO 15: Contar contas por faixa de saldo
        // =====================================================================
        System.out.println("=== Exercício 15 ===");
        ContaBancaria[] contasEx15 = criarContasTeste();

        double[][] faixas = {
                { 300.00, 1000.00 },
                { 1000.00, 2000.00 },
                { 2000.00, 5000.00 }
        };

        for (double[] faixa : faixas) {
            double min = faixa[0];
            double max = faixa[1];
            int qtd = contarNaFaixa(contasEx15, min, max);
            System.out.printf(ptBR, "Saldo entre R$ %.2f e R$ %.2f: %d conta(s)%n", min, max, qtd);
        }
    }
}