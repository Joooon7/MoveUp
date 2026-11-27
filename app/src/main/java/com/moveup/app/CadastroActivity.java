
package com.moveup.app;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CadastroActivity extends AppCompatActivity {

    private EditText editNome;
    private EditText editEmailCadastro;
    private EditText editSenhaCadastro;
    private EditText editConfirmarSenha;

    private Button btnCadastrar;
    private Button btnVoltarLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);

        editNome = findViewById(R.id.editNome);
        editEmailCadastro = findViewById(R.id.editEmailCadastro);
        editSenhaCadastro = findViewById(R.id.editSenhaCadastro);
        editConfirmarSenha = findViewById(R.id.editConfirmarSenha);

        btnCadastrar = findViewById(R.id.btnCadastrar);
        btnVoltarLogin = findViewById(R.id.btnVoltarLogin);

        btnCadastrar.setOnClickListener(v -> {

            String nome = editNome.getText().toString().trim();
            String email = editEmailCadastro.getText().toString().trim();
            String senha = editSenhaCadastro.getText().toString();
            String confirmarSenha = editConfirmarSenha.getText().toString();

            if (nome.isEmpty()) {
                editNome.setError("Informe seu nome");
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                editEmailCadastro.setError("Informe um e-mail válido");
                return;
            }

            if (senha.length() < 6) {
                editSenhaCadastro.setError("Digite pelo menos 6 caracteres");
                return;
            }

            if (!senha.equals(confirmarSenha)) {
                editConfirmarSenha.setError("As senhas não coincidem");
                return;
            }

            Toast.makeText(this,
                    "Cadastro realizado com sucesso!",
                    Toast.LENGTH_SHORT).show();

            finish();
        });

        btnVoltarLogin.setOnClickListener(v -> {
            finish();
        });
    }
}
