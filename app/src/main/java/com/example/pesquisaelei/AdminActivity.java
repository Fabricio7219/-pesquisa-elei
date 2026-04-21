package com.example.pesquisaelei;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

public class AdminActivity extends AppCompatActivity {

    private TextView txtTotal;
    private Button btnEleitores, btnResultado, btnLimpar, btnFinalizar;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        txtTotal = findViewById(R.id.txtTotal);
        btnEleitores = findViewById(R.id.btnEleitores);
        btnResultado = findViewById(R.id.btnResultado);
        btnLimpar = findViewById(R.id.btnLimpar);
        btnFinalizar = findViewById(R.id.btnFinalizar);

        db = Room.databaseBuilder(
                        getApplicationContext(),
                        AppDatabase.class,
                        "banco-pesquisa"
                ).fallbackToDestructiveMigration()
                .allowMainThreadQueries()
                .build();

        carregarTotal();


        btnEleitores.setOnClickListener(v -> {
            Toast.makeText(this,"Abrindo tela de eleitores", Toast.LENGTH_SHORT).show();

            Intent i = new Intent(this, EleitoresActivity.class);
            startActivity(i);
        });


        btnResultado.setOnClickListener(v -> {
            Intent i = new Intent(this, ResultadoActivity.class);
            startActivity(i);
        });


        btnLimpar.setOnClickListener(v -> {
            db.clearAllTables();
            Toast.makeText(this, "Dados apagados!", Toast.LENGTH_SHORT).show();
            carregarTotal();
        });


        btnFinalizar.setOnClickListener(v -> {
            finishAffinity();
        });
    }

    private void carregarTotal() {
        int total = db.pesquisaDao().getTotalEntrevistados();
        txtTotal.setText("Qtd. entrevistados: " + total);
    }
}