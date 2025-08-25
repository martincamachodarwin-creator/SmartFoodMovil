package com.tarea.productos2.ui.GestionarIngredientes;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaScannerConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.tarea.productos2.Administrador.EditarUsuarioActivity;
import com.tarea.productos2.MainActivity;
import com.tarea.productos2.R;
import com.tarea.productos2.database.DatabaseHelper;
import com.tarea.productos2.database.models.Ingrediente;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class AddIngredienteActivity extends AppCompatActivity {

    private static final int pic_buen_estado_id = 123;
    private static final int pic_mal_estado_id = 124;

    private EditText editTextNameIngrediente;
    private ImageView buen_estado_image, mal_estado_image;
    private Spinner tipoAlimentoSpinner, categoriaSpinner;
    private Button buttonBuenEstado, buttonMalEstado, buttonCrearAlimento;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_ingrediente);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        getSupportActionBar().setTitle("Añadir producto");

        // inicializar DatbaseHelper para manejo de la base de datos
        DatabaseHelper helper = new DatabaseHelper(this);


        editTextNameIngrediente = findViewById(R.id.editTextNameIngrediente);

        tipoAlimentoSpinner = (Spinner) findViewById(R.id.tipoAlimentoSpinner);
        categoriaSpinner = (Spinner) findViewById(R.id.categoriaSpinner);

        buttonBuenEstado = findViewById(R.id.buttonBuenEstado);
        buen_estado_image = findViewById(R.id.buen_estado_image);

        buttonMalEstado = findViewById(R.id.buttonMalEstado);
        mal_estado_image = findViewById(R.id.mal_estado_image);

        buttonCrearAlimento = findViewById(R.id.buttonCrearAlimento);

        // llenar spinners de los arreglos en el fichero de recursos strings.xml
        ArrayAdapter<CharSequence> adapterTipoAlimento = ArrayAdapter.createFromResource(
                this, R.array.tipo_alimento_array, android.R.layout.simple_spinner_item);
        adapterTipoAlimento.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        tipoAlimentoSpinner.setAdapter(adapterTipoAlimento);

        ArrayAdapter<CharSequence> adapterCategoria = ArrayAdapter.createFromResource(
                this, R.array.categoria_array, android.R.layout.simple_spinner_item);
        adapterCategoria.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categoriaSpinner.setAdapter(adapterCategoria);

        buttonBuenEstado.setOnClickListener(v -> {
            Intent camera_intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivityForResult(camera_intent, pic_buen_estado_id);
        });

        buttonMalEstado.setOnClickListener(v -> {
            Intent camera_intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivityForResult(camera_intent, pic_mal_estado_id);
        });

        buttonCrearAlimento.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                BitmapDrawable bitmapDrawableBuenEstado = (BitmapDrawable) buen_estado_image.getDrawable();
                //String pathBuenEstado = saveImageBitmap(bitmapDrawableBuenEstado.getBitmap());

                BitmapDrawable bitmapDrawableMalEstado = (BitmapDrawable) mal_estado_image.getDrawable();
                //String pathMalEstado = saveImageBitmap(bitmapDrawableMalEstado.getBitmap());

                int umbralBuenEstado = calcularUmbralImage(bitmapDrawableBuenEstado.getBitmap());
                int umbralMalEstado = calcularUmbralImage(bitmapDrawableMalEstado.getBitmap());

                helper.InsertIngrediente(editTextNameIngrediente.getText().toString().trim(),
                        tipoAlimentoSpinner.getSelectedItem().toString(),
                        categoriaSpinner.getSelectedItem().toString(),
                        "",
                        "",
                        umbralBuenEstado,
                        umbralMalEstado
                        );

                Toast.makeText(AddIngredienteActivity.this, "El alimento se ha insertado correctamente.", Toast.LENGTH_LONG).show();
                startActivity(new Intent(AddIngredienteActivity.this, MainActivity.class));
            }
        });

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

    private boolean isStoragePermissionGranted() {
        String TAG = "Storage Permission";
        if (Build.VERSION.SDK_INT >= 23) {
            if (this.checkSelfPermission(android.Manifest.permission.WRITE_EXTERNAL_STORAGE)
                    == PackageManager.PERMISSION_GRANTED) {
                Log.v(TAG, "Permission is granted");
                return true;
            } else {
                Log.v(TAG, "Permission is revoked");
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1);
                return false;
            }
        }
        else { //permission is automatically granted on sdk<23 upon installation
            Log.v(TAG,"Permission is granted");
            return true;
        }
    }

    private String saveImageBitmap(Bitmap image_bitmap) {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

        String root = Environment.getExternalStorageDirectory().toString();
        if (isStoragePermissionGranted()) { // check or ask permission
            File myDir = new File(root, "/saved_images");
            if (!myDir.exists()) {
                myDir.mkdirs();
            }
            String fname = "Image-" + timeStamp + ".jpg";
            File file = new File(myDir, fname);
            if (file.exists()) {
                file.delete();
            }
            try {
                file.createNewFile(); // if file already exists will do nothing
                FileOutputStream out = new FileOutputStream(file);
                image_bitmap.compress(Bitmap.CompressFormat.JPEG, 90, out);
                out.flush();
                out.close();

            } catch (Exception e) {
                e.printStackTrace();
            }

            MediaScannerConnection.scanFile(this, new String[]{file.toString()}, new String[]{file.getName()}, null);

            return file.getAbsolutePath();
        }
        return null;
    }

    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == pic_buen_estado_id) {
            Bitmap photo1 = (Bitmap) data.getExtras().get("data");
            buen_estado_image.setImageBitmap(photo1);
        }
        if (requestCode == pic_mal_estado_id) {
            Bitmap photo2 = (Bitmap) data.getExtras().get("data");
            mal_estado_image.setImageBitmap(photo2);
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent i = new Intent(AddIngredienteActivity.this, MainActivity.class);
        startActivity(i);
    }
}