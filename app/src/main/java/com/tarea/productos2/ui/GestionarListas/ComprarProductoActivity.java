package com.tarea.productos2.ui.GestionarListas;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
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

import com.tarea.productos2.Administrador.EditarUsuarioActivity;
import com.tarea.productos2.R;
import com.tarea.productos2.database.DatabaseHelper;
import com.tarea.productos2.database.models.ItemListaCompra;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ComprarProductoActivity extends AppCompatActivity {

    public static final String SHARED_PREFS = "shared_prefs";
    public static final String ID_KEY = "id_key";
    SharedPreferences sharedpreferences;
    EditText editTextFechaCaducidad;
    Spinner ubicacionSpinner;
    Button buttonRealizarCompra;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_comprar_producto);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        getSupportActionBar().setTitle("Comprar producto");

        sharedpreferences = getSharedPreferences(SHARED_PREFS, Context.MODE_PRIVATE);
        int idUsuario = sharedpreferences.getInt(ID_KEY, 0);

        // obtener el id del ingrediente a comprar
        Bundle bundle = getIntent().getExtras();
        int idItemLista = bundle.getInt("id");

        // inicializar DatbaseHelper para manejo de la base de datos
        DatabaseHelper helper = new DatabaseHelper(this);

        editTextFechaCaducidad = findViewById(R.id.editTextFechaCaducidad);
        ubicacionSpinner = findViewById(R.id.ubicacionSpinner);
        buttonRealizarCompra = findViewById(R.id.buttonRealizarCompra);

        // llenar spinners de los arreglos en el fichero de recursos strings.xml
        ArrayAdapter<CharSequence> adapterUbicaicon = ArrayAdapter.createFromResource(
                this, R.array.ubicacion_array, android.R.layout.simple_spinner_item);
        adapterUbicaicon.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        ubicacionSpinner.setAdapter(adapterUbicaicon);

        buttonRealizarCompra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
                try {
                    Date date = format.parse(editTextFechaCaducidad.getText().toString());

                } catch (ParseException e) {
                    Toast.makeText(ComprarProductoActivity.this, "Las fechas deben estar en el formato: dd/MM/yyyy.", Toast.LENGTH_LONG).show();
                    return;
                }

                ItemListaCompra itemListaCompra = helper.getItemListaCompraById(idItemLista);

                helper.InsertIngredienteUsuario(itemListaCompra.getIdIngrediente()
                                                , idUsuario
                                                , editTextFechaCaducidad.getText().toString().trim()
                                                , itemListaCompra.getCantidad()
                                                , itemListaCompra.getUnidad()
                                                , ubicacionSpinner.getSelectedItem().toString());

                itemListaCompra.setComprado(1);
                helper.updateItemListaCompra(itemListaCompra);

                Intent i = new Intent(ComprarProductoActivity.this, VerListaActivity.class);

                Bundle bundle = new Bundle();
                bundle.putInt("id", itemListaCompra.getIdListaCompra());
                i.putExtras(bundle);

                startActivity(i);

            }
        });

    }
}