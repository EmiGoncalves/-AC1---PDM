package com.example.ac1;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RatingBar;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    EditText editTitulo, editDiretor, editAno;

    RatingBar rtbNota;
    Button btnSalvar;
    Spinner spinner;
    CheckBox checkBox;

    BancoHelper databaseHelper;

    ArrayList<String> listaFilmes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        try
        {
            editTitulo = findViewById(R.id.editTitulo);
            editDiretor = findViewById(R.id.editDiretor);
            editAno = findViewById(R.id.editAno);
            rtbNota = findViewById(R.id.rtbNota);
            btnSalvar = findViewById(R.id.btnSalvar);
            spinner = findViewById(R.id.spinner);
            checkBox = findViewById(R.id.checkBox);

            databaseHelper = new BancoHelper(this);

            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });

            btnSalvar.setOnClickListener(v -> {
                String titulo = editTitulo.getText().toString();
                String Diretor = editDiretor.getText().toString();
                String ano = editAno.getText().toString();
               int nota = Integer.parseInt(String.valueOf(rtbNota.getRating()));
               String genero = spinner.getSelectedItem().toString();

    }

}