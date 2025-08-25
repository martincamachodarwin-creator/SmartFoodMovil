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

import com.tarea.productos2.Administrador.EditarIngredienteActivity;
import com.tarea.productos2.R;
import com.tarea.productos2.database.DatabaseHelper;
import com.tarea.productos2.database.models.Alertas;
import com.tarea.productos2.database.models.Ingrediente;
import com.tarea.productos2.ui.Alertas.AlertaUsuarioModel;

import java.util.List;

public class AlertasAdapter extends RecyclerView.Adapter<AlertasAdapter.ViewHolder> {

    private List<AlertaUsuarioModel> mAlertas;

    public AlertasAdapter(List<AlertaUsuarioModel> alertas) {
        mAlertas = alertas;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context context = parent.getContext();
        LayoutInflater inflater = LayoutInflater.from(context);

        // Inflate the custom layout
        View alertasView = inflater.inflate(R.layout.item_lista_alertas, parent, false);

        // Return a new holder instance
        AlertasAdapter.ViewHolder viewHolder = new AlertasAdapter.ViewHolder(alertasView);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AlertaUsuarioModel alerta = mAlertas.get(position);

        // inicializar DatbaseHelper para manejo de la base de datos
        DatabaseHelper helper = new DatabaseHelper(holder.itemView.getContext());

        // Set item views based on your views and data model
        TextView textoTextView = holder.texto_alerta_text;
        TextView alimentoFechaCaducidadTextView = holder.alimento_fechacaducidad_text;
        TextView fechaAlertaTextView = holder.fecha_alerta_text;
        Button del_button = holder.del_alerta_button;

        fechaAlertaTextView.setText(alerta.getFechaNotificacion());
        textoTextView.setText("El siguiente alimento está próximo a caducar:");
        alimentoFechaCaducidadTextView.setText(alerta.getNombreAlimento() + " " + alerta.getFechaCaducidad());

        del_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Alertas alert= helper.getAlerta(alerta.getIdAlerta());
                alert.setLeido(1);
                helper.updateAlerta(alert);
                removeItem(position);

            }
        });

    }

    @Override
    public int getItemCount() {
        return mAlertas.size();
    }

    public void removeItem(int position) {
        mAlertas.remove(position);
        notifyItemRemoved(position);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public TextView fecha_alerta_text, texto_alerta_text,  alimento_fechacaducidad_text;
        public Button del_alerta_button;
        public ViewHolder(View itemView) {
            super(itemView);

            fecha_alerta_text = (TextView) itemView.findViewById(R.id.fecha_alerta_text);
            texto_alerta_text = (TextView) itemView.findViewById(R.id.texto_alerta_text);
            alimento_fechacaducidad_text = (TextView) itemView.findViewById(R.id.alimento_fechacaducidad_text);

            del_alerta_button = (Button) itemView.findViewById(R.id.del_alerta_button);
        }
    }
}
