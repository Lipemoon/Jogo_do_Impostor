package com.example.jogodoimpostor.repository;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.jogodoimpostor.R;
import com.example.jogodoimpostor.model.Palavra;
<<<<<<< HEAD
import com.example.jogodoimpostor.model.PalavraInfiltrado;
=======
>>>>>>> fc008acf9e8b8109cbc382c2fff5f28d6c58091c

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class PalavraRepository {
<<<<<<< HEAD

    // =========================
    // MODO IMPOSTOR
    // =========================

    public List<Palavra> carregarPalavras(Context context) {

        List<Palavra> lista = new ArrayList<>();

        try {

            InputStream is =
                    context.getResources()
                            .openRawResource(R.raw.palavras);

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(is)
                    );

            StringBuilder json =
                    new StringBuilder();

            String linha;

=======
    public List<Palavra> carregarPalavras(Context context) {
        List<Palavra> lista = new ArrayList<>();

        try {
            InputStream is = context.getResources().openRawResource(R.raw.palavras);
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
            StringBuilder json = new StringBuilder();

            String linha;
>>>>>>> fc008acf9e8b8109cbc382c2fff5f28d6c58091c
            while ((linha = reader.readLine()) != null) {
                json.append(linha);
            }

<<<<<<< HEAD
            JSONArray array =
                    new JSONArray(json.toString());

            for (int i = 0; i < array.length(); i++) {

                JSONObject obj =
                        array.getJSONObject(i);

                int id =
                        obj.getInt("id");

                String palavra =
                        obj.getString("palavra");

                String categoria =
                        obj.getString("categoria");

                lista.add(
                        new Palavra(
                                id,
                                palavra,
                                categoria
                        )
                );
            }

=======
            JSONArray array = new JSONArray(json.toString());

            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);

                int id = obj.getInt("id");
                String palavra = obj.getString("palavra");
                String categoria = obj.getString("categoria");

                Palavra palavraNova = new Palavra(id, palavra, categoria);
                lista.add(palavraNova);
            }
>>>>>>> fc008acf9e8b8109cbc382c2fff5f28d6c58091c
        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
<<<<<<< HEAD

    public Palavra pegarPalavraAleatoria(Context context) {

        List<Palavra> todas =
                carregarPalavras(context);

        if (todas.isEmpty()) {
            return null;
        }

        return todas.get(
                new Random().nextInt(
                        todas.size()
                )
        );
    }

    // =========================
    // MODO INFILTRADO
    // =========================

    public List<PalavraInfiltrado> carregarPalavrasInfiltrado(Context context) {

        List<PalavraInfiltrado> lista =
                new ArrayList<>();

        try {

            InputStream is =
                    context.getResources()
                            .openRawResource(
                                    R.raw.palavras_infiltrado
                            );

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(is)
                    );

            StringBuilder json =
                    new StringBuilder();

            String linha;

            while ((linha = reader.readLine()) != null) {
                json.append(linha);
            }

            JSONArray array =
                    new JSONArray(json.toString());

            for (int i = 0; i < array.length(); i++) {

                JSONObject obj =
                        array.getJSONObject(i);

                int id =
                        obj.getInt("id");

                String civil =
                        obj.getString("palavra_civil");

                String infiltrado =
                        obj.getString("palavra_infiltrado");

                lista.add(
                        new PalavraInfiltrado(
                                id,
                                civil,
                                infiltrado
                        )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public PalavraInfiltrado pegarPalavraInfiltradoAleatoria(Context context) {

        List<PalavraInfiltrado> todas = carregarPalavrasInfiltrado(context);

        Set<String> usados =
                getIdsInfiltradoUsados(context);

        List<PalavraInfiltrado> disponiveis =
                new ArrayList<>();

        for (PalavraInfiltrado p : todas) {

            if (!usados.contains(
                    String.valueOf(p.getId())
            )) {

=======
    public Set<String> getIdsUsados(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("jogo", Context.MODE_PRIVATE);
        return prefs.getStringSet("ids_usados", new HashSet<>());
    }

    public void salvarIdUsado(Context context, int id) {
        SharedPreferences prefs = context.getSharedPreferences("jogo", Context.MODE_PRIVATE);

        Set<String> ids = new HashSet<>(getIdsUsados(context));
        ids.add(String.valueOf(id));

        prefs.edit().putStringSet("ids_usados", ids).apply();
    }

    public Palavra pegarPalavraAleatoria(Context context) {
        List<Palavra> todas = carregarPalavras(context);
        Set<String> usados = getIdsUsados(context);

        List<Palavra> disponiveis = new ArrayList<>();

        for (Palavra p : todas) {
            if (!usados.contains(String.valueOf(p.getId()))) {
>>>>>>> fc008acf9e8b8109cbc382c2fff5f28d6c58091c
                disponiveis.add(p);
            }
        }

<<<<<<< HEAD
        // Se todas já foram utilizadas,
        // começa novamente o ciclo.
        if (disponiveis.isEmpty()) {

            context.getSharedPreferences(
                            "jogo",
                            Context.MODE_PRIVATE
                    )
                    .edit()
                    .remove("ids_infiltrado_usados")
                    .apply();

            return pegarPalavraInfiltradoAleatoria(
                    context
            );
        }

        PalavraInfiltrado escolhida =
                disponiveis.get(
                        new Random().nextInt(
                                disponiveis.size()
                        )
                );

        salvarIdInfiltradoUsado(
                context,
                escolhida.getId()
        );

        return escolhida;
    }
    public Set<String> getIdsInfiltradoUsados(Context context) {

        SharedPreferences prefs =
                context.getSharedPreferences(
                        "jogo",
                        Context.MODE_PRIVATE
                );

        return prefs.getStringSet(
                "ids_infiltrado_usados",
                new HashSet<>()
        );
    }

    public void salvarIdInfiltradoUsado(
            Context context,
            int id
    ) {

        SharedPreferences prefs =
                context.getSharedPreferences(
                        "jogo",
                        Context.MODE_PRIVATE
                );

        Set<String> ids =
                new HashSet<>(
                        getIdsInfiltradoUsados(context)
                );

        ids.add(
                String.valueOf(id)
        );

        prefs.edit()
                .putStringSet(
                        "ids_infiltrado_usados",
                        ids
                )
                .apply();
    }

}
=======
        if (disponiveis.isEmpty()) {
            context.getSharedPreferences("jogo", Context.MODE_PRIVATE)
                    .edit().remove("ids_usados").apply();

            return pegarPalavraAleatoria(context);
        }

        Palavra escolhida = disponiveis.get(new Random().nextInt(disponiveis.size()));

        salvarIdUsado(context, escolhida.getId());

        return escolhida;
    }
}
>>>>>>> fc008acf9e8b8109cbc382c2fff5f28d6c58091c
