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
import com.tarea.productos2.MainActivity;
import com.tarea.productos2.MiPerfilActivity;
import com.tarea.productos2.R;
import com.tarea.productos2.database.DatabaseHelper;
import com.tarea.productos2.database.models.Usuario;

import java.util.List;

public class UsuariosAdapter extends RecyclerView.Adapter<UsuariosAdapter.ViewHolder> {

    private List<Usuario> mUsuarios;
    public UsuariosAdapter(List<Usuario> usuarios) {
        mUsuarios = usuarios;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context context = parent.getContext();
        LayoutInflater inflater = LayoutInflater.from(context);

        // Inflate the custom layout
        View usuarioView = inflater.inflate(R.layout.item_usuario, parent, false);

        // Return a new holder instance
        ViewHolder viewHolder = new ViewHolder(usuarioView);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Usuario usuario = mUsuarios.get(position);

        // inicializar DatbaseHelper para manejo de la base de datos
        DatabaseHelper helper = new DatabaseHelper(holder.itemView.getContext());

        // Set item views based on your views and data model
        TextView textView = holder.nombre_usuario;
        Button del_button = holder.del_user_button;
        Button edit_button = holder.edit_user_button;

        textView.setText(usuario.getNombre());

        del_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(holder.itemView.getContext());

                builder.setMessage("Desea eliminar el registro?");
                builder.setTitle("Alerta");
                builder.setCancelable(false);

                builder.setPositiveButton("Si", (DialogInterface.OnClickListener) (dialog, which) -> {
                    helper.deleteUsuario(usuario);
                    Toast.makeText(holder.itemView.getContext(), "Usuario eliminado correctamente.", Toast.LENGTH_SHORT).show();
                    removeItem(position);
                });

                builder.setNegativeButton("No", (DialogInterface.OnClickListener) (dialog, which) -> {
                    dialog.cancel();
                });

                AlertDialog alertDialog = builder.create();
                alertDialog.show();
            }
        });

        edit_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(holder.itemView.getContext(), EditarUsuarioActivity.class);

                Bundle bundle = new Bundle();
                bundle.putInt("id", usuario.getIdUsuario());
                i.putExtras(bundle);

                holder.itemView.getContext().startActivity(i);
            }
        });

    }

    @Override
    public int getItemCount() {
        return mUsuarios.size();
    }

    public void removeItem(int position) {
        mUsuarios.remove(position);
        notifyItemRemoved(position);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public TextView nombre_usuario;
        public Button del_user_button;
        public Button edit_user_button;

        public ViewHolder(View itemView) {
            super(itemView);

            nombre_usuario = (TextView) itemView.findViewById(R.id.nombre_usuario);
            del_user_button = (Button) itemView.findViewById(R.id.del_user_button);
            edit_user_button = (Button) itemView.findViewById(R.id.edit_user_button);
        }
    }
}
