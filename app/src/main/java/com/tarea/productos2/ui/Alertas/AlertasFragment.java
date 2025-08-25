package com.tarea.productos2.ui.Alertas;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.tarea.productos2.Adapters.AlertasAdapter;
import com.tarea.productos2.Adapters.IngredientesAdapter;
import com.tarea.productos2.R;
import com.tarea.productos2.Utiles.Enums;
import com.tarea.productos2.database.DatabaseHelper;
import com.tarea.productos2.database.models.Alertas;
import com.tarea.productos2.database.models.Ingrediente;
import com.tarea.productos2.database.models.IngredienteUsuario;
import com.tarea.productos2.databinding.FragmentAlertasBinding;
import com.tarea.productos2.databinding.FragmentHomeBinding;
import com.tarea.productos2.ui.home.PuedoComerloActivity;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class AlertasFragment extends Fragment {

    public static final String SHARED_PREFS = "shared_prefs";
    public static final String ID_KEY = "id_key";
    SharedPreferences sharedpreferences;
    private FragmentAlertasBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentAlertasBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        // cambiar el titulo del ActionBar desde el Fragment actual
        ActionBar actionBar = ((AppCompatActivity) getContext()).getSupportActionBar();
        actionBar.setTitle("Alertas de caducidad");

        sharedpreferences = root.getContext().getSharedPreferences(SHARED_PREFS, Context.MODE_PRIVATE);
        int idUsuario = sharedpreferences.getInt(ID_KEY, 0);

        // inicializar DatbaseHelper para manejo de la base de datos
        DatabaseHelper helper = new DatabaseHelper(root.getContext());

        ArrayList<AlertaUsuarioModel> alertasUsuario = new ArrayList<>();

        //obtener todos los alimentos del usuario
        List<IngredienteUsuario> alimmentosUser = helper.getIngredienteUsuarioPorUsuario(idUsuario);
        for (IngredienteUsuario alimmento: alimmentosUser) {

            SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
            Date fechaCaducidad = null;
            try {
                fechaCaducidad = format.parse(alimmento.getFechaCaducidad());
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }

            Date fechaActual = new Date();

            //comprobar la diferencia de dias entre la fecha actual y la fecha de caducidad del alimento
            long diferenciaFechas = Math.abs(fechaCaducidad.getTime() - fechaActual.getTime());
            long diferenciaEnDias = TimeUnit.DAYS.convert(diferenciaFechas, TimeUnit.MILLISECONDS);

            if(diferenciaEnDias < 10)
            {
                List<Alertas> alertas = helper.getAlertasPorUsuario(idUsuario);
                if(alertas.size()==0)
                {
                    Ingrediente ing = helper.getIngredienteById(alimmento.getIdIngrediente());
                    helper.insertALerta(idUsuario,alimmento.getIdIngredienteUsuario(),ing.getNombreIngrediente(),alimmento.getFechaCaducidad(),format.format(fechaActual),0);
                }
                else if(alertas.stream().anyMatch( (a) -> a.getIdIngredienteUsuario() != alimmento.getIdIngredienteUsuario()))
                {
                    Ingrediente ing = helper.getIngredienteById(alimmento.getIdIngrediente());
                    helper.insertALerta(idUsuario,alimmento.getIdIngredienteUsuario(),ing.getNombreIngrediente(),alimmento.getFechaCaducidad(),format.format(fechaActual),0);
                }
            }
        }

        //llenar el modelo de las alertas que se va a mostrar
        List<Alertas> alertas = helper.getAlertasPorUsuario(idUsuario);
        for (Alertas alerta: alertas) {
            if(alerta.getLeido() == 0)
                alertasUsuario.add(new AlertaUsuarioModel(alerta.getIdAlerta(),alerta.getFechaNotificacion(),alerta.getNombreIngrediente(),alerta.getFechaCaducidad()));
        }


        RecyclerView rvIAlertas = (RecyclerView) root.findViewById(R.id.alertas_recicler_view);

        AlertasAdapter adapter = new AlertasAdapter(alertasUsuario);
        rvIAlertas.setAdapter(adapter);
        rvIAlertas.setLayoutManager(new LinearLayoutManager(root.getContext()));


        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}