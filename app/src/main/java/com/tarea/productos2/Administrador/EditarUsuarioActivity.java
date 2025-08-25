package com.tarea.productos2.Administrador;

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

import com.tarea.productos2.LoginActivity;
import com.tarea.productos2.MainActivity;
import com.tarea.productos2.MiPerfilActivity;
import com.tarea.productos2.R;
import com.tarea.productos2.RegisterUserActivity;
import com.tarea.productos2.UsuarioMainActivity;
import com.tarea.productos2.Utiles.Enums;
import com.tarea.productos2.database.DatabaseHelper;
import com.tarea.productos2.database.models.Usuario;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class EditarUsuarioActivity extends AppCompatActivity {

    private EditText editar_usuarioTextName, editar_usuarioTextDate, editar_usuarioTextCorreo;
    private Spinner editar_usuarioSexoSpinner;
    private Button buttonActualizarUsuario;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_editar_usuario);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        getSupportActionBar().setTitle("Editar usuario");

        // inicializar DatbaseHelper para manejo de la base de datos
        DatabaseHelper helper = new DatabaseHelper(this);


        editar_usuarioTextName = findViewById(R.id.editar_usuarioTextName);
        editar_usuarioTextDate = findViewById(R.id.editar_usuarioTextDate);
        editar_usuarioTextCorreo = findViewById(R.id.editar_usuarioTextCorreo);

        editar_usuarioSexoSpinner = (Spinner) findViewById(R.id.editar_usuarioSexoSpinner);

        buttonActualizarUsuario = findViewById(R.id.buttonActualizarUsuario);

        // llenar spinner con los sexos a partir del arreglo de sexos en el fichero de recursos strings.xml
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.sexo_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        editar_usuarioSexoSpinner.setAdapter(adapter);

        // obtener el id del usuario seleccionado
        Bundle bundle = getIntent().getExtras();
        int id = bundle.getInt("id");

        Usuario usuario = helper.getUsuarioById(id);

        editar_usuarioTextName.setText(usuario.getNombre());
        editar_usuarioTextDate.setText(usuario.getFechaNacimiento());
        editar_usuarioTextCorreo.setText(usuario.getCorreo());
        int pos_sexo = 0;
        if(usuario.getGenero() == Enums.Genero.Masculino)
            pos_sexo = 1;
        else
            pos_sexo = 0;
        editar_usuarioSexoSpinner.setSelection(pos_sexo);

        buttonActualizarUsuario.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
                try {
                    Date date = format.parse(editar_usuarioTextDate.getText().toString());

                } catch (ParseException e) {
                    Toast.makeText(EditarUsuarioActivity.this, "Las fechas deben estar en el formato: dd/MM/yyyy.", Toast.LENGTH_LONG).show();
                    return;
                }

                if(editar_usuarioTextName.getText().toString().trim() == ""
                        || editar_usuarioTextDate.getText().toString().trim() == ""
                        || editar_usuarioTextCorreo.getText().toString().trim() == "")
                {
                    Toast.makeText(EditarUsuarioActivity.this, "Debe llenar todos los campos.", Toast.LENGTH_LONG).show();
                }
                else {
                    usuario.setNombre(editar_usuarioTextName.getText().toString().trim());
                    usuario.setCorreo(editar_usuarioTextCorreo.getText().toString().trim());
                    usuario.setFechaNacimiento(editar_usuarioTextDate.getText().toString().trim());
                    usuario.setGenero(editar_usuarioSexoSpinner.getSelectedItem().toString().trim());

                    helper.updateUsuario(usuario);

                    Toast.makeText(EditarUsuarioActivity.this, "Usuario actualizado correctamente.", Toast.LENGTH_LONG).show();
                    startActivity(new Intent(EditarUsuarioActivity.this, MainActivity.class));
                }
            }
        });
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
            Intent i = new Intent(EditarUsuarioActivity.this, MainActivity.class);
            startActivity(i);
    }
}