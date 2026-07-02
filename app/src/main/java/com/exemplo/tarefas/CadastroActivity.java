package com.exemplo.tarefas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class CadastroActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);

        EditText edtTitulo = findViewById(R.id.edtTitulo);
        EditText edtDescricao = findViewById(R.id.edtDescricao);
        EditText edtData = findViewById(R.id.edtData);
        Button btnSalvar = findViewById(R.id.btnSalvar);

        btnSalvar.setOnClickListener(v -> {
            Intent resultIntent = new Intent();
            resultIntent.putExtra("titulo", edtTitulo.getText().toString());
            resultIntent.putExtra("descricao", edtDescricao.getText().toString());
            resultIntent.putExtra("data", edtData.getText().toString());
            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }
}
