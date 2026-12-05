public class alunos {

    // --- EXERCÍCIO 3: Método de busca linear por nome ---
    public static int buscarPorNome(Aluno[] alunos, String nome) {
        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i].nome.equals(nome)) {
                return i; // Devolve a posição onde encontrou o aluno
            }
        }
        return -1; // Devolve -1 se percorrer tudo e não encontrar
    }

    public static void main(String[] args) {
        // Criação do vetor com os 4 alunos de teste
        Aluno[] alunos = {
                new Aluno("Luiz", 8.0, 9.0), // média: 8.5
                new Aluno("Patrícia", 5.0, 6.0), // média: 5.5
                new Aluno("Severino", 7.0, 7.5), // média: 7.25
                new Aluno("Jackson", 9.0, 9.0) // média: 9.0
        };

        // --- EXERCÍCIO 1: Percorrer o vetor e exibir todos ---
        System.out.println("=== Exercício 1: Todos os alunos ===");
        for (int i = 0; i < alunos.length; i++) {
            System.out.println(alunos[i].nome + " | média: " + alunos[i].calcularMedia());
        }

        System.out.println();

        // --- EXERCÍCIO 2: Exibir somente alunos com média >= 7.0 ---
        System.out.println("=== Exercício 2: Aprovados (média >= 7.0) ===");
        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i].calcularMedia() >= 7.0) {
                System.out.println(alunos[i].nome + " | média: " + alunos[i].calcularMedia());
            }
        }

        System.out.println();

        // --- EXERCÍCIO 3: Testar a busca linear ---
        System.out.println("=== Exercício 3: Busca por nome ===");
        String[] nomesParaBuscar = { "Severino", "Fernanda" };

        for (String nomeBuscado : nomesParaBuscar) {
            int pos = buscarPorNome(alunos, nomeBuscado);

            if (pos != -1) {
                System.out.println(alunos[pos].nome + " | média: " + alunos[pos].calcularMedia());
            } else {
                System.out.println(nomeBuscado + ": aluno não encontrado.");
            }
        }
    }
}