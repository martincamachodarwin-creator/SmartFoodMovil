package com.tarea.productos2.ui.GestionarUsuarios;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.tarea.productos2.Adapters.UsuariosAdapter;
import com.tarea.productos2.R;
import com.tarea.productos2.database.DatabaseHelper;
import com.tarea.productos2.database.models.Usuario;
import com.tarea.productos2.databinding.FragmentGestionarUsuariosBinding;

import java.util.ArrayList;

public class GestionarUsuariosFragment extends Fragment {

    ArrayList<Usuario> usuarios;
    private FragmentGestionarUsuariosBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentGestionarUsuariosBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        // inicializar DatbaseHelper para manejo de la base de datos
        DatabaseHelper helper = new DatabaseHelper(root.getContext());

        // cambiar el titulo del ActionBar desde el Fragment actual
        ActionBar actionBar = ((AppCompatActivity) getContext()).getSupportActionBar();
        actionBar.setTitle("Gestionar usuarios");

        RecyclerView rvUsuarios = (RecyclerView) root.findViewById(R.id.lista_usuarios_recicler_view);

        usuarios = (ArrayList<Usuario>) helper.getAllUsuarios();
        UsuariosAdapter adapter = new UsuariosAdapter(usuarios);
        rvUsuarios.setAdapter(adapter);
        rvUsuarios.setLayoutManager(new LinearLayoutManager(root.getContext()));

        return root;
    }



    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}