package com.example.pesquisaelei;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import java.util.List;

public class ResultadoActivity extends AppCompatActivity {

     Button btnVoltar, btnFinalizar;
    private TextView txtResultado, txtTotal;
    private AppDatabase db;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultado);

        txtResultado = findViewById(R.id.txtResultado);
        txtTotal = findViewById(R.id.txtTotal);
        btnVoltar = findViewById(R.id.btnVoltar);
        btnFinalizar = findViewById(R.id.btnFinalizar);


        db = Room.databaseBuilder(
                        getApplicationContext(),
                        AppDatabase.class,
                        "banco-pesquisa"
                ).allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build();

        carregarResultados();
    }

    private void carregarResultados() {

        List<ResultadoVoto> lista = db.pesquisaDao().getResultadoVotos();

        int total = db.pesquisaDao().getTotalEntrevistados();
        txtTotal.setText("Total entrevistados: " + total);

        StringBuilder dados = new StringBuilder();

        for (ResultadoVoto r : lista) {
            dados.append(r.candidato)
                    .append(" - ")
                    .append(r.total)
                    .append(" votos\n");
        }

        txtResultado.setText(dados.toString());

        btnVoltar.setOnClickListener(v -> {
            finish();
        });

        btnFinalizar.setOnClickListener(v -> {
            finishAffinity();
        });
    }
}