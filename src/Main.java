import java.util.Scanner;
import java.util.Locale;
public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Livro[] livros = new Livro[5];
        livros[0] = new Livro("A Metamorfose", "Franz Kafka", 1915, "Novela", true, 2);
        livros[1] = new Livro("Cinco minutos por dia", "Alex Ikonn", 2018, "Autoajuda", false, 5);
        livros[2] = new Livro("Dom Casmurro", "Machado de Assis", 1899, "Romance", false, 3);
        livros[3] = new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 1943, "Fábula", false, 4);
        livros[4] = new Livro("1984", "George Orwell", 1949, "Distopia", true, 1);


        System.out.println("--- Exibindo ---");
        for (Livro livro : livros) {
            System.out.println(livro.listagem());
            System.out.println(livro.emprestado());
        }


        System.out.println("\nVocê quer devolver ou pegar um livro emprestado? (Escreva devolver ou emprestado)");
        String escolha = sc.nextLine();

        if (escolha.equalsIgnoreCase("Devolver") || escolha.equalsIgnoreCase("devolver")) {
            System.out.println("Qual livro você está devolvendo?");
            String livro_devolvido = sc.nextLine();
            System.out.println("Obrigado(a) por devolver!");
        } else if (escolha.equalsIgnoreCase("Emprestado") || escolha.equalsIgnoreCase("emprestado")) {
            System.out.println("Qual livro você quer pegar emprestado? (Digite a posição do livro)");
            int livro_emprestado = sc.nextInt();
            String nome = "";
            for (int i = 0; i < livros.length; i++) {
                if (livros[i].getPosicao() == livro_emprestado) {
                    nome = livros[i].getTitulo();
                }
            }System.out.println("O livro escolhido é: "+nome+" e boa leitura!");
        }
        sc.close();
    }
}