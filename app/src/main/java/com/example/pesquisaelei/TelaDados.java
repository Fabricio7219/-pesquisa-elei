package com.example.pesquisaelei;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;


import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class TelaDados extends AppCompatActivity {

    private EditText edtNome, edtTelefone;

    private TextView txtEndereco;
    private Button btnSalvar;

    private FusedLocationProviderClient fusedLocationClient;
    private AppDatabase db;

    private String latitude = "";
    private String longitude = "";
    private String candidatoSelecionado = "";
    private String problemaSelecionado = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_tela_dados);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        edtNome = findViewById(R.id.edtNome);
        edtTelefone = findViewById(R.id.edtTelefone);
        txtEndereco = findViewById(R.id.txtEndereco);
        btnSalvar = findViewById(R.id.btnSalvar);


        Intent intent = getIntent();
        candidatoSelecionado = intent.getStringExtra("candidato");
        problemaSelecionado = intent.getStringExtra("problema");


        db = Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "banco-pesquisa")
                .fallbackToDestructiveMigration()
                .allowMainThreadQueries()
                .build();


        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        pegarLocalizacao();

        btnSalvar.setOnClickListener(v -> salvarPesquisa());
    }

    private void pegarLocalizacao() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 100);
            return;
        }

        fusedLocationClient.getLastLocation().addOnSuccessListener(this, location -> {
            if (location != null) {
                latitude = String.valueOf(location.getLatitude());
                longitude = String.valueOf(location.getLongitude());
                
                // Tenta pegar o endereço a partir das coordenadas
                Geocoder geocoder = new Geocoder(this, Locale.getDefault());
                try {
                    List<Address> addresses = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1);
                    if (addresses != null && !addresses.isEmpty()) {
                        String endereco = addresses.get(0).getAddressLine(0);
                        txtEndereco.setText(endereco);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    private void salvarPesquisa() {
        String nome = edtNome.getText().toString();
        String telefone = edtTelefone.getText().toString();

        if (nome.isEmpty() || telefone.isEmpty()) {
            Toast.makeText(this, "Por favor, preencha nome e telefone", Toast.LENGTH_SHORT).show();
            return;
        }

        // Gerar data e hora atual
        String dataHoraAtual = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault()).format(new Date());

        Pesquisa p = new Pesquisa();
        p.nome = nome;
        p.telefone = telefone;
        p.candidato = candidatoSelecionado;
        p.problema = problemaSelecionado;
        p.latitude = latitude;
        p.longitude = longitude;
        p.dataHora = dataHoraAtual; // Salvando a data e hora

        db.pesquisaDao().inserir(p);

        Toast.makeText(this, "Pesquisa salva com sucesso!", Toast.LENGTH_LONG).show();
        
        // Voltar para o menu principal
        Intent intent = new Intent(this, PesqEspontanea.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 100 && grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            pegarLocalizacao();
        }
    }
}
