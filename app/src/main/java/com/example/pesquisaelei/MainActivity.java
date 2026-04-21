package com.example.pesquisaelei;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;


import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
       setContentView(R.layout.activity_main);

        Handler h = new Handler();

        h.postDelayed(new Runnable() {
            @Override
            public void run() {
                exibirAcitivityLogin();
            }
        },2000);



    }

    private void exibirAcitivityLogin() {
        Intent i = new Intent(MainActivity.this, Login.class);
        startActivity(i);
        finish();
    }


}