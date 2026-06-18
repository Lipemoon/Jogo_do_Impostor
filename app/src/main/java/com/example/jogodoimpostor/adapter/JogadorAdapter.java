package com.example.jogodoimpostor.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.TextView;

import com.example.jogodoimpostor.R;

import java.util.ArrayList;

public class JogadorAdapter extends ArrayAdapter<String> {

    Context context;
    ArrayList<String> jogadores;

    public JogadorAdapter(Context context, ArrayList<String> jogadores) {
        super(context, 0, jogadores);
        this.context = context;
        this.jogadores = jogadores;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_jogador, parent, false);
        }

        TextView txtNome = convertView.findViewById(R.id.txtNome);
        ImageButton btnExcluir = convertView.findViewById(R.id.btnExcluir);

        String nome = jogadores.get(position);
        txtNome.setText(nome);

        btnExcluir.setOnClickListener(v -> {
            jogadores.remove(position);
            notifyDataSetChanged();
        });

        return convertView;
    }
}
