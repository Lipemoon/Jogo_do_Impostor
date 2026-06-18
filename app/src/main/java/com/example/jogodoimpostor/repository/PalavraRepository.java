package com.example.jogodoimpostor.repository;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.jogodoimpostor.R;
import com.example.jogodoimpostor.model.Palavra;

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
    public List<Palavra> carregarPalavras(Context context) {
        List<Palavra> lista = new ArrayList<>();

        try {
            InputStream is = context.getResources().openRawResource(R.raw.palavras);
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
            StringBuilder json = new StringBuilder();

            String linha;
            while ((linha = reader.readLine()) != null) {
                json.append(linha);
            }

            JSONArray array = new JSONArray(json.toString());

            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);

                int id = obj.getInt("id");
                String palavra = obj.getString("palavra");
                String categoria = obj.getString("categoria");

                Palavra palavraNova = new Palavra(id, palavra, categoria);
                lista.add(palavraNova);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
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
                disponiveis.add(p);
            }
        }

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
