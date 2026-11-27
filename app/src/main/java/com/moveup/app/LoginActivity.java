
package com.moveup.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.util.Patterns;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText editEmail, editSenha;
    private Button btnEntrar, btnCadastro;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        editEmail = findViewById(R.id.editEmail);
        editSenha = findViewById(R.id.editSenha);
        btnEntrar = findViewById(R.id.btnEntrar);
        btnCadastro = findViewById(R.id.btnCadastro);

        btnEntrar.setOnClickListener(v -> {

            String email = editEmail.getText().toString().trim();
            String senha = editSenha.getText().toString();

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                editEmail.setError("Informe um e-mail válido");
                return;
            }

            if (senha.length() < 6) {
                editSenha.setError("Digite pelo menos 6 caracteres");
                return;
            }

            Toast.makeText(this,
                    "Login realizado com sucesso!",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(
                    LoginActivity.this,
                    HomeActivity.class
            );

            intent.putExtra("email", email);

            startActivity(intent);
            finish();
        });

        btnCadastro.setOnClickListener(v -> {

            Intent intent = new Intent(
                    LoginActivity.this,
                    CadastroActivity.class
            );

            startActivity(intent);
        });
    }
}
