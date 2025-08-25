package com.tarea.productos2.ui.GestionarListas;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.tarea.productos2.MainActivity;
import com.tarea.productos2.R;
import com.tarea.productos2.UsuarioMainActivity;
import com.tarea.productos2.database.DatabaseHelper;
import com.tarea.productos2.ui.GestionarIngredientes.AddIngredienteActivity;

public class AddListaCompraActivity extends AppCompatActivity {

    public static final String SHARED_PREFS = "shared_prefs";
    public static final String ID_KEY = "id_key";
    SharedPreferences sharedpreferences;
    EditText editTextNombreLista;
    Button buttonGuardarLista;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_lista_compra);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        getSupportActionBar().setTitle("Crear nueva lista");

        sharedpreferences = getSharedPreferences(SHARED_PREFS, Context.MODE_PRIVATE);
        int idUsuario = sharedpreferences.getInt(ID_KEY, 0);

        // inicializar DatbaseHelper para manejo de la base de datos
        DatabaseHelper helper = new DatabaseHelper(this);

        editTextNombreLista = findViewById(R.id.editTextNombreLista);
        buttonGuardarLista = findViewById(R.id.buttonGuardarLista);

        buttonGuardarLista.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (editTextNombreLista.getText().toString().trim() == "" ) {
                    Toast.makeText(AddListaCompraActivity.this, "Debe insertar un nombre a la lista.", Toast.LENGTH_LONG).show();
                } else {
                    helper.InsertListaCompra(editTextNombreLista.getText().toString().trim(),
                            idUsuario
                    );

                    Toast.makeText(AddListaCompraActivity.this, "La lista se ha creado correctamente.", Toast.LENGTH_LONG).show();
                    startActivity(new Intent(AddListaCompraActivity.this, UsuarioMainActivity.class));
                }
            }
        });

    }
}