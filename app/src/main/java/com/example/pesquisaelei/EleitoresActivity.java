package com.example.pesquisaelei;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import java.util.List;

public class EleitoresActivity extends AppCompatActivity {

    Button btnVoltar, btnFinalizar;
    private TextView txtLista;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_eleitores);

        txtLista = findViewById(R.id.txtLista);
        btnVoltar = findViewById(R.id.btnVoltar);
        btnFinalizar = findViewById(R.id.btnFinalizar);


        db = Room.databaseBuilder(
                        getApplicationContext(),
                        AppDatabase.class,
                        "banco-pesquisa"
                ).allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build();

        carregarDados();
    }

    private void carregarDados() {

        List<Pesquisa> lista = db.pesquisaDao().listarTodos();

        StringBuilder dados = new StringBuilder();

        for (Pesquisa p : lista) {
            dados.append("Nome: ").append(p.nome)
                    .append("\nCelular: ").append(p.telefone)
                    .append("\nCidade: ").append(p.cidade)
                    .append("\nData: ").append(p.dataHora)
                    .append("\nLocal: ").append(p.latitude)
                    .append("\n------------------\n");
        }

        txtLista.setText(dados.toString());

        btnVoltar.setOnClickListener(v -> {
            finish();
        });

        btnFinalizar.setOnClickListener(v -> {
            finishAffinity();
        });
    }
}