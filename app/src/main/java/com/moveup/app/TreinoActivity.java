
package com.moveup.app;

import android.os.Bundle;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class TreinoActivity extends AppCompatActivity {

    private ArrayList<Exercicio> exercicios;

    private LinearLayout listaExercicios;
    private TextView txtProgresso;
    private ProgressBar barraProgresso;
    private Button btnFinalizarTreino;
    private Button btnVoltarHome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_treino);

        listaExercicios = findViewById(R.id.listaExercicios);
        txtProgresso = findViewById(R.id.txtProgresso);
        barraProgresso = findViewById(R.id.barraProgresso);

        btnFinalizarTreino = findViewById(R.id.btnFinalizarTreino);
        btnVoltarHome = findViewById(R.id.btnVoltarHome);

        exercicios = new ArrayList<>();

        exercicios.add(new Exercicio("Flexão de braço", 3, "10 repetições"));
        exercicios.add(new Exercicio("Agachamento", 3, "15 repetições"));
        exercicios.add(new Exercicio("Abdominal", 3, "15 repetições"));
        exercicios.add(new Exercicio("Polichinelo", 3, "20 repetições"));
        exercicios.add(new Exercicio("Prancha", 3, "30 segundos"));

        barraProgresso.setMax(exercicios.size());

        exibirExercicios();
        atualizarProgresso();

        btnFinalizarTreino.setOnClickListener(v -> {

            if (contarConcluidos() < exercicios.size()) {
                Toast.makeText(this,
                        "Conclua todos os exercícios primeiro!",
                        Toast.LENGTH_SHORT).show();
                return;
            }


            GerenciadorProgresso progresso =
                    new GerenciadorProgresso(this);

            progresso.registrarTreino();

            Toast.makeText(this,
                    "Parabéns! Treino concluído!",
                    Toast.LENGTH_LONG).show();

            finish();

        });

        btnVoltarHome.setOnClickListener(v -> {
            finish();
        });
    }

    private void exibirExercicios() {

        for (Exercicio exercicio : exercicios) {

            CheckBox checkBox = new CheckBox(this);

            checkBox.setText(
                    exercicio.getNome() + "\n"
                            + exercicio.getSeries() + " séries de "
                            + exercicio.getRepeticoes()
            );

            checkBox.setTextColor(Color.WHITE);
            checkBox.setTextSize(16);

            checkBox.setButtonTintList(
                    ColorStateList.valueOf(
                            Color.parseColor("#4ADE80")
                    )
            );

            checkBox.setBackgroundColor(
                    Color.parseColor("#202820")
            );

            checkBox.setPadding(
                    dp(16), dp(16), dp(16), dp(16)
            );

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );

            params.setMargins(0, 0, 0, dp(12));

            checkBox.setLayoutParams(params);

            checkBox.setOnCheckedChangeListener(
                    (buttonView, isChecked) -> {

                        exercicio.setConcluido(isChecked);
                        atualizarProgresso();
                    }
            );

            listaExercicios.addView(checkBox);
        }
    }

    private int contarConcluidos() {

        int total = 0;

        for (Exercicio exercicio : exercicios) {

            if (exercicio.isConcluido()) {
                total++;
            }
        }

        return total;
    }

    private void atualizarProgresso() {

        int concluidos = contarConcluidos();

        txtProgresso.setText(
                concluidos + " de "
                        + exercicios.size()
                        + " exercícios concluídos"
        );

        barraProgresso.setProgress(concluidos);
    }

    private int dp(int valor) {
        return Math.round(
                valor * getResources()
                        .getDisplayMetrics().density
        );
    }
}
