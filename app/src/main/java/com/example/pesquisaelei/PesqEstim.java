package com.example.pesquisaelei;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;


import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

public class PesqEstim extends AppCompatActivity {


         private  Button btnVotar;
    private String candidatoSelecionado ="";
    private AppDatabase db;

    private List<CardView> listaCards = new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        setContentView(R.layout.activity_pesq_estim);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        CardView c1 = findViewById(R.id.cardCandidato1);
        CardView c2 = findViewById(R.id.cardCandidato2);
        CardView c3 = findViewById(R.id.cardCandidato3);
        CardView c4 = findViewById(R.id.cardCandidato4);
        CardView c5 = findViewById(R.id.cardCandidato5);
        CardView branco = findViewById(R.id.branco);
        CardView nulo = findViewById(R.id.nulo);
        CardView naosei = findViewById(R.id.naosei);
        btnVotar = findViewById(R.id.btnVotar);

        listaCards.add(c1);
        listaCards.add(c2);
        listaCards.add(c3);
        listaCards.add(c4);
        listaCards.add(c5);
        listaCards.add(branco);
        listaCards.add(nulo);
        listaCards.add(naosei);

        // Uso do nome correto AppDatabase
         db = Room.databaseBuilder(
                getApplicationContext(),
                AppDatabase.class, "banco-pesquisa"
        ).fallbackToDestructiveMigration()
                 .allowMainThreadQueries()
                 .build();

        selecionar(c1, "Zé Manuel" );
        selecionar(c2, "Fernando Tavares" );
        selecionar(c3, "João Castro" );
        selecionar(c4, "Roberta Rosa");
        selecionar(c5, "Carlito Freitas" );
        selecionar(branco, "Branco");
        selecionar(nulo, "Nulo");
        selecionar(naosei, "Não sabe");

        btnVotar.setOnClickListener(v -> {
            if (candidatoSelecionado.isEmpty()) {
                Toast.makeText(this, "Selecione um candidato", Toast.LENGTH_SHORT).show();
                return;
            } Pesquisa p = new Pesquisa();
            p.candidato = candidatoSelecionado;

            db.pesquisaDao().inserir(p);

            Intent intent = new Intent(this, ProblemasAtual.class);
            intent.putExtra("candidato", candidatoSelecionado);
            startActivity(intent);
        });
    }


    private void selecionar(CardView card, String nome) {
        card.setOnClickListener(v -> {
            candidatoSelecionado = nome;


            for (CardView c : listaCards) {
                c.setCardBackgroundColor(Color.WHITE);
            }


            card.setCardBackgroundColor(Color.parseColor("#4CAF50"));




            Toast.makeText(this, nome + " selecionado", Toast.LENGTH_SHORT).show();


        });





    }
}
