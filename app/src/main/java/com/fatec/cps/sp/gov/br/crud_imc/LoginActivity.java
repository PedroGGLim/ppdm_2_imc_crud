package com.fatec.cps.sp.gov.br.crud_imc;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText edtLoginEmail, edtLoginSenha;
    Button btnEntrar;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edtLoginEmail = findViewById(R.id.edtLoginEmail);
        edtLoginSenha = findViewById(R.id.edtLoginSenha);
        btnEntrar = findViewById(R.id.btnEntrar);

        db = new DatabaseHelper(this);

        btnEntrar.setOnClickListener(v -> {

            String email = edtLoginEmail.getText().toString().trim();
            String senha = edtLoginSenha.getText().toString().trim();

            if (email.isEmpty() || senha.isEmpty()) {
                Toast.makeText(this,
                        "Preencha todos os campos",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            boolean loginValido = db.checkLogin(email, senha);

            if (loginValido) {

                Intent intent = new Intent(
                        LoginActivity.this,
                        HomeActivity.class
                );

                intent.putExtra("email", email);
                startActivity(intent);
                finish();

            } else {
                Toast.makeText(this,
                        "Email ou senha inválidos",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}