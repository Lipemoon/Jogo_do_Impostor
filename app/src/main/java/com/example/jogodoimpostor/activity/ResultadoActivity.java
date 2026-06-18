package com.example.jogodoimpostor.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.jogodoimpostor.R;

import java.util.ArrayList;
import java.util.Random;

public class ResultadoActivity extends AppCompatActivity {

    private TextView txtQuemComeca, txtResultado;
    private Button btnRevelar, btnJogarNovamente;

    private ArrayList<String> jogadores;
    private int impostorIndex;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_resultado);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtQuemComeca = findViewById(R.id.txtQuemComeca);
        txtResultado = findViewById(R.id.txtResultado);
        btnRevelar = findViewById(R.id.btnRevelar);
        btnJogarNovamente = findViewById(R.id.btnJogarNovamente);

        jogadores = getIntent().getStringArrayListExtra("jogadores");
        impostorIndex = getIntent().getIntExtra("impostor", -1);

        int primeiro = new Random().nextInt(jogadores.size());
        txtQuemComeca.setText("Quem começa: " + jogadores.get(primeiro));

        btnRevelar.setOnClickListener(v -> {
            String nomeImpostor = jogadores.get(impostorIndex);
            txtResultado.setText("O IMPOSTOR ERA: " + nomeImpostor);
        });

        btnJogarNovamente.setOnClickListener(v -> {
            Intent intent = new Intent(ResultadoActivity.this, JogoActivity.class);
            intent.putStringArrayListExtra("jogadores", jogadores);
            startActivity(intent);
            finish();
        });
    }
}