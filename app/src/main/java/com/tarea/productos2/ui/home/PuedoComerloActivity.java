package com.tarea.productos2.ui.home;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.tarea.productos2.R;
import com.tarea.productos2.Utiles.Enums;
import com.tarea.productos2.database.DatabaseHelper;
import com.tarea.productos2.database.models.Ingrediente;
import com.tarea.productos2.ui.GestionarListas.AddItemListaCompraActivity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PuedoComerloActivity extends AppCompatActivity {

    private static final int tomar_foto_id = 123;
    Spinner alimentoComprobarSpinner;
    Button comprobarButton;

    ArrayList<String> ingredientesFrescos;
    HashMap<String ,Ingrediente> hmIngredientes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_puedo_comerlo);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        getSupportActionBar().setTitle("Comprobar alimento");

        // inicializar DatbaseHelper para manejo de la base de datos
        DatabaseHelper helper = new DatabaseHelper(this);

        alimentoComprobarSpinner = findViewById(R.id.alimentoComprobarSpinner);
        comprobarButton = findViewById(R.id.comprobarButton);

        List<Ingrediente> ingredientes = helper.getAlIngredientes();
        ingredientesFrescos = new ArrayList<>();
        hmIngredientes = new HashMap<String,Ingrediente>();

        for (Ingrediente ing :
                ingredientes) {
            if(ing.getTipoAlimento().equals(Enums.TipoAlimento.Frescos)) {
                ingredientesFrescos.add(ing.getNombreIngrediente());
                hmIngredientes.put(ing.getNombreIngrediente(),ing);
            }
        }

        ArrayAdapter<CharSequence> adapterTipoAlimento = new ArrayAdapter(this,
                                                                android.R.layout.simple_spinner_item,
                                                                ingredientesFrescos);
        adapterTipoAlimento.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        alimentoComprobarSpinner.setAdapter(adapterTipoAlimento);

        comprobarButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent camera_intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                startActivityForResult(camera_intent, tomar_foto_id);
            }
        });
    }

    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == tomar_foto_id) {
            Bitmap photo1 = (Bitmap) data.getExtras().get("data");
            int valorImagen = calcularUmbralImage(photo1);
            Ingrediente ingSeleccionado = hmIngredientes.get(alimentoComprobarSpinner.getSelectedItem().toString());

            if(valorImagen > ingSeleccionado.getUmbralMalEstado())
                Toast.makeText(PuedoComerloActivity.this, "Este producto está en buen estado, puede comerlo.", Toast.LENGTH_LONG).show();
            else {
                Toast.makeText(PuedoComerloActivity.this, "Este producto está en mal estado, no lo coma.", Toast.LENGTH_LONG).show();
            }
        }

    }

    private int calcularUmbralImage(final Bitmap bitmap)
    {
        int umbral = 0;

        int width, height;
        height = bitmap.getHeight();
        width = bitmap.getWidth();
        Bitmap bmpGrayscale = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bmpGrayscale);
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0);
        ColorMatrixColorFilter colorMatrixFilter = new ColorMatrixColorFilter(colorMatrix);
        paint.setColorFilter(colorMatrixFilter);
        canvas.drawBitmap(bitmap, 0, 0, paint);
        for (int i = 0; i < bmpGrayscale.getWidth(); i++) {
            for (int j = 0; j < bmpGrayscale.getHeight(); j++) {
                umbral += Color.red(bmpGrayscale.getPixel(i,j));
            }
        }
        return umbral;
    }
}