package com.example.jogodoimpostor.activity;

import android.content.Intent;
import android.os.Bundle;
<<<<<<< HEAD
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
=======
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
>>>>>>> fc008acf9e8b8109cbc382c2fff5f28d6c58091c
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.jogodoimpostor.R;

import java.util.ArrayList;
import java.util.Random;

public class ResultadoActivity extends AppCompatActivity {

<<<<<<< HEAD
    private TextView txtTitulo;
    private TextView txtQuemComeca;
    private TextView txtResultado;
    private TextView txtEliminacao;

    private Button btnEscolherEliminacao;
    private Button btnRevelar;
    private Button btnJogarNovamente;

    // Lista original de jogadores
    private ArrayList<String> jogadores;

    // Jogadores que ainda estão na partida
    private ArrayList<String> jogadoresAtivos;

    // Índice original do infiltrado/impostor
    private int impostorIndex;

    private String modo;

    // Índice do jogador escolhido dentro da lista ativa
    private int eliminadoIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_resultado);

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

        impostorIndex =
                getIntent().getIntExtra(
                        "impostor",
                        -1
                );

        modo =
                getIntent().getStringExtra(
                        "modo"
                );

        if (modo == null) {
            modo = "IMPOSTOR";
        }

        if (jogadores == null ||
                jogadores.isEmpty()) {

            finish();
            return;
        }

        // No início, todos estão vivos.
        jogadoresAtivos =
                new ArrayList<>(jogadores);

        configurarTela();

        configurarBotoes();

        sortearQuemComeca();
    }

    private void inicializarComponentes() {

        txtTitulo =
                findViewById(R.id.txtTitulo);

        txtQuemComeca =
                findViewById(R.id.txtQuemComeca);

        txtResultado =
                findViewById(R.id.txtResultado);

        txtEliminacao =
                findViewById(R.id.txtEliminacao);

        btnEscolherEliminacao =
                findViewById(
                        R.id.btnEscolherEliminacao
                );

        btnRevelar =
                findViewById(R.id.btnRevelar);

        btnJogarNovamente =
                findViewById(
                        R.id.btnJogarNovamente
                );
    }

    private void configurarTela() {

        txtTitulo.setText("FASE FINAL");

        if (modo.equals("INFILTRADO")) {

            btnEscolherEliminacao.setVisibility(
                    View.VISIBLE
            );

            txtEliminacao.setVisibility(
                    View.VISIBLE
            );

            btnRevelar.setVisibility(
                    View.GONE
            );

            txtResultado.setText(
                    "Escolha quem será eliminado."
            );

        } else {

            btnEscolherEliminacao.setVisibility(
                    View.GONE
            );

            txtEliminacao.setVisibility(
                    View.GONE
            );

            btnRevelar.setVisibility(
                    View.VISIBLE
            );

            btnRevelar.setText(
                    "REVELAR IMPOSTOR"
            );
        }
    }

    private void sortearQuemComeca() {

        int primeiro =
                new Random().nextInt(
                        jogadoresAtivos.size()
                );

        txtQuemComeca.setText(
                "Quem começa:\n\n" +
                        jogadoresAtivos.get(primeiro)
        );
    }

    private void configurarBotoes() {

        btnEscolherEliminacao.setOnClickListener(
                v -> abrirEscolhaEliminacao()
        );

        btnRevelar.setOnClickListener(
                v -> revelarImpostor()
        );

        btnJogarNovamente.setOnClickListener(
                v -> jogarNovamente()
        );
    }

    private void abrirEscolhaEliminacao() {

        String[] opcoes =
                new String[
                        jogadoresAtivos.size() + 1
                        ];

        opcoes[0] = "Ninguém";

        for (int i = 0;
             i < jogadoresAtivos.size();
             i++) {

            opcoes[i + 1] =
                    jogadoresAtivos.get(i);
        }

        new AlertDialog.Builder(this)

                .setTitle(
                        "Quem será eliminado?"
                )

                .setSingleChoiceItems(
                        opcoes,
                        eliminadoIndex == -1
                                ? 0
                                : eliminadoIndex + 1,

                        (dialog, which) -> {

                            if (which == 0) {

                                eliminadoIndex = -1;

                                txtEliminacao.setText(
                                        "Eliminação: Ninguém"
                                );

                                dialog.dismiss();

                                return;
                            }

                            eliminadoIndex =
                                    which - 1;

                            String nome =
                                    jogadoresAtivos.get(
                                            eliminadoIndex
                                    );

                            txtEliminacao.setText(
                                    "Eliminado: " +
                                            nome
                            );

                            dialog.dismiss();

                            processarEliminacao();
                        }
                )

                .show();
    }

    private void processarEliminacao() {

        // Ninguém foi eliminado
        if (eliminadoIndex == -1) {
            txtResultado.setText("NINGUÉM FOI ELIMINADO.\n\n" + "A rodada continua.");
            return;
        }

        String jogadorEliminado = jogadoresAtivos.get(eliminadoIndex);

        // Verifica se o jogador eliminado
        // é o infiltrado.
        boolean eraInfiltrado = jogadorEliminado.equals(jogadores.get(impostorIndex));

        if (eraInfiltrado) {

            // NÃO mostramos quem era o infiltrado.
            txtResultado.setText(
                    jogadorEliminado +
                            " foi eliminado.\n\n" +
                            "ERA O INFILTRADO!\n\n" +
                            "OS CIVIS VENCERAM!"
            );

            btnEscolherEliminacao.setVisibility(View.GONE);

            return;
        }

        // Era civil.
        jogadoresAtivos.remove(eliminadoIndex);

        txtResultado.setText(jogadorEliminado + " foi eliminado.\n\n" +
                "NÃO ERA O INFILTRADO."
        );

        eliminadoIndex = -1;

        // Agora verifica se sobraram
        // somente 2 jogadores.
        if (jogadoresAtivos.size() <= 2) {
            verificarVitoriaInfiltrado();
        } else {
            // Ainda existem jogadores suficientes.
            txtResultado.append("\n\nA rodada continua!");
        }
    }

    private void verificarVitoriaInfiltrado() {

        boolean infiltradoVivo = false;

        for (String jogador : jogadoresAtivos) {

            if (jogador.equals(jogadores.get(impostorIndex))) {
                infiltradoVivo = true;
                break;
            }
        }

        if (jogadoresAtivos.size() == 2 && infiltradoVivo) {

            txtResultado.setText("O INFILTRADO VENCEU!");

            btnEscolherEliminacao.setVisibility(View.GONE);

        } else if (!infiltradoVivo) {

            txtResultado.setText("O INFILTRADO FOI ELIMINADO!\n\n" + "OS CIVIS VENCERAM!");

            btnEscolherEliminacao.setVisibility(View.GONE);
        }
    }

    private void revelarImpostor() {

        if (impostorIndex < 0 || impostorIndex >= jogadores.size()) {

            txtResultado.setText(
                    "Não foi possível encontrar o impostor."
            );

            return;
        }

        String nomeImpostor = jogadores.get(impostorIndex);

        txtResultado.setText("O IMPOSTOR ERA:\n\n" + nomeImpostor);
    }

    private void jogarNovamente() {

        Intent intent = new Intent(ResultadoActivity.this, JogoActivity.class);

        intent.putStringArrayListExtra(
                "jogadores",
                jogadores
        );

        intent.putExtra("modo", modo);

        startActivity(intent);

        finish();
=======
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
>>>>>>> fc008acf9e8b8109cbc382c2fff5f28d6c58091c
    }
}