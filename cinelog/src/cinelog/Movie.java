package cinelog;

public class Movie {

    private Long id;
    private String titulo;
    private String diretor;
    private int anoDeLancamento;
    private String genero;
    private double nota;

    public Movie() {}

    public Movie(Long id, String titulo, String diretor, int anoDeLancamento, String genero, double nota) {
        this.id = id;
        this.titulo = titulo;
        this.diretor = diretor;
        this.anoDeLancamento = anoDeLancamento;
        this.genero = genero;
        this.nota = nota;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDiretor() { return diretor; }
    public void setDiretor(String diretor) { this.diretor = diretor; }

    public int getAnoDeLancamento() { return anoDeLancamento; }
    public void setAnoDeLancamento(int anoDeLancamento) { this.anoDeLancamento = anoDeLancamento; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public double getNota() { return nota; }
    public void setNota(double nota) { this.nota = nota; }

    @Override
    public String toString() {
        return String.format(
            "┌──────────────────────────────────────────┐\n" +
            "│ ID      : %-30s │\n" +
            "│ Título  : %-30s │\n" +
            "│ Diretor : %-30s │\n" +
            "│ Ano     : %-30s │\n" +
            "│ Gênero  : %-30s │\n" +
            "│ Nota    : %-30s │\n" +
            "└──────────────────────────────────────────┘",
            id,
            truncate(titulo, 30),
            truncate(diretor, 30),
            anoDeLancamento,
            truncate(genero, 30),
            String.format("%.1f / 10.0", nota)
        );
    }

    private String truncate(String value, int maxLen) {
        if (value == null) return "";
        return value.length() > maxLen ? value.substring(0, maxLen - 3) + "..." : value;
    }
}
