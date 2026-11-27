
package com.moveup.app;

import android.os.Bundle;
import android.graphics.Color;
import android.widget.Button;
import android.widget.TextView;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class PerfilActivity extends AppCompatActivity {

    private TextView txtNomePerfil;
    private TextView txtEmailPerfil;
    private TextView txtNivelPerfil;
    private TextView txtStreakPerfil;
    private TextView txtTreinosPerfil;
    private TextView txtRecordePerfil;

    private LinearLayout listaConquistas;
    private Button btnVoltarPerfil;

    private GerenciadorProgresso progresso;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil);

        txtNomePerfil = findViewById(R.id.txtNomePerfil);
        txtEmailPerfil = findViewById(R.id.txtEmailPerfil);
        txtNivelPerfil = findViewById(R.id.txtNivelPerfil);

        txtStreakPerfil = findViewById(R.id.txtStreakPerfil);
        txtTreinosPerfil = findViewById(R.id.txtTreinosPerfil);
        txtRecordePerfil = findViewById(R.id.txtRecordePerfil);

        listaConquistas = findViewById(R.id.listaConquistas);
        btnVoltarPerfil = findViewById(R.id.btnVoltarPerfil);

        progresso = new GerenciadorProgresso(this);

        String email = getIntent().getStringExtra("email");

        if (email == null || email.isEmpty()) {
            email = "Atleta MoveUp";
        }

        txtNomePerfil.setText("Atleta MoveUp");
        txtEmailPerfil.setText(email);

        txtNivelPerfil.setText(
                "Nível: " + progresso.getRecompensa()
        );

        txtStreakPerfil.setText(
                "🔥 Streak atual: "
                        + progresso.getStreak() + " dia(s)"
        );

        txtTreinosPerfil.setText(
                "🏆 Treinos concluídos: "
                        + progresso.getTotalTreinos()
        );

        txtRecordePerfil.setText(
                "🥇 Recorde: "
                        + progresso.getRecorde() + " dia(s)"
        );

        exibirConquistas();

        btnVoltarPerfil.setOnClickListener(v -> {
            finish();
        });
    }

    private void exibirConquistas() {

        int recorde = progresso.getRecorde();

        adicionarConquista(
                "🌱 Iniciante",
                "Nível inicial",
                true
        );

        adicionarConquista(
                "🥉 Primeiros passos",
                "3 dias consecutivos",
                recorde >= 3
        );

        adicionarConquista(
                "🥈 Uma semana de evolução",
                "7 dias consecutivos",
                recorde >= 7
        );

        adicionarConquista(
                "🥇 Atleta dedicado",
                "15 dias consecutivos",
                recorde >= 15
        );

        adicionarConquista(
                "🏆 Lenda MoveUp",
                "30 dias consecutivos",
                recorde >= 30
        );
    }

    private void adicionarConquista(
            String titulo,
            String descricao,
            boolean desbloqueada) {

        TextView conquista = new TextView(this);

        conquista.setText(
                (desbloqueada ? "✓ " : "🔒 ")
                        + titulo + "\n" + descricao
        );

        conquista.setTextSize(16);

        conquista.setTextColor(
                Color.parseColor(
                        desbloqueada
                                ? "#4ADE80"
                                : "#A3A3A3"
                )
        );

        conquista.setBackgroundColor(
                Color.parseColor("#202820")
        );

        conquista.setPadding(
                dp(16), dp(16), dp(16), dp(16)
        );

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 0, 0, dp(12));

        conquista.setLayoutParams(params);

        listaConquistas.addView(conquista);
    }

    private int dp(int valor) {
        return Math.round(
                valor * getResources()
                        .getDisplayMetrics().density
        );
    }
}
