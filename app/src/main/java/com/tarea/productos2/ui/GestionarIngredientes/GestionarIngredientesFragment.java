package com.tarea.productos2.ui.GestionarIngredientes;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.tarea.productos2.Adapters.IngredientesAdapter;
import com.tarea.productos2.LoginActivity;
import com.tarea.productos2.MainActivity;
import com.tarea.productos2.R;
import com.tarea.productos2.database.DatabaseHelper;
import com.tarea.productos2.database.models.Ingrediente;
import com.tarea.productos2.database.models.Usuario;
import com.tarea.productos2.databinding.FragmentGestionarIngredientesBinding;


import java.util.ArrayList;

public class GestionarIngredientesFragment extends Fragment {

    ArrayList<Ingrediente> ingredientes;
    private FragmentGestionarIngredientesBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentGestionarIngredientesBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        // inicializar DatbaseHelper para manejo de la base de datos
        DatabaseHelper helper = new DatabaseHelper(root.getContext());

        // cambiar el titulo del ActionBar desde el Fragment actual
        ActionBar actionBar = ((AppCompatActivity) getContext()).getSupportActionBar();
        actionBar.setTitle("Gestionar ingredientes");

        RecyclerView rvInngredientes = (RecyclerView) root.findViewById(R.id.lista_ingredientes_recicler_view);

        ingredientes = (ArrayList<Ingrediente>) helper.getAlIngredientes();
        IngredientesAdapter adapter = new IngredientesAdapter(ingredientes);
        rvInngredientes.setAdapter(adapter);
        rvInngredientes.setLayoutManager(new LinearLayoutManager(root.getContext()));

        Button add_button = (Button) root.findViewById(R.id.button_add_ingrediente);
        add_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(root.getContext(), AddIngredienteActivity.class));
            }
        });

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}