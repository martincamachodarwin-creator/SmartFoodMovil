package com.tarea.productos2.ui.GestionarMiComida;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.tarea.productos2.R;
import com.tarea.productos2.Utiles.Enums;

public class DespensaActivity extends AppCompatActivity {

    Button buttonPan, buttonGrasas, buttonCarnes, buttonFrutas, buttonLacteos, buttonVerduras;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_despensa);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        getSupportActionBar().setTitle("Despensa");

        buttonPan = findViewById(R.id.buttonPan);
        buttonGrasas = findViewById(R.id.buttonGrasas);
        buttonCarnes = findViewById(R.id.buttonCarnes);
        buttonFrutas = findViewById(R.id.buttonFrutas);
        buttonLacteos = findViewById(R.id.buttonLacteos);
        buttonVerduras = findViewById(R.id.buttonVerduras);

        buttonPan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(DespensaActivity.this, ListaAlimentoDespensaActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("categoria", Enums.Categoria.pan);
                i.putExtras(bundle);
                startActivity(i);
            }
        });

        buttonGrasas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(DespensaActivity.this, ListaAlimentoDespensaActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("categoria", Enums.Categoria.grassas);
                i.putExtras(bundle);
                startActivity(i);
            }
        });

        buttonCarnes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(DespensaActivity.this, ListaAlimentoDespensaActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("categoria", Enums.Categoria.carnes);
                i.putExtras(bundle);
                startActivity(i);
            }
        });

        buttonFrutas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(DespensaActivity.this, ListaAlimentoDespensaActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("categoria", Enums.Categoria.frutas);
                i.putExtras(bundle);
                startActivity(i);
            }
        });
        buttonLacteos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(DespensaActivity.this, ListaAlimentoDespensaActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("categoria", Enums.Categoria.lacteos);
                i.putExtras(bundle);
                startActivity(i);
            }
        });
        buttonVerduras.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(DespensaActivity.this, ListaAlimentoDespensaActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("categoria", Enums.Categoria.verduras);
                i.putExtras(bundle);
                startActivity(i);
            }
        });
    }
}