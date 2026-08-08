package com.example.jogodoimpostor.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
<<<<<<< HEAD
import android.view.View;
=======
>>>>>>> fc008acf9e8b8109cbc382c2fff5f28d6c58091c
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
<<<<<<< HEAD
import androidx.core.content.ContextCompat;
=======
>>>>>>> fc008acf9e8b8109cbc382c2fff5f28d6c58091c
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

<<<<<<< HEAD
import com.example.jogodoimpostor.R;
import com.example.jogodoimpostor.model.Palavra;
import com.example.jogodoimpostor.model.PalavraInfiltrado;
import com.example.jogodoimpostor.repository.PalavraRepository;
=======
import com.example.jogodoimpostor.model.Palavra;
import com.example.jogodoimpostor.repository.PalavraRepository;
import com.example.jogodoimpostor.R;
>>>>>>> fc008acf9e8b8109cbc382c2fff5f28d6c58091c

import java.util.ArrayList;
import java.util.Random;

public class JogoActivity extends AppCompatActivity {

<<<<<<< HEAD
    private TextView txtJogador;
    private TextView txtCard;
    private TextView txtTitulo;
    private TextView txtInstrucao;
    private TextView txtCategoria;

=======
    private TextView txtJogador, txtCard;
>>>>>>> fc008acf9e8b8109cbc382c2fff5f28d6c58091c
    private Button btnProximo;

    private ArrayList<String> jogadores;
    private ArrayList<String> palavras;

    private int index = 0;
<<<<<<< HEAD

    // Índice do jogador especial:
    // impostor no modo IMPOSTOR
    // infiltrado no modo INFILTRADO
    private int impostorIndex;

    private String categoria;
    private String modo;

=======
    private int impostorIndex;
    private String categoria;
>>>>>>> fc008acf9e8b8109cbc382c2fff5f28d6c58091c
    private boolean viuPalavra = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
<<<<<<< HEAD

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_jogo);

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

        jogadores =
                getIntent().getStringArrayListExtra(
                        "jogadores"
                );

        modo =
                getIntent().getStringExtra(
                        "modo"
                );

        // Caso o modo não seja enviado,
        // usa o modo antigo.
        if (modo == null) {
            modo = "IMPOSTOR";
        }

        // Verifica se existem jogadores.
        if (jogadores == null ||
                jogadores.size() < 4) {

            Toast.makeText(
                    this,
                    "Jogadores insuficientes.",
                    Toast.LENGTH_SHORT
            ).show();

            finish();

            return;
        }

        configurarModo();
=======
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
>>>>>>> fc008acf9e8b8109cbc382c2fff5f28d6c58091c

        gerarPalavras();

        atualizarTela();

