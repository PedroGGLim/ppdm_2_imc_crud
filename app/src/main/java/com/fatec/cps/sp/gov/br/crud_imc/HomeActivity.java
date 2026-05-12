package com.fatec.cps.sp.gov.br.crud_imc;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    TextView txtResultado;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_user);

        txtResultado = findViewById(R.id.txtResultado);
        db = new DatabaseHelper(this);

        String email = getIntent().getStringExtra("email");

        Cursor cursor = db.getUserData(email);

        if (cursor.moveToFirst()) {

            String nome = cursor.getString(1);
            double peso = cursor.getDouble(4);
            double altura = cursor.getDouble(5);

            double imc = peso / (altura * altura);

            String classificacao;

            if (imc < 18.5) {
                classificacao = "Abaixo do peso";
            } else if (imc < 25) {
                classificacao = "Peso normal";
            } else if (imc < 30) {
                classificacao = "Sobrepeso";
            } else {
                classificacao = "Obesidade";
            }

            String resultado =
                    "Nome: " + nome +
                            "\n\nPeso: " + peso +
                            "\nAltura: " + altura +
                            "\n\nIMC: " + String.format("%.2f", imc) +
                            "\n\nClassificação: " + classificacao;

            txtResultado.setText(resultado);
        }

        cursor.close();
    }
}