package com.example.pesquisaelei;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

public class PesqEspontanea extends AppCompatActivity {

    private EditText edtCandidato;
    private Button btnConfirmar;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pesq_espontanea);

        edtCandidato = findViewById(R.id.edtCandidato);
        btnConfirmar = findViewById(R.id.btnConfirmar);

        db = Room.databaseBuilder(
                getApplicationContext(),
                AppDatabase.class, "banco-pesquisa"
        ).allowMainThreadQueries().build();

        btnConfirmar.setOnClickListener(v -> {

            String candidato = edtCandidato.getText().toString();

            if (candidato.isEmpty()) {
                Toast.makeText(this, "Digite um nome", Toast.LENGTH_SHORT).show();
                return;
            }

            Pesquisa p = new Pesquisa();
            p.candidato = candidato;
            p.tipo = "Espontânea"; // 🔥 DIFERENCIAL

            db.pesquisaDao().inserir(p);

            Toast.makeText(this, "Pesquisa finalizada!", Toast.LENGTH_SHORT).show();


            Intent i = new Intent(this, MenuPesquisa.class);
            i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(i);
            finish();
        });
    }
}