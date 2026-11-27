
package com.moveup.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    private TextView txtBoasVindas;
    private TextView txtStreak;
    private TextView txtTreinos;
    private TextView txtRecorde;
    private TextView txtRecompensa;

    private Button btnTreinar;
    private Button btnPerfil;
    private Button btnSair;

    private GerenciadorProgresso progresso;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        txtBoasVindas = findViewById(R.id.txtBoasVindas);
        txtStreak = findViewById(R.id.txtStreak);
        txtTreinos = findViewById(R.id.txtTreinos);
        txtRecorde = findViewById(R.id.txtRecorde);
        txtRecompensa = findViewById(R.id.txtRecompensa);

        btnTreinar = findViewById(R.id.btnTreinar);
        btnPerfil = findViewById(R.id.btnPerfil);
        btnSair = findViewById(R.id.btnSair);

        progresso = new GerenciadorProgresso(this);

        txtBoasVindas.setText("Olá, atleta!");

        btnTreinar.setOnClickListener(v -> {

            Intent intent = new Intent(
                    HomeActivity.this,
                    TreinoActivity.class
            );

            startActivity(intent);
        });


        btnPerfil.setOnClickListener(v -> {

            Intent intent = new Intent(
                    HomeActivity.this,
                    PerfilActivity.class
            );

            String email = getIntent().getStringExtra("email");

            intent.putExtra("email", email);

            startActivity(intent);
        });


        btnSair.setOnClickListener(v -> {

            Intent intent = new Intent(
                    HomeActivity.this,
                    LoginActivity.class
            );

            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                    | Intent.FLAG_ACTIVITY_CLEAR_TASK);

            startActivity(intent);
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        atualizarProgresso();
    }

    private void atualizarProgresso() {

        int streak = progresso.getStreak();
        int total = progresso.getTotalTreinos();
        int recorde = progresso.getRecorde();

        txtStreak.setText(
                streak + (streak == 1 ? " dia" : " dias")
        );

        txtTreinos.setText(String.valueOf(total));

        txtRecorde.setText(
                recorde + (recorde == 1 ? " dia" : " dias")
        );

        txtRecompensa.setText(
                "Nível: " + progresso.getRecompensa()
        );
    }
}
