package com.tarea.productos2;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.tarea.productos2.Utiles.Enums;
import com.tarea.productos2.database.DatabaseHelper;
import com.tarea.productos2.database.models.Usuario;

import java.util.List;

public class LoginActivity extends AppCompatActivity {

    public static final String SHARED_PREFS = "shared_prefs";
    public static final String EMAIL_KEY = "email_key";
    public static final String PASSWORD_KEY = "password_key";
    public static final String ROLE_KEY = "role_key";
    public static final String ID_KEY = "id_key";
    SharedPreferences sharedpreferences;
    String email, password, role;
    int id;
    private EditText editTextUsername, editTextPassword;
    private Button buttonLogin, buttonRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ActionBar actionBar = getSupportActionBar();
        actionBar.hide();

        sharedpreferences = getSharedPreferences(SHARED_PREFS, Context.MODE_PRIVATE);
        email = sharedpreferences.getString("EMAIL_KEY", null);
        password = sharedpreferences.getString("PASSWORD_KEY", null);
        role = sharedpreferences.getString("ROLE_KEY", null);
        id = sharedpreferences.getInt("ID_KEY", 0);

        // inicializar DatbaseHelper para manejo de la base de datos
        DatabaseHelper helper = new DatabaseHelper(this);

        // verificar que exista al menos un usuario administrador, en caso contrario crear uno
        List<Usuario> usuarios = helper.getAllUsuarios();
        if(!usuarios.stream().anyMatch( (u) -> u.getTipoUsuario().toUpperCase().equals(Enums.Roles.Administrador)))
        {
            helper.InsertUsuario("admin","12/12/1999",Enums.Genero.Masculino, "admin@admin.com","admin",Enums.Roles.Administrador);
        }


        editTextUsername = findViewById(R.id.editTextUsername);
        editTextPassword = findViewById(R.id.editTextPassword);
        buttonLogin = findViewById(R.id.buttonLogin);
        buttonRegister = findViewById(R.id.buttonRegister);

        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Usuario usuario = helper.getUsuarioByCorreo(editTextUsername.getText().toString());
                if(usuario == null){
                    Toast.makeText(LoginActivity.this, "Usuario incorrecto", Toast.LENGTH_SHORT).show();
                }
                else
                {
                    if(usuario.getContrasena().equals(editTextPassword.getText().toString()))
                    {
                        SharedPreferences.Editor editor = sharedpreferences.edit();
                        editor.putInt(ID_KEY, usuario.getIdUsuario());
                        editor.putString(EMAIL_KEY, usuario.getCorreo());
                        editor.putString(PASSWORD_KEY, usuario.getContrasena());
                        editor.putString(ROLE_KEY, usuario.getTipoUsuario());

                        // guardar datos de la sesión en SharedPreferences
                        editor.apply();
                        Toast.makeText(LoginActivity.this, "Sesión iniciada correctamente.", Toast.LENGTH_SHORT).show();
                        if(usuario.getTipoUsuario().equals(Enums.Roles.Administrador) )
                            startActivity(new Intent(LoginActivity.this,MainActivity.class));
                        else
                            startActivity(new Intent(LoginActivity.this, UsuarioMainActivity.class));
                    }
                    else {
                        Toast.makeText(LoginActivity.this, "Usuario incorrecto.", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        buttonRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LoginActivity.this,RegisterUserActivity.class));
            }
        });

    }

    @Override
    protected void onStart() {
        super.onStart();
        if (email != null && password != null) {
            Intent i = new Intent(LoginActivity.this, MainActivity.class);
            startActivity(i);
        }
    }
}