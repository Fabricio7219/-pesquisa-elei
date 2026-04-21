package com.example.pesquisaelei;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.formatter.PercentFormatter;

import java.util.ArrayList;
import java.util.List;

public class ResultadoActivity extends AppCompatActivity {

    private TextView txtResultado, txtTotal;
    private PieChart pieChart;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultado);

        txtResultado = findViewById(R.id.txtResultado);
        txtTotal = findViewById(R.id.txtTotal);
        pieChart = findViewById(R.id.pieChart);

        Button btnVoltar = findViewById(R.id.btnVoltar);
        Button btnFinalizar = findViewById(R.id.btnFinalizar);

        db = Room.databaseBuilder(
                        getApplicationContext(),
                        AppDatabase.class,
                        "banco-pesquisa"
                ).allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build();

        carregarResultados();

        btnVoltar.setOnClickListener(v -> finish());
        btnFinalizar.setOnClickListener(v -> finishAffinity());
    }

    private void carregarResultados() {

        List<ResultadoVoto> lista = db.pesquisaDao().getResultadoVotos();
        int total = db.pesquisaDao().getTotalEntrevistados();

        txtTotal.setText("Quant. de pessoas entrevistadas: " + total);

        StringBuilder dados = new StringBuilder();
        ArrayList<PieEntry> entries = new ArrayList<>();

        for (ResultadoVoto r : lista) {

            float porcentagem = (total == 0) ? 0 : (r.total * 100f / total);

            dados.append(r.candidato)
                    .append(" - ")
                    .append(r.total)
                    .append(" votos (")
                    .append(String.format("%.0f", porcentagem))
                    .append("%)\n");

            entries.add(new PieEntry(porcentagem, r.candidato));
        }

        txtResultado.setText(dados.toString());

        ArrayList<Integer> cores = new ArrayList<>();
        cores.add(Color.parseColor("#4CAF50"));
        cores.add(Color.parseColor("#2196F3"));
        cores.add(Color.parseColor("#FFC107"));
        cores.add(Color.parseColor("#F44336"));

        PieDataSet dataSet = new PieDataSet(entries, "");
        dataSet.setColors(cores);
        dataSet.setValueTextSize(14f);
        dataSet.setValueTextColor(Color.WHITE);

        PieData data = new PieData(dataSet);
        data.setValueFormatter(new PercentFormatter(pieChart));

        pieChart.setData(data);
        pieChart.setUsePercentValues(true);
        pieChart.getDescription().setEnabled(false);
        pieChart.setEntryLabelColor(Color.WHITE);
        pieChart.setCenterText("Votos");
        pieChart.setCenterTextSize(16f);
        pieChart.animateY(1000);
        pieChart.invalidate();
    }
}