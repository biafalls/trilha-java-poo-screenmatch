package br.com.alura.screenmatch.modelos;

public class Serie extends Titulo {
    private int temporadas;
    private int episodiosPorTemporada;
    private boolean lancandoEpisodios;
    private int minutosPorEpisodio;

    public Serie(String nome, int ano){
        super(nome, ano);
    }

    @Override
    public String toString() {
        return "Serie: " + getNome() + " (" + getAnoDeLancamento() + ")";
    }

    public int getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public int getEpisodiosPorTemporada() {
        return episodiosPorTemporada;
    }

    public void setEpisodiosPorTemporada(int episodiosPorTemporada) {
        this.episodiosPorTemporada = episodiosPorTemporada;
    }

    public boolean isLancandoEpisodios() {
        return lancandoEpisodios;
    }

    public void setLancandoEpisodios(boolean lancandoEpisodios) {
        this.lancandoEpisodios = lancandoEpisodios;
    }

    public int getMinutosPorEpisodio() {
        return minutosPorEpisodio;
    }

    public void setMinutosPorEpisodio(int minutosPorEpisodio) {
        this.minutosPorEpisodio = minutosPorEpisodio;
    }

    @Override
    public int getDuracaoEmMinutos() {
        return temporadas * episodiosPorTemporada * minutosPorEpisodio;
    }
}
