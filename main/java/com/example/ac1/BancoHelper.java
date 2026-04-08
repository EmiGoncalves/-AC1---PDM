package com.example.ac1;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class BancoHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "meubanco.db";

    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_NOME = "Filme";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_TITULO = "titulo";
    private static final String COLUMN_DIRETOR = "Diretor";
    private static final String COLUMN_ANO = "ano";
    private static final String COLUMN_NOTA = "nota";
    private static final String COLUMN_GENERO = "Genero";
    private static final String COLUMN_CINEMA = "cinema";

    public BancoHelper (Context context)
    {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db){
        String CREATE_TABLE = "CREATE TABLE " + TABLE_NOME + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + TABLE_NOME + " TEXT, "
                + COLUMN_TITULO + " TEXT, "
                + COLUMN_DIRETOR + " TEXT, "
                 + COLUMN_ANO + " TEXT, "
                 + COLUMN_NOTA + " TEXT, "
                + COLUMN_GENERO + " TEXT, "
                + COLUMN_CINEMA + " TEXT)";

        db.execSQL(CREATE_TABLE);
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion){
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NOME);
        onCreate(db);
    }
    public long cadastrarUsuario(String titulo, String Diretor, String ano, String nota, String Genero, String cinema)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITULO, titulo);
        values.put(COLUMN_DIRETOR, Diretor);
        values.put(COLUMN_ANO,ano);
        values.put(COLUMN_NOTA, nota);
        values.put(COLUMN_GENERO, Genero);
        values.put(COLUMN_CINEMA, cinema);

        return db.insert(TABLE_NOME, null, values);
    }

    public Cursor listarFilmes()
    {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NOME, null);
    }

    public int atualizarUsuarios(int id, String titulo, String Diretor, String ano, String nota, String Genero, String cinema)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITULO, titulo);
        values.put(COLUMN_DIRETOR, Diretor);
        values.put(COLUMN_ANO,ano);
        values.put(COLUMN_NOTA, nota);
        values.put(COLUMN_GENERO, Genero);
        values.put(COLUMN_CINEMA, cinema);
        return db.update(TABLE_NOME, values, COLUMN_ID + "=?", new String[]{String.valueOf(id)});
    }

}
