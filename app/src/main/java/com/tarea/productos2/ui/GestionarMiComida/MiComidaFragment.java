package com.tarea.productos2.ui.GestionarMiComida;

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

import com.tarea.productos2.R;
import com.tarea.productos2.Utiles.Enums;
import com.tarea.productos2.databinding.FragmentMiComidaBinding;
import com.tarea.productos2.ui.GestionarListas.AddItemListaCompraActivity;
import com.tarea.productos2.ui.GestionarListas.VerListaActivity;

public class MiComidaFragment extends Fragment {

    private Button buttonDespensa,buttonNevera,buttonCongelador,buttonEncimera;
    private FragmentMiComidaBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentMiComidaBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        buttonDespensa = root.findViewById(R.id.buttonDespensa);
        buttonNevera = root.findViewById(R.id.buttonNevera);
        buttonCongelador = root.findViewById(R.id.buttonCongelador);
        buttonEncimera = root.findViewById(R.id.buttonEncimera);

        // cambiar el titulo del ActionBar desde el Fragment actual
        ActionBar actionBar = ((AppCompatActivity) getContext()).getSupportActionBar();
        actionBar.setTitle("Mi comida");

        buttonDespensa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(root.getContext(), DespensaActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("ubicacion", Enums.LugarDeAlmacenaje.Despensa);
                i.putExtras(bundle);
                startActivity(i);
            }
        });

        buttonCongelador.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(root.getContext(), ListaAlimentosActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("ubicacion", Enums.LugarDeAlmacenaje.Congelador);
                i.putExtras(bundle);
                startActivity(i);
            }
        });

        buttonNevera.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(root.getContext(), ListaAlimentosActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("ubicacion", Enums.LugarDeAlmacenaje.Nevera);
                i.putExtras(bundle);
                startActivity(i);
            }
        });

        buttonEncimera.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(root.getContext(), ListaAlimentosActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("ubicacion", Enums.LugarDeAlmacenaje.Encimera);
                i.putExtras(bundle);
                startActivity(i);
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