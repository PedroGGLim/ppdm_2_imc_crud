package com.fatec.cps.sp.gov.br.crud_imc;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtNome, edtEmail, edtSenha, edtPeso, edtAltura;
    Button btnCadastrar;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ligando os campos do XML
        edtNome = findViewById(R.id.edtNome);
        edtEmail = findViewById(R.id.edtEmail);
        edtSenha = findViewById(R.id.edtSenha);
        edtPeso = findViewById(R.id.edtPeso);
        edtAltura = findViewById(R.id.edtAltura);
        btnCadastrar = findViewById(R.id.btnCadastrar);

        // Instanciando o banco
        db = new DatabaseHelper(this);

        // Clique no botão cadastrar
        btnCadastrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nome = edtNome.getText().toString().trim();
                String email = edtEmail.getText().toString().trim();
                String senha = edtSenha.getText().toString().trim();
                String pesoStr = edtPeso.getText().toString().trim();
                String alturaStr = edtAltura.getText().toString().trim();

                // Validação
                if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()
                        || pesoStr.isEmpty() || alturaStr.isEmpty()) {

                    Toast.makeText(MainActivity.this,
                            "Preencha todos os campos",
                            Toast.LENGTH_SHORT).show();

                } else {

                    double peso = Double.parseDouble(pesoStr);
                    double altura = Double.parseDouble(alturaStr);

                    boolean resultado = db.insertUser(
                            nome,
                            email,
                            senha,
                            peso,
                            altura
                    );

                    if (resultado) {
                        Toast.makeText(MainActivity.this,
                                "Cadastro realizado com sucesso!",
                                Toast.LENGTH_SHORT).show();

                        // Limpar campos após cadastro
                        edtNome.setText("");
                        edtEmail.setText("");
                        edtSenha.setText("");
                        edtPeso.setText("");
                        edtAltura.setText("");

                    } else {
                        Toast.makeText(MainActivity.this,
                                "Erro ao cadastrar",
                                Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}