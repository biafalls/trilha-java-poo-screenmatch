package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.modelos.Filme;
import br.com.alura.screenmatch.modelos.Serie;
import br.com.alura.screenmatch.modelos.Titulo;

import java.util.ArrayList;
import java.util.Collections;

public class PrincipalComListas {
    public static void main(String[] args) {
        Filme filme1 = new Filme("O Auto da Compadecida", 2000);
        filme1.avalia(10);

        Filme filme2 = new Filme("O Agente Secreto", 2025);
        filme2.avalia(8.5);

        Filme filme3 = new Filme("Dirty Dance", 1987);
        filme3.avalia(9);

        Serie serie1 = new Serie("La Casa de Papel", 2017);
        serie1.avalia(8);

        ArrayList<Titulo> favoritos = new ArrayList<>();
        favoritos.add(filme1);
        favoritos.add(filme2);
        favoritos.add(filme3);
        favoritos.add(serie1);

        for (Titulo item : favoritos) {
            System.out.println(item.getNome());
            if (item instanceof Filme filme) {
                System.out.println(filme.getClassificacao());
            }
        }

        Collections.sort(favoritos);
        System.out.println(favoritos);
    }
}
