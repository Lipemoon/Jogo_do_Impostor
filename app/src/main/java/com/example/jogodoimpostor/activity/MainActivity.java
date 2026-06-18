package com.example.jogodoimpostor.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.jogodoimpostor.R;
import com.example.jogodoimpostor.adapter.JogadorAdapter;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText inputNome;
    private Button btnAdicionar, btnIniciar;
    private ListView listaJogadores;

    private ArrayList<String> jogadores;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        inputNome = findViewById(R.id.inputNome);
        btnAdicionar = findViewById(R.id.btnAdicionar);
        btnIniciar = findViewById(R.id.btnIniciar);
        listaJogadores = findViewById(R.id.listaJogadores);

        jogadores = new ArrayList<>();
        adapter = new JogadorAdapter(this, jogadores);
        listaJogadores.setAdapter(adapter);

        btnAdicionar.setOnClickListener(v -> {
            String nome = inputNome.getText().toString().trim();

            if (!nome.isEmpty()) {
                jogadores.add(nome);
                adapter.notifyDataSetChanged();
                inputNome.setText("");
            } else {
                Toast.makeText(this, "Digite um nome", Toast.LENGTH_SHORT).show();
            }
        });

        btnIniciar.setOnClickListener(v -> {
            if (jogadores.size() < 4) {
                Toast.makeText(this, "Precisa de pelo menos 4 jogadores", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(MainActivity.this, JogoActivity.class);
            intent.putStringArrayListExtra("jogadores", jogadores);
            startActivity(intent);
        });
    }

}