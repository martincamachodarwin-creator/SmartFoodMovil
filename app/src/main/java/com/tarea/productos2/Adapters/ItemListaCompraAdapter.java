package com.tarea.productos2.Adapters;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Paint;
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

import com.tarea.productos2.R;
import com.tarea.productos2.database.DatabaseHelper;
import com.tarea.productos2.database.models.Ingrediente;
import com.tarea.productos2.database.models.ItemListaCompra;
import com.tarea.productos2.database.models.ListaCompra;
import com.tarea.productos2.ui.GestionarListas.ComprarProductoActivity;
import com.tarea.productos2.ui.GestionarListas.VerListaActivity;

import java.util.List;

public class ItemListaCompraAdapter extends RecyclerView.Adapter<ItemListaCompraAdapter.ViewHolder> {

    private List<ItemListaCompra> mItemListaCompra;

    public ItemListaCompraAdapter(List<ItemListaCompra> itemListaCompra) {
        mItemListaCompra = itemListaCompra;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context context = parent.getContext();
        LayoutInflater inflater = LayoutInflater.from(context);

        // Inflate the custom layout
        View listaView = inflater.inflate(R.layout.item_item_lista_compra, parent, false);

        // Return a new holder instance
        ItemListaCompraAdapter.ViewHolder viewHolder = new ItemListaCompraAdapter.ViewHolder(listaView);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ItemListaCompra itemListaCompra = mItemListaCompra.get(position);

        // inicializar DatbaseHelper para manejo de la base de datos
        DatabaseHelper helper = new DatabaseHelper(holder.itemView.getContext());


        TextView textView = holder.nombre_item;
        Button del_button = holder.del_item_button;
        Button comprar_item_button = holder.comprar_item_button;

        if(itemListaCompra.getComprado() == 1){
            comprar_item_button.setVisibility(View.GONE);
            textView.setPaintFlags(textView.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }


        Ingrediente ingrediente = helper.getIngredienteById(itemListaCompra.getIdIngrediente());

        textView.setText(ingrediente.getNombreIngrediente() + " - Cantidad: " + itemListaCompra.getCantidad() + " " +  itemListaCompra.getUnidad());

        del_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(holder.itemView.getContext());

                builder.setMessage("Desea eliminar el registro?");
                builder.setTitle("Alerta");
                builder.setCancelable(false);

                builder.setPositiveButton("Si", (DialogInterface.OnClickListener) (dialog, which) -> {
                    helper.deleteItemListaCompra(itemListaCompra);
                    Toast.makeText(holder.itemView.getContext(), "Se ha eliminado este producto de la lista satisfactoriamente.", Toast.LENGTH_SHORT).show();
                    removeItem(position);
                });

                builder.setNegativeButton("No", (DialogInterface.OnClickListener) (dialog, which) -> {
                    dialog.cancel();
                });

                AlertDialog alertDialog = builder.create();
                alertDialog.show();
            }
        });

        comprar_item_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(holder.itemView.getContext(), ComprarProductoActivity.class);

                Bundle bundle = new Bundle();
                bundle.putInt("id", itemListaCompra.getIdItemLista());
                i.putExtras(bundle);

                holder.itemView.getContext().startActivity(i);
            }
        });
    }

    @Override
    public int getItemCount() {
        return mItemListaCompra.size();
    }

    public void removeItem(int position) {
        mItemListaCompra.remove(position);
        notifyItemRemoved(position);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public TextView nombre_item;
        public Button del_item_button;
        public Button comprar_item_button;

        public ViewHolder(View itemView) {
            super(itemView);

            nombre_item = (TextView) itemView.findViewById(R.id.nombre_item);
            del_item_button = (Button) itemView.findViewById(R.id.del_item_button);
            comprar_item_button = (Button) itemView.findViewById(R.id.comprar_item_button);
        }
    }
}
