package com.fatec.cps.sp.gov.br.crud_imc;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "usuarios.db";
    public static final String TABLE_NAME = "usuarios";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE usuarios (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome TEXT, " +
                "email TEXT, " +
                "senha TEXT, " +
                "peso REAL, " +
                "altura REAL)";

        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        onCreate(db);
    }

    public boolean insertUser(String nome, String email, String senha,
                              double peso, double altura) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put("nome", nome);
        values.put("email", email);
        values.put("senha", senha);
        values.put("peso", peso);
        values.put("altura", altura);

        long result = db.insert("usuarios", null, values);

        return result != -1;
    }

    public boolean checkLogin(String email, String senha) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM usuarios WHERE email=? AND senha=?",
                new String[]{email, senha}
        );

        boolean existe = cursor.getCount() > 0;
        cursor.close();

        return existe;
    }

    public Cursor getUserData(String email) {
        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM usuarios WHERE email=?",
                new String[]{email}
        );
    }
}