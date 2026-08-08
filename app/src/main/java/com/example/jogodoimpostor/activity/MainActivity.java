package com.example.jogodoimpostor.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
<<<<<<< HEAD
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
=======
>>>>>>> fc008acf9e8b8109cbc382c2fff5f28d6c58091c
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
<<<<<<< HEAD

    private Button btnAdicionar;
    private Button btnIniciar;

    private ListView listaJogadores;

    private RadioGroup radioModo;

    private RadioButton radioImpostor;
    private RadioButton radioInfiltrado;

    private TextView txtQuantidade;

    private ArrayList<String> jogadores;

=======
    private Button btnAdicionar, btnIniciar;
    private ListView listaJogadores;

    private ArrayList<String> jogadores;
>>>>>>> fc008acf9e8b8109cbc382c2fff5f28d6c58091c
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
<<<<<<< HEAD

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (v, insets) -> {

                    Insets systemBars =
                            insets.getInsets(
                                    WindowInsetsCompat.Type.systemBars()
                            );

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                }
        );

        inicializarComponentes();

        configurarLista();

        configurarBotoes();

    }

    private void inicializarComponentes() {

        inputNome = findViewById(R.id.inputNome);

        btnAdicionar = findViewById(R.id.btnAdicionar);

        btnIniciar = findViewById(R.id.btnIniciar);

        listaJogadores = findViewById(R.id.listaJogadores);

        radioModo = findViewById(R.id.radioModo);

        radioImpostor = findViewById(R.id.radioImpostor);

        radioInfiltrado = findViewById(R.id.radioInfiltrado);

        txtQuantidade = findViewById(R.id.txtQuantidade);

    }

    private void configurarLista() {

        jogadores = new ArrayList<>();

        adapter = new JogadorAdapter(
                this,
                jogadores
        );

        listaJogadores.setAdapter(adapter);

        atualizarQuantidade();
    }

    private void configurarBotoes() {

        btnAdicionar.setOnClickListener(v -> {

            adicionarJogador();

        });

        btnIniciar.setOnClickListener(v -> {

            iniciarJogo();

        });

    }

    private void adicionarJogador() {

        String nome =
                inputNome
                        .getText()
                        .toString()
                        .trim();

        if (nome.isEmpty()) {

            Toast.makeText(
                    this,
                    "Digite um nome",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        if (jogadores.contains(nome)) {

            Toast.makeText(
                    this,
                    "Esse jogador já foi adicionado",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        jogadores.add(nome);

        adapter.notifyDataSetChanged();

        inputNome.setText("");

        atualizarQuantidade();

    }

    private void atualizarQuantidade() {

        txtQuantidade.setText(
                "Jogadores adicionados: " + jogadores.size()
        );

    }

    private void iniciarJogo() {

        if (jogadores.size() < 4) {

            Toast.makeText(
                    this,
                    "Precisa de pelo menos 4 jogadores",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        int modoSelecionado =
                radioModo.getCheckedRadioButtonId();

        if (modoSelecionado == -1) {

            Toast.makeText(
                    this,
                    "Escolha um modo de jogo",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        String modo;

        if (modoSelecionado == R.id.radioImpostor) {

            modo = "IMPOSTOR";

        } else {

            modo = "INFILTRADO";

        }

        Intent intent =
                new Intent(
                        MainActivity.this,
                        JogoActivity.class
                );

        intent.putStringArrayListExtra(
                "jogadores",
                jogadores
        );

        intent.putExtra(
                "modo",
                modo
        );

        startActivity(intent);

=======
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
>>>>>>> fc008acf9e8b8109cbc382c2fff5f28d6c58091c
    }

}