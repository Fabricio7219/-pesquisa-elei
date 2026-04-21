package com.example.pesquisaelei;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;


import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MenuPesquisa extends AppCompatActivity {

     private Button btnPesEsti;
     private Button btnPesPesEsp;
     private  Button btnFinalizar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_menu_pesquisa);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnPesEsti = findViewById(R.id.btnPesEsti);
        btnPesPesEsp = findViewById(R.id.btnPesEspont);
        btnFinalizar = findViewById(R.id.btnFinal);


        btnPesEsti.setOnClickListener(v -> {
            Intent intent = new Intent(MenuPesquisa.this, PesqEstim.class);
            startActivity(intent);
        });


        btnPesPesEsp.setOnClickListener(v -> {
            Intent intent = new Intent(MenuPesquisa.this, PesqEspontanea.class);
            startActivity(intent);
        });

        btnFinalizar.setOnClickListener(v -> {
            finishAffinity();
        });




    }
}