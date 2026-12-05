import java.util.Locale;

public class ExerciciosLivros {

    // --- EXERCÍCIO 8: Contar livros por autor ---
    public static int contarPorAutor(livro[] livros, String autor) {
        int contador = 0;
        for (int i = 0; i < livros.length; i++) {
            if (livros[i].autor.equals(autor)) {
                contador++;
            }
        }
        return contador;
    }

    // --- EXERCÍCIO 11: Bubble Sort por preço (mais barato ao mais caro) ---
    public static void ordenarPorPreco(livro[] livros) {
        for (int i = 0; i < livros.length - 1; i++) {
            for (int j = 0; j < livros.length - 1 - i; j++) {
                if (livros[j].preco > livros[j + 1].preco) {
                    livro temp = livros[j];
                    livros[j] = livros[j + 1];
                    livros[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        Locale ptBR = Locale.forLanguageTag("pt-BR");

        // Vetor com os 5 livros de teste
        livro[] livros = {
                new livro("Java: Como Programar", "Deitel", 289.00),
                new livro("Lógica de Programação", "Edécio Fernando Iepsen", 89.90),
                new livro("Dom Casmurro", "Machado de Assis", 35.90),
                new livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 42.50),
                new livro("O Cortiço", "Aluísio Azevedo", 29.90)
        };

        // --- EXERCÍCIO 3: Total e preço médio dos livros ---
        double total = 0;
        for (int i = 0; i < livros.length; i++) {
            total += livros[i].preco;
        }
        double media = total / livros.length;

        System.out.println("=== Exercício 3 ===");
        System.out.printf(ptBR, "Total: R$ %.2f%n", total);
        System.out.printf(ptBR, "Preço médio: R$ %.2f%n", media);

        System.out.println();

        // --- EXERCÍCIO 4: Livro mais caro e mais barato ---
        livro maisCaro = livros[0];
        livro maisBarato = livros[0];

        for (int i = 1; i < livros.length; i++) {
            if (livros[i].preco > maisCaro.preco) {
                maisCaro = livros[i];
            }
            if (livros[i].preco < maisBarato.preco) {
                maisBarato = livros[i];
            }
        }

        System.out.println("=== Exercício 4 ===");
        System.out.printf(ptBR, "Mais caro: %s (R$ %.2f)%n", maisCaro.titulo, maisCaro.preco);
        System.out.printf(ptBR, "Mais barato: %s (R$ %.2f)%n", maisBarato.titulo, maisBarato.preco);

        System.out.println();

        // --- EXERCÍCIO 5: Contar livros acima de R$ 50,00 ---
        int contadorAcima50 = 0;
        for (int i = 0; i < livros.length; i++) {
            if (livros[i].preco > 50.00) {
                contadorAcima50++;
            }
        }

        System.out.println("=== Exercício 5 ===");
        System.out.println("Livros acima de R$ 50,00: " + contadorAcima50);

        System.out.println();

        // --- EXERCÍCIO 8: Livros por autor ---
        System.out.println("=== Exercício 8 ===");
        String[] autoresTeste = { "Machado de Assis", "Clarice Lispector" };
        for (String autor : autoresTeste) {
            int qtd = contarPorAutor(livros, autor);
            System.out.println(autor + ": " + qtd + " livro(s)");
        }

        System.out.println();

        // --- EXERCÍCIO 11: Ordenação com Bubble Sort ---
        System.out.println("=== Exercício 11 ===");
        ordenarPorPreco(livros);
        for (int i = 0; i < livros.length; i++) {
            System.out.printf(ptBR, "%s | R$ %.2f%n", livros[i].titulo, livros[i].preco);
        }
    }
}