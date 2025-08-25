package com.tarea.productos2.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.tarea.productos2.R;
import com.tarea.productos2.database.DatabaseHelper;
import com.tarea.productos2.database.models.Usuario;
import com.tarea.productos2.ui.GestionarMiComida.AlimentoUsuarioModel;

import java.util.List;

public class ListaAlimentoAdapter extends RecyclerView.Adapter<ListaAlimentoAdapter.ViewHolder> {

    private List<AlimentoUsuarioModel> mAlimentos;
    public ListaAlimentoAdapter(List<AlimentoUsuarioModel> alimentos) {
        mAlimentos = alimentos;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context context = parent.getContext();
        LayoutInflater inflater = LayoutInflater.from(context);

        // Inflate the custom layout
        View alimentosView = inflater.inflate(R.layout.item_lista_alimentos, parent, false);

        // Return a new holder instance
        ListaAlimentoAdapter.ViewHolder viewHolder = new ListaAlimentoAdapter.ViewHolder(alimentosView);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AlimentoUsuarioModel alimento = mAlimentos.get(position);

        TextView textView1 = holder.nombre_item_alimento;
        TextView textView2 = holder.cantidad_item_alimeto;


        textView1.setText(alimento.getNombre());
        textView2.setText(alimento.getCantidad() + " " + alimento.getUnidad());
    }

    @Override
    public int getItemCount() {
        return mAlimentos.size();
    }


    public class ViewHolder extends RecyclerView.ViewHolder {
        public TextView nombre_item_alimento;
        public TextView cantidad_item_alimeto;

        public ViewHolder(View itemView) {
            super(itemView);

            nombre_item_alimento = (TextView) itemView.findViewById(R.id.nombre_item_alimento);
            cantidad_item_alimeto = (TextView) itemView.findViewById(R.id.cantidad_item_alimeto);
        }
    }
}
