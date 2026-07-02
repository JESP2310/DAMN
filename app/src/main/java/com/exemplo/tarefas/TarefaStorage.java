package com.exemplo.tarefas;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class TarefaStorage {
    private static final String PREFS_NAME = "TarefasPrefs";
    private static final String KEY_TAREFAS = "lista_tarefas";
    private final SharedPreferences prefs;
    private final Gson gson = new Gson();

    public TarefaStorage(Context context) {
        this.prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public void salvar(List<Tarefa> tarefas) {
        String json = gson.toJson(tarefas);
        prefs.edit().putString(KEY_TAREFAS, json).apply();
    }

    public ArrayList<Tarefa> carregar() {
        String json = prefs.getString(KEY_TAREFAS, null);
        if (json == null) return new ArrayList<>();
        Type type = new TypeToken<ArrayList<Tarefa>>(){}.getType();
        ArrayList<Tarefa> lista = gson.fromJson(json, type);
        return lista != null ? lista : new ArrayList<>();
    }
}
