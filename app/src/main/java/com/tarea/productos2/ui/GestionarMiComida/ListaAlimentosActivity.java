package com.tarea.productos2.ui.GestionarMiComida;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.tarea.productos2.Adapters.ListaAlimentoAdapter;
import com.tarea.productos2.Adapters.UsuariosAdapter;
import com.tarea.productos2.R;
import com.tarea.productos2.database.DatabaseHelper;
import com.tarea.productos2.database.models.Ingrediente;
import com.tarea.productos2.database.models.IngredienteUsuario;
import com.tarea.productos2.database.models.Usuario;

import java.util.ArrayList;
import java.util.List;

public class ListaAlimentosActivity extends AppCompatActivity {

    public static final String SHARED_PREFS = "shared_prefs";
    public static final String ID_KEY = "id_key";
    SharedPreferences sharedpreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_alimentos);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        Bundle bundle = getIntent().getExtras();
        String ubicacion = bundle.getString("ubicacion");

        getSupportActionBar().setTitle("Listado de alimentos en " + ubicacion);

        // inicializar DatbaseHelper para manejo de la base de datos
        DatabaseHelper helper = new DatabaseHelper(this);

        sharedpreferences = getSharedPreferences(SHARED_PREFS, Context.MODE_PRIVATE);
        int idUsuario = sharedpreferences.getInt(ID_KEY, 0);


        List<IngredienteUsuario> alimentos = helper.getIngredienteUsuarioPorUsuario(idUsuario);
        ArrayList<AlimentoUsuarioModel> alimentosUbicacion = new ArrayList<>();
        for (IngredienteUsuario alimento: alimentos)
        {
            if(alimento.getUbicacion().equals(ubicacion))
            {
                Ingrediente ing = helper.getIngredienteById(alimento.getIdIngrediente());

                alimentosUbicacion.add(new AlimentoUsuarioModel(ing.getNombreIngrediente(), alimento.getCantidad(),alimento.getUnidad()));
            }
        }

        RecyclerView rvAliments = (RecyclerView) findViewById(R.id.lista_alimentos_recicler_view);

        ListaAlimentoAdapter adapter = new ListaAlimentoAdapter(alimentosUbicacion);
        rvAliments.setAdapter(adapter);
        rvAliments.setLayoutManager(new LinearLayoutManager(ListaAlimentosActivity.this));

    }
}