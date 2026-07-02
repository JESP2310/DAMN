package com.exemplo.tarefas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TarefaAdapter adapter;
    private TarefaStorage storage;
    private ArrayList<Tarefa> listaTarefas = new ArrayList<>();
    private static final int REQUEST_CODE_CADASTRO = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        Button btnNovaTarefa = findViewById(R.id.btnNovaTarefa);

        storage = new TarefaStorage(this);
        listaTarefas.addAll(storage.carregar());

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TarefaAdapter(listaTarefas, tarefa -> {
            Intent intent = new Intent(MainActivity.this, DetalhesActivity.class);
            intent.putExtra("titulo", tarefa.getTitulo());
            intent.putExtra("descricao", tarefa.getDescricao());
            intent.putExtra("data", tarefa.getData());
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);

        btnNovaTarefa.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CadastroActivity.class);
            startActivityForResult(intent, REQUEST_CODE_CADASTRO);
        });

        startService(new Intent(this, TarefaService.class));
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE_CADASTRO && resultCode == RESULT_OK && data != null) {
            String titulo = data.getStringExtra("titulo");
            String descricao = data.getStringExtra("descricao");
            String dataStr = data.getStringExtra("data");

            Tarefa nova = new Tarefa(titulo, descricao, dataStr);
            listaTarefas.add(nova);
            adapter.notifyDataSetChanged();
            storage.salvar(listaTarefas);
        }
    }
}
