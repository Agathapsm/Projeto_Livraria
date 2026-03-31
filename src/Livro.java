public class Livro {
    private String titulo;
    private String autor;
    private int ano;
    private String categoria;
    private boolean emprestado;
    private int posicao;

    public Livro(String titulo, String autor, int ano, String categoria, boolean emprestado, int posicao) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.categoria = categoria;
        this.emprestado = emprestado;
        this.posicao = posicao;
    }

    public String listagem() {
        return "---------------------------------\n" +
                titulo+ " - " + autor +" - " + "(" +ano+ ")" + " - " +categoria+ " - emprestado: "+emprestado+" - posição: "+posicao;
    }

    public String emprestado() {
        if (emprestado) {
            return "Esse livro foi emprestado e está INDISPONÍVEL!";
        }
        else {
            return "Esse livro está DISPONÍVEL!";
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getPosicao() {
        return posicao;
    }

    public void setPosicao(int posicao) {
        this.posicao = posicao;
    }
}
