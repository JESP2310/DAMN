package com.exemplo.tarefas;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TarefaAdapter extends RecyclerView.Adapter<TarefaAdapter.ViewHolder> {

    private final List<Tarefa> tarefas;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Tarefa tarefa);
    }

    public TarefaAdapter(List<Tarefa> tarefas, OnItemClickListener listener) {
        this.tarefas = tarefas;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_tarefa, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Tarefa t = tarefas.get(position);
        holder.txtTitulo.setText(t.getTitulo());
        holder.txtData.setText(t.getData());
        holder.itemView.setOnClickListener(v -> listener.onItemClick(t));
    }

    @Override
    public int getItemCount() { return tarefas.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTitulo;
        TextView txtData;
        ViewHolder(View itemView) {
            super(itemView);
            txtTitulo = itemView.findViewById(R.id.txtTituloItem);
            txtData = itemView.findViewById(R.id.txtDataItem);
        }
    }
}