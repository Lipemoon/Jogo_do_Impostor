package com.example.jogodoimpostor.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.jogodoimpostor.model.Palavra;
import com.example.jogodoimpostor.repository.PalavraRepository;
import com.example.jogodoimpostor.R;

import java.util.ArrayList;
import java.util.Random;

public class JogoActivity extends AppCompatActivity {

    private TextView txtJogador, txtCard;
    private Button btnProximo;

    private ArrayList<String> jogadores;
    private ArrayList<String> palavras;

    private int index = 0;
    private int impostorIndex;
    private String categoria;
    private boolean viuPalavra = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_jogo);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        index = 0;
        txtJogador = findViewById(R.id.txtJogador);
        txtCard = findViewById(R.id.txtCard);
        btnProximo = findViewById(R.id.btnProximo);


        jogadores = getIntent().getStringArrayListExtra("jogadores");

        gerarPalavras();

        atualizarTela();

        txtCard.setOnTouchListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_DOWN) {

                if (index == impostorIndex) {
                    viuPalavra = true;
                    txtCard.setText("IMPOSTOR" + "\n\nCategoria: " + categoria);
                    txtCard.setTextColor(getResources().getColor(android.R.color.holo_red_light));
                    txtCard.setBackgroundColor(getResources().getColor(android.R.color.white));
                } else {
                    viuPalavra = true;
                    txtCard.setText(palavras.get(index) + "\n\nCategoria: " + categoria);
                    txtCard.setBackgroundColor(getResources().getColor(android.R.color.white));
                    txtCard.setTextColor(getResources().getColor(android.R.color.black));
                }

                txtCard.setScaleX(1.1f);
                txtCard.setScaleY(1.1f);

                return true;

            } else if (event.getAction() == MotionEvent.ACTION_UP) {

                txtCard.setText("SEGURE PARA VER");
                txtCard.setBackgroundColor(getResources().getColor(android.R.color.darker_gray));
                txtCard.setTextColor(getResources().getColor(android.R.color.black));
                txtCard.setScaleX(1f);
                txtCard.setScaleY(1f);

                return true;
            }
            return false;
        });

        btnProximo.setOnClickListener(v -> {
            if (!viuPalavra) {
                Toast.makeText(this, "Segure para ver sua palavra primeiro!", Toast.LENGTH_SHORT).show();
                return;
            }
            viuPalavra = false;
            index++;

            if (index < jogadores.size()) {
                atualizarTela();
            } else {
                Intent intent = new Intent(JogoActivity.this, ResultadoActivity.class);
                intent.putStringArrayListExtra("jogadores", jogadores);
                intent.putExtra("impostor", impostorIndex);
                startActivity(intent);
                finish();
            }
        });
    }
    private void atualizarTela() {
        if (jogadores == null || jogadores.isEmpty()) return;

        if (index >= jogadores.size()) return;

        txtJogador.setText("Jogador: " + jogadores.get(index));
        txtCard.setText("SEGURE PARA VER");
    }

    private void gerarPalavras() {
        palavras = new ArrayList<>();
        PalavraRepository repo = new PalavraRepository();
        Palavra palavra = repo.pegarPalavraAleatoria(this);

        String palavraSecreta = palavra.getPalavra();
        categoria = palavra.getCategoria();

        impostorIndex = new Random().nextInt(jogadores.size());

        for (int i = 0; i < jogadores.size(); i++) {
            if (i == impostorIndex) {
                palavras.add("IMPOSTOR");
            } else {
                palavras.add(palavraSecreta);
            }
        }
    }

}