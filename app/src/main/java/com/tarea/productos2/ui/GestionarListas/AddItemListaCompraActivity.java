package com.tarea.productos2.ui.GestionarListas;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.tarea.productos2.R;
import com.tarea.productos2.RegisterUserActivity;
import com.tarea.productos2.database.DatabaseHelper;
import com.tarea.productos2.database.models.Ingrediente;

import java.util.ArrayList;
import java.util.List;

public class AddItemListaCompraActivity extends AppCompatActivity {

    Spinner alimentoSpinner, unidadSpinner;
    EditText editTextCantidad;
    Button buttonGuardarItemLista;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_item_lista_compra);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // obtener el id de la lista seleccionada
        Bundle bundle = getIntent().getExtras();
        int idListaCompra = bundle.getInt("id");



        // inicializar DatbaseHelper para manejo de la base de datos
        DatabaseHelper helper = new DatabaseHelper(this);

        alimentoSpinner = findViewById(R.id.alimentoSpinner);
        unidadSpinner = findViewById(R.id.unidadSpinner);
        editTextCantidad = findViewById(R.id.editTextCantidad);
        buttonGuardarItemLista = findViewById(R.id.buttonGuardarItemLista);

        List<Ingrediente> ingredientes = helper.getAlIngredientes();
        ArrayList<String> ingredientesName = new ArrayList<>();
        for (Ingrediente ing: ingredientes) {
            ingredientesName.add(ing.getNombreIngrediente());
        }
        ArrayAdapter adapterAlimento = new ArrayAdapter(this,
                                                            android.R.layout.simple_spinner_item,
                                                            ingredientesName);
        alimentoSpinner.setAdapter(adapterAlimento);

        ArrayAdapter<CharSequence> adapterUnidad = ArrayAdapter.createFromResource(
                this, R.array.unidad_array, android.R.layout.simple_spinner_item);
        adapterUnidad.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        unidadSpinner.setAdapter(adapterUnidad);

        buttonGuardarItemLista.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (Integer.parseInt(editTextCantidad.getText().toString()) <= 0) {
                    Toast.makeText(AddItemListaCompraActivity.this, "Debe insertar una cantidad.", Toast.LENGTH_LONG).show();
                } else {
                    helper.InsertItemListaCompra(idListaCompra,
                            alimentoSpinner.getSelectedItemPosition() + 1,
                            Integer.parseInt(editTextCantidad.getText().toString()),
                            unidadSpinner.getSelectedItem().toString(),
                            0);

                    Intent i = new Intent(AddItemListaCompraActivity.this, VerListaActivity.class);

                    Bundle bundle = new Bundle();
                    bundle.putInt("id", idListaCompra);
                    i.putExtras(bundle);
                    Toast.makeText(AddItemListaCompraActivity.this, "Producto añadido correctamente.", Toast.LENGTH_SHORT).show();
                    startActivity(i);

                }
            }
        });
    }
}