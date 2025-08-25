package com.tarea.productos2.Adapters;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.tarea.productos2.Administrador.EditarUsuarioActivity;
import com.tarea.productos2.R;
import com.tarea.productos2.database.DatabaseHelper;
import com.tarea.productos2.database.models.ListaCompra;
import com.tarea.productos2.database.models.Usuario;
import com.tarea.productos2.ui.GestionarListas.VerListaActivity;

import java.util.List;

public class ListaComprasAdapter extends RecyclerView.Adapter<ListaComprasAdapter.ViewHolder> {

    private List<ListaCompra> mListaCompras;
    public ListaComprasAdapter(List<ListaCompra> listaCompras) {
        mListaCompras = listaCompras;
    }


    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context context = parent.getContext();
        LayoutInflater inflater = LayoutInflater.from(context);

        // Inflate the custom layout
        View listaView = inflater.inflate(R.layout.item_lista_compra, parent, false);

        // Return a new holder instance
        ListaComprasAdapter.ViewHolder viewHolder = new ListaComprasAdapter.ViewHolder(listaView);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ListaCompra listaCompra = mListaCompras.get(position);

        // inicializar DatbaseHelper para manejo de la base de datos
        DatabaseHelper helper = new DatabaseHelper(holder.itemView.getContext());

        // Set item views based on your views and data model
        TextView textView = holder.nombre_lista;
        Button del_button = holder.del_lista_button;
        Button ver_button = holder.ver_lista_button;

        if(position == 0)
        {
            del_button.setVisibility(View.GONE);
        }

        textView.setText(listaCompra.getNombre());

        del_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(holder.itemView.getContext());

                builder.setMessage("Desea eliminar el registro?");
                builder.setTitle("Alerta");
                builder.setCancelable(false);

                builder.setPositiveButton("Si", (DialogInterface.OnClickListener) (dialog, which) -> {
                    helper.deleteListaCompra(listaCompra);
                    Toast.makeText(holder.itemView.getContext(), "Lista eliminada correctamente.", Toast.LENGTH_SHORT).show();
                    removeItem(position);
                });

                builder.setNegativeButton("No", (DialogInterface.OnClickListener) (dialog, which) -> {
                    dialog.cancel();
                });

                AlertDialog alertDialog = builder.create();
                alertDialog.show();
            }
        });

        ver_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(holder.itemView.getContext(), VerListaActivity.class);

                Bundle bundle = new Bundle();
                bundle.putInt("id", listaCompra.getIdListaCompra());
                i.putExtras(bundle);

                holder.itemView.getContext().startActivity(i);
            }
        });
    }

    @Override
    public int getItemCount() {
        return mListaCompras.size();
    }

    public void removeItem(int position) {
        mListaCompras.remove(position);
        notifyItemRemoved(position);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public TextView nombre_lista;
        public Button del_lista_button;
        public Button ver_lista_button;

        public ViewHolder(View itemView) {
            super(itemView);

            nombre_lista = (TextView) itemView.findViewById(R.id.nombre_lista);
            del_lista_button = (Button) itemView.findViewById(R.id.del_lista_button);
            ver_lista_button = (Button) itemView.findViewById(R.id.ver_lista_button);
        }
    }
}
