package com.tarea.productos2;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.tarea.productos2.Utiles.Enums;
import com.tarea.productos2.database.DatabaseHelper;
import com.tarea.productos2.database.models.Usuario;
import com.tarea.productos2.ui.GestionarListas.VerListaActivity;

public class MiPerfilActivity extends AppCompatActivity {

    public static final String SHARED_PREFS = "shared_prefs";
    public static final String ID_KEY = "id_key";
    SharedPreferences sharedpreferences;
    int idUsuario;
    Usuario usuario;
    private EditText editTextName, editTextDate, editTextSexo, editTextCorreo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mi_perfil);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        getSupportActionBar().setTitle("Mi perfil");

        sharedpreferences = getSharedPreferences(SHARED_PREFS, Context.MODE_PRIVATE);
        idUsuario = sharedpreferences.getInt(ID_KEY, 0);

        editTextName = findViewById(R.id.editTextName);
        editTextDate = findViewById(R.id.editTextDate);
        editTextSexo = findViewById(R.id.editTextSexo);
        editTextCorreo = findViewById(R.id.editTextCorreo);

        editTextName.setEnabled(false);
        editTextDate.setEnabled(false);
        editTextSexo.setEnabled(false);
        editTextCorreo.setEnabled(false);

        // inicializar DatbaseHelper para manejo de la base de datos
        DatabaseHelper helper = new DatabaseHelper(this);

        usuario = helper.getUsuarioById(idUsuario);

        editTextName.setText(usuario.getNombre());
        editTextDate.setText(usuario.getFechaNacimiento());
        editTextSexo.setText(usuario.getGenero());
        editTextCorreo.setText(usuario.getCorreo());

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        if(usuario.getTipoUsuario().equals(Enums.Roles.Usuario)) {
            Intent i = new Intent(MiPerfilActivity.this, UsuarioMainActivity.class);
            startActivity(i);
        }
        else {
            Intent i = new Intent(MiPerfilActivity.this, MainActivity.class);
            startActivity(i);
        }
    }
}