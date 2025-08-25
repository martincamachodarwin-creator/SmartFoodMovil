package com.tarea.productos2;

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

import com.tarea.productos2.Administrador.EditarUsuarioActivity;
import com.tarea.productos2.Utiles.Enums;
import com.tarea.productos2.database.DatabaseHelper;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class RegisterUserActivity extends AppCompatActivity {

    private EditText editTextName, editTextDate, editTextCorreo, editTextPassword;
    private Spinner sexoSpinner;
    private Button buttonCrear, buttonRegresar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register_user);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // inicializar DatbaseHelper para manejo de la base de datos
        DatabaseHelper helper = new DatabaseHelper(this);


        editTextName = findViewById(R.id.editTextName);
        editTextDate = findViewById(R.id.editTextDate);
        editTextCorreo = findViewById(R.id.editTextCorreo);
        editTextPassword = findViewById(R.id.editTextPassword);

        sexoSpinner = (Spinner) findViewById(R.id.sexoSpinner);
        buttonCrear = findViewById(R.id.buttonCrear);
        buttonRegresar = findViewById(R.id.buttonRegresar);

        // llenar spinner con los sexos a partir del arreglo de sexos en el fichero de recursos strings.xml
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.sexo_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sexoSpinner.setAdapter(adapter);


        buttonRegresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(RegisterUserActivity.this,LoginActivity.class));
            }
        });

        buttonCrear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
                try {
                    Date date = format.parse(editTextDate.getText().toString());

                } catch (ParseException e) {
                    Toast.makeText(RegisterUserActivity.this, "Las fechas deben estar en el formato: dd/MM/yyyy.", Toast.LENGTH_LONG).show();
                    return;
                }

                if(editTextName.getText().toString().trim() == ""
                    || editTextDate.getText().toString().trim() == ""
                    || editTextCorreo.getText().toString().trim() == ""
                    || editTextPassword.getText().toString().trim() == "")
                {
                    Toast.makeText(RegisterUserActivity.this, "Debe llenar todos los campos.", Toast.LENGTH_LONG).show();
                }
                else {
                    long idUsuario = helper.InsertUsuario(editTextName.getText().toString(),
                                        editTextDate.getText().toString().trim(),
                                        sexoSpinner.getSelectedItem().toString(),
                                        editTextCorreo.getText().toString().trim(),
                                        editTextPassword.getText().toString().trim(),
                                        Enums.Roles.Usuario);
                    helper.InsertListaCompra("Mi cesta", (int) idUsuario);

                    Toast.makeText(RegisterUserActivity.this, "Usuario registrado correctamente.", Toast.LENGTH_LONG).show();
                    startActivity(new Intent(RegisterUserActivity.this,LoginActivity.class));
                }

            }
        });

    }
}