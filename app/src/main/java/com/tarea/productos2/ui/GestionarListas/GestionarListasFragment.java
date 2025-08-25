package com.tarea.productos2.ui.GestionarListas;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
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

import com.tarea.productos2.Adapters.ListaComprasAdapter;
import com.tarea.productos2.Adapters.UsuariosAdapter;
import com.tarea.productos2.R;
import com.tarea.productos2.database.DatabaseHelper;
import com.tarea.productos2.database.models.ListaCompra;
import com.tarea.productos2.database.models.Usuario;
import com.tarea.productos2.databinding.FragmentListaComprasBinding;
import com.tarea.productos2.ui.GestionarIngredientes.AddIngredienteActivity;

import java.util.ArrayList;

public class GestionarListasFragment extends Fragment {

    ArrayList<ListaCompra> listaCompras;

    public static final String SHARED_PREFS = "shared_prefs";
    public static final String ID_KEY = "id_key";
    SharedPreferences sharedpreferences;

    Button button_add_lista_compra;

    private FragmentListaComprasBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentListaComprasBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        sharedpreferences = root.getContext().getSharedPreferences(SHARED_PREFS, Context.MODE_PRIVATE);
        int idUsuario = sharedpreferences.getInt(ID_KEY, 0);

        // inicializar DatbaseHelper para manejo de la base de datos
        DatabaseHelper helper = new DatabaseHelper(root.getContext());

        // cambiar el titulo del ActionBar desde el Fragment actual
        ActionBar actionBar = ((AppCompatActivity) getContext()).getSupportActionBar();
        actionBar.setTitle("Listas de compras");

        button_add_lista_compra = root.findViewById(R.id.button_add_lista_compra);
        button_add_lista_compra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(root.getContext(), AddListaCompraActivity.class));
            }
        });

        RecyclerView rvListaCompras = (RecyclerView) root.findViewById(R.id.lista_compras_recicler_view);

        listaCompras = (ArrayList<ListaCompra>) helper.getAllListaCompraPorUsuario(idUsuario);
        ListaComprasAdapter adapter = new ListaComprasAdapter(listaCompras);
        rvListaCompras.setAdapter(adapter);
        rvListaCompras.setLayoutManager(new LinearLayoutManager(root.getContext()));


        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}