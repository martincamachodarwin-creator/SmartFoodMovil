package com.tarea.productos2;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.tarea.productos2.Utiles.Enums;
import com.tarea.productos2.database.DatabaseHelper;
import com.tarea.productos2.database.models.Usuario;
import com.tarea.productos2.databinding.ActivityMainBinding;

import java.sql.Date;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    public static final String SHARED_PREFS = "shared_prefs";
    SharedPreferences sharedpreferences;
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        sharedpreferences = getSharedPreferences(SHARED_PREFS, Context.MODE_PRIVATE);

        BottomNavigationView navView = findViewById(R.id.nav_view_admin);
        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.
        AppBarConfiguration appBarConfiguration = new AppBarConfiguration.Builder(
                R.id.navigation_gestionar_usuarios, R.id.navigation_gestionar_ingredientes)
                .build();
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_activity_main);
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
        NavigationUI.setupWithNavController(binding.navViewAdmin, navController);

        // inicializar DatbaseHelper para manejo de la base de datos
        DatabaseHelper helper = new DatabaseHelper(this);

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.action_bar_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item ) {

        if (item.getItemId() == R.id.mi_perfil) {
            Intent i = new Intent(MainActivity.this, MiPerfilActivity.class);
            startActivity(i);
        }
        else if (item.getItemId() == R.id.cambiar_idioma) {
            Toast.makeText(this, "Refresh Clicked", Toast.LENGTH_SHORT).show();
        }
        else if (item.getItemId() == R.id.notificaciones) {
            Toast.makeText(this, "Copy Clicked", Toast.LENGTH_SHORT).show();
        }
        else if (item.getItemId() == R.id.cerrar_sesion) {
            SharedPreferences.Editor editor = sharedpreferences.edit();

            // limpiar datos de sesion guardados en SharedPreferences
            editor.clear();
            editor.apply();

            Intent i = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(i);
            Toast.makeText(this, "Sesión cerrada correctamente.", Toast.LENGTH_SHORT).show();
            finish();
        }

        return super.onOptionsItemSelected(item);
    }
}