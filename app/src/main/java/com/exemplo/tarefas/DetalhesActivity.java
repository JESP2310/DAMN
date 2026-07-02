package com.exemplo.tarefas;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetalhesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalhes);

        TextView txtTitulo = findViewById(R.id.txtTitulo);
        TextView txtDescricao = findViewById(R.id.txtDescricao);
        TextView txtData = findViewById(R.id.txtData);

        String titulo = getIntent().getStringExtra("titulo");
        String descricao = getIntent().getStringExtra("descricao");
        String data = getIntent().getStringExtra("data");

        txtTitulo.setText("Título: " + titulo);
        txtDescricao.setText("Descrição: " + descricao);
        txtData.setText("Data: " + data);
    }
}