<<<<<<< HEAD
        configurarCard();

        configurarBotao();
    }

    private void inicializarComponentes() {

        txtTitulo =
                findViewById(R.id.txtTitulo);

        txtJogador =
                findViewById(R.id.txtJogador);

        txtInstrucao =
                findViewById(R.id.txtInstrucao);

        txtCard =
                findViewById(R.id.txtCard);

        txtCategoria =
                findViewById(R.id.txtCategoria);

        btnProximo =
                findViewById(R.id.btnProximo);
    }

    private void configurarModo() {

        if (modo.equals("INFILTRADO")) {

            txtTitulo.setText(
                    "MODO INFILTRADO"
            );

            txtInstrucao.setText(
                    "Segure o card para descobrir sua palavra"
            );

        } else {

            txtTitulo.setText(
                    "MODO IMPOSTOR"
            );

            txtInstrucao.setText(
                    "Segure o card para descobrir seu papel"
            );
        }
    }

    private void configurarCard() {

        txtCard.setOnTouchListener(
                (v, event) -> {

                    switch (event.getAction()) {

                        case MotionEvent.ACTION_DOWN:

                            revelarPalavra();

                            return true;

                        case MotionEvent.ACTION_UP:

                        case MotionEvent.ACTION_CANCEL:

                            esconderPalavra();

                            return true;
                    }

                    return true;
                }
        );
    }

    private void revelarPalavra() {

        viuPalavra = true;

        txtCard.setBackgroundResource(
                R.drawable.bg_card_revealed
        );

        txtCard.setScaleX(1.04f);
        txtCard.setScaleY(1.04f);

        if (modo.equals("INFILTRADO")) {

            revelarInfiltrado();

        } else {

            revelarImpostor();
        }
    }

    private void revelarImpostor() {

        if (index == impostorIndex) {

            txtCard.setText(
                    "IMPOSTOR"
            );

            txtCard.setTextColor(
                    ContextCompat.getColor(
                            this,
                            R.color.red_accent
                    )
            );

        } else {

            txtCard.setText(
                    palavras.get(index)
            );

            txtCard.setTextColor(
                    ContextCompat.getColor(
                            this,
                            R.color.black_dark
                    )
            );
        }

        mostrarCategoria();
    }

    private void revelarInfiltrado() {

        // No modo infiltrado, ninguém vê
        // "INFILTRADO" no próprio cartão.
        //
        // O jogador especial simplesmente
        // recebe a palavra diferente.

        txtCard.setText(
                palavras.get(index)
        );

        txtCard.setTextColor(
                ContextCompat.getColor(
                        this,
                        R.color.black_dark
                )
        );

        mostrarCategoria();
    }

    private void mostrarCategoria() {

        txtCategoria.setVisibility(
                View.VISIBLE
        );

        txtCategoria.setText(
                "Categoria: " + categoria
        );
    }

    private void esconderPalavra() {

        txtCard.setText(
                "SEGURE PARA VER"
        );

        txtCard.setBackgroundResource(
                R.drawable.bg_card_hidden
        );

        txtCard.setTextColor(
                ContextCompat.getColor(
                        this,
                        R.color.black_dark
                )
        );

        txtCard.setScaleX(1f);
        txtCard.setScaleY(1f);
    }

    private void atualizarTela() {

        if (jogadores == null ||
                jogadores.isEmpty()) {

            return;
        }

        if (index >= jogadores.size()) {

            return;
        }

        txtJogador.setText(
                "Jogador: " +
                        jogadores.get(index)
        );

        txtCard.setText(
                "SEGURE PARA VER"
        );

        txtCategoria.setVisibility(
                View.GONE
        );

        txtCard.setBackgroundResource(
                R.drawable.bg_card_hidden
        );

        txtCard.setTextColor(
                ContextCompat.getColor(
                        this,
                        R.color.black_dark
                )
        );

        txtCard.setScaleX(1f);
        txtCard.setScaleY(1f);
    }

    private void configurarBotao() {

        btnProximo.setOnClickListener(
                v -> {

                    if (!viuPalavra) {

                        Toast.makeText(
                                this,
                                "Segure para ver sua palavra primeiro!",
                                Toast.LENGTH_SHORT
                        ).show();

                        return;
                    }

                    viuPalavra = false;

                    index++;

                    if (index < jogadores.size()) {

                        atualizarTela();

                    } else {

                        abrirResultado();
                    }
                }
        );
    }

    private void abrirResultado() {

        Intent intent =
                new Intent(
                        JogoActivity.this,
                        ResultadoActivity.class
                );

        intent.putStringArrayListExtra(
                "jogadores",
                jogadores
        );

        intent.putExtra(
                "impostor",
                impostorIndex
        );

        intent.putExtra(
                "modo",
                modo
        );

        startActivity(intent);

        finish();
    }

    private void gerarPalavras() {

        palavras =
                new ArrayList<>();

        PalavraRepository repo =
                new PalavraRepository();

        // Sorteia o jogador especial.
        impostorIndex =
                new Random().nextInt(
                        jogadores.size()
                );

        if (modo.equals("IMPOSTOR")) {

            gerarModoImpostor(repo);

        } else {

            gerarModoInfiltrado(repo);
        }
    }

    private void gerarModoImpostor(
            PalavraRepository repo
    ) {

        Palavra palavra =
                repo.pegarPalavraAleatoria(
                        this
                );

        if (palavra == null) {

            Toast.makeText(
                    this,
                    "Não foi possível carregar as palavras.",
                    Toast.LENGTH_LONG
            ).show();

            finish();

            return;
        }

        categoria =
                palavra.getCategoria();

        String palavraSecreta =
                palavra.getPalavra();

        for (int i = 0;
             i < jogadores.size();
             i++) {

            if (i == impostorIndex) {

                palavras.add(
                        "IMPOSTOR"
                );

            } else {

                palavras.add(
                        palavraSecreta
                );
=======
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
>>>>>>> fc008acf9e8b8109cbc382c2fff5f28d6c58091c
            }
        }
    }

<<<<<<< HEAD
    private void gerarModoInfiltrado(
            PalavraRepository repo
    ) {

        PalavraInfiltrado palavra = repo.pegarPalavraInfiltradoAleatoria(this);

        if (palavra == null) {

            Toast.makeText(
                    this,
                    "Não foi possível carregar as palavras do infiltrado.",
                    Toast.LENGTH_LONG
            ).show();

            finish();

            return;
        }

        // Como o JSON atual possui somente
        // palavra civil + palavra infiltrado,
        // usamos essa identificação por enquanto.
        categoria = "Palavras semelhantes";

        String palavraCivil = palavra.getPalavraCivil();

        String palavraInfiltrado =
                palavra.getPalavraInfiltrado();

        for (int i = 0;
             i < jogadores.size();
             i++) {

            if (i == impostorIndex) {

                palavras.add(
                        palavraInfiltrado
                );

            } else {

                palavras.add(
                        palavraCivil
                );
            }
        }
    }
=======
>>>>>>> fc008acf9e8b8109cbc382c2fff5f28d6c58091c
}