package com.example.pesquisaelei;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProblemasAtual extends AppCompatActivity {

    private CheckBox saude, educacao, seguranca, transporte, emprego, outros;
    private EditText edtOutros;
    private Button btnProximo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_problemas_atual);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inicializar componentes
        saude = findViewById(R.id.saude);
        educacao = findViewById(R.id.educacao);
        seguranca = findViewById(R.id.seguranca);
        transporte = findViewById(R.id.transporte);
        emprego = findViewById(R.id.emprego);
        outros = findViewById(R.id.outros);
        edtOutros = findViewById(R.id.edtOutros);
        btnProximo = findViewById(R.id.btnProximo);

        // Mostrar/Ocultar campo "Outros"
        outros.setOnCheckedChangeListener((buttonView, isChecked) -> {
            edtOutros.setVisibility(isChecked ? View.VISIBLE : View.GONE);
        });

        btnProximo.setOnClickListener(v -> {
            StringBuilder problemas = new StringBuilder();
            int selecionados = 0;

            if (saude.isChecked()) { problemas.append("Saúde, "); selecionados++; }
            if (educacao.isChecked()) { problemas.append("Educação, "); selecionados++; }
            if (seguranca.isChecked()) { problemas.append("Segurança, "); selecionados++; }
            if (transporte.isChecked()) { problemas.append("Transporte, "); selecionados++; }
            if (emprego.isChecked()) { problemas.append("Emprego, "); selecionados++; }

            if (outros.isChecked()) {
                String outroTexto = edtOutros.getText().toString().trim();
                if (!outroTexto.isEmpty()) {
                    problemas.append(outroTexto).append(", ");
                    selecionados++;
                }
            }

            if (selecionados == 0) {
                Toast.makeText(this, "Selecione ao menos um problema", Toast.LENGTH_SHORT).show();
                return;
            }


            String problemasFinal = problemas.toString();
            if (problemasFinal.endsWith(", ")) {
                problemasFinal = problemasFinal.substring(0, problemasFinal.length() - 2);
            }

            // Ir para a tela de dados
            Intent intent = new Intent(this, TelaDados.class);
            intent.putExtra("problema", problemasFinal);
            startActivity(intent);
        });
    }
}
