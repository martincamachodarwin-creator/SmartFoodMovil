package com.tarea.productos2.ui.GestionarListas;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.tarea.productos2.Adapters.ItemListaCompraAdapter;
import com.tarea.productos2.Adapters.UsuariosAdapter;
import com.tarea.productos2.MainActivity;
import com.tarea.productos2.R;
import com.tarea.productos2.UsuarioMainActivity;
import com.tarea.productos2.database.DatabaseHelper;
import com.tarea.productos2.database.models.ItemListaCompra;
import com.tarea.productos2.database.models.ListaCompra;
import com.tarea.productos2.database.models.Usuario;

import java.util.ArrayList;

public class VerListaActivity extends AppCompatActivity {

    Button button_add_item_lista_compra;
    ArrayList<ItemListaCompra> items;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ver_lista);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // inicializar DatbaseHelper para manejo de la base de datos
        DatabaseHelper helper = new DatabaseHelper(this);

        // obtener el id de la lista seleccionada
        Bundle bundle = getIntent().getExtras();
        int id = bundle.getInt("id");

        ListaCompra listaCompra = helper.getListaCompraById(id);

        getSupportActionBar().setTitle("Lista: " + listaCompra.getNombre());
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        button_add_item_lista_compra = findViewById(R.id.button_add_item_lista_compra);

        button_add_item_lista_compra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(VerListaActivity.this,AddItemListaCompraActivity.class);

                Bundle bundle = new Bundle();
                bundle.putInt("id", listaCompra.getIdListaCompra());
                i.putExtras(bundle);
                startActivity(i,bundle);
            }
        });

        RecyclerView rvProductos = (RecyclerView) findViewById(R.id.items_lista_compras_recicler_view);

        items = (ArrayList<ItemListaCompra>) helper.getAllListaCompraPorLista(listaCompra.getIdListaCompra());
        ItemListaCompraAdapter adapter = new ItemListaCompraAdapter(items);
        rvProductos.setAdapter(adapter);
        rvProductos.setLayoutManager(new LinearLayoutManager(VerListaActivity.this));
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent i = new Intent(VerListaActivity.this, UsuarioMainActivity.class);
        startActivity(i);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                Intent i = new Intent(VerListaActivity.this, UsuarioMainActivity.class);
                startActivity(i);
                return true;
        }
        return super.onOptionsItemSelected(item);
    }
}