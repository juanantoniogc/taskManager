package com.example.taskmanager;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanager.adaptadores.SesionEstudioAdapter;
import com.example.taskmanager.crud.SesionEstudioDAO;
import com.example.taskmanager.crud.TareaDAO;
import com.example.taskmanager.entidades.SesionEstudio;
import com.example.taskmanager.entidades.Tarea;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class GestionarSesionEstudio extends AppCompatActivity {

    // Boton de volver
    private ImageView imageViewBack;

    // Spinner para elegir la tarea relacionada con la sesion
    private Spinner spinnerTareasSesion;

    // Campos del formulario
    private EditText editTextFechaSesion, editTextDuracionSesion, editTextResumenSesion;

    // Boton para guardar o actualizar
    private Button btnGuardarSesion;

    // Recycler donde se ven las sesiones
    private RecyclerView recyclerViewSesiones;

    // DAOs para trabajar con SQLite
    private SesionEstudioDAO sesionDAO;
    private TareaDAO tareaDAO;

    // Usuario actual
    private int usuarioId;

    // Lista de tareas para el spinner y lista de sesiones para el recycler
    private final List<Tarea> tareasSpinner = new ArrayList<>();
    private final List<SesionEstudio> listaSesiones = new ArrayList<>();

    private SesionEstudioAdapter adapter;

    // Si no es null significa que estamos editando una sesion
    private SesionEstudio sesionEnEdicion = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestionar_sesiones_estudio);

        // Se enlazan las vistas con el layout
        imageViewBack = findViewById(R.id.imageViewBack);
        spinnerTareasSesion = findViewById(R.id.spinnerTareasSesion);
        editTextFechaSesion = findViewById(R.id.editTextFechaSesion);
        editTextDuracionSesion = findViewById(R.id.editTextDuracionSesion);
        editTextResumenSesion = findViewById(R.id.editTextResumenSesion);
        btnGuardarSesion = findViewById(R.id.btnGuardarSesion);
        recyclerViewSesiones = findViewById(R.id.recyclerViewSesiones);

        // Accion para volver
        imageViewBack.setOnClickListener(v -> finish());

        // Se crean los DAOs
        sesionDAO = new SesionEstudioDAO(this);
        tareaDAO = new TareaDAO(this);

        // Se obtiene el id del usuario desde el Intent
        usuarioId = getIntent().getIntExtra("usuarioId", -1);
        if (usuarioId == -1) {
            Toast.makeText(this, "Usuario no valido", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Se configura el RecyclerView
        recyclerViewSesiones.setLayoutManager(new LinearLayoutManager(this));
        adapter = new SesionEstudioAdapter(this, listaSesiones, this::cargarSesionParaEditar);
        recyclerViewSesiones.setAdapter(adapter);

        // Al pulsar la fecha se abre el calendario
        editTextFechaSesion.setOnClickListener(v -> mostrarDatePickerDialog());

        // El boton cambia segun si estamos editando o creando
        btnGuardarSesion.setOnClickListener(v -> {
            if (sesionEnEdicion == null) {
                guardarSesion();
            } else {
                actualizarSesion();
            }
        });

        // Se cargan datos iniciales
        cargarTareasSpinner();
        cargarSesionesUsuario();
    }

    /**
     * Carga las tareas del usuario en el spinner usando solo el titulo
     */
    private void cargarTareasSpinner() {
        tareasSpinner.clear();

        ArrayList<Tarea> todas = tareaDAO.obtenerTareasPorUsuario(usuarioId);
        tareasSpinner.addAll(todas);

        List<String> nombres = new ArrayList<>();
        for (Tarea t : tareasSpinner) {
            nombres.add(t.getTitulo());
        }

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, nombres);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTareasSesion.setAdapter(spinnerAdapter);

        // Si no hay tareas no tiene sentido crear sesiones
        if (tareasSpinner.isEmpty()) {
            Toast.makeText(this, "No tienes tareas. Crea una tarea antes de anadir sesiones", Toast.LENGTH_LONG).show();
        }
    }

    /**
     * Carga las sesiones del usuario y refresca el RecyclerView
     */
    private void cargarSesionesUsuario() {
        listaSesiones.clear();

        ArrayList<SesionEstudio> todas = sesionDAO.obtenerSesionesEstudio();
        for (SesionEstudio s : todas) {
            if (s.getIdUsuario() == usuarioId) {
                listaSesiones.add(s);
            }
        }

        adapter.notifyDataSetChanged();
    }

    /**
     * Guarda una sesion nueva en la base de datos
     */
    private void guardarSesion() {
        if (tareasSpinner.isEmpty()) {
            Toast.makeText(this, "No hay tareas disponibles para registrar una sesion", Toast.LENGTH_SHORT).show();
            return;
        }

        String fecha = editTextFechaSesion.getText().toString().trim();
        String duracionStr = editTextDuracionSesion.getText().toString().trim();
        String resumen = editTextResumenSesion.getText().toString().trim();

        // Validacion basica de campos
        if (fecha.isEmpty() || duracionStr.isEmpty() || resumen.isEmpty()) {
            Toast.makeText(this, "Rellena todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        int duracion;
        try {
            duracion = Integer.parseInt(duracionStr);
        } catch (Exception e) {
            Toast.makeText(this, "Duracion no valida", Toast.LENGTH_SHORT).show();
            return;
        }

        int pos = spinnerTareasSesion.getSelectedItemPosition();
        if (pos < 0 || pos >= tareasSpinner.size()) {
            Toast.makeText(this, "Selecciona una tarea valida", Toast.LENGTH_SHORT).show();
            return;
        }

        int idTarea = tareasSpinner.get(pos).getIdTarea();

        SesionEstudio nueva = new SesionEstudio(0, fecha, resumen, duracion, usuarioId, idTarea);
        long idInsertado = sesionDAO.insertarSesionEstudio(nueva);

        if (idInsertado > 0) {
            cargarSesionesUsuario();
            limpiarCampos();
            Toast.makeText(this, "Sesion agregada", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "No se pudo guardar la sesion", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Carga una sesion en el formulario para editarla
     *
     * @param sesion sesion seleccionada
     */
    private void cargarSesionParaEditar(SesionEstudio sesion) {
        sesionEnEdicion = sesion;

        editTextFechaSesion.setText(sesion.getFecha());
        editTextDuracionSesion.setText(String.valueOf(sesion.getDuracion()));
        editTextResumenSesion.setText(sesion.getResumen());

        seleccionarTareaEnSpinner(sesion.getIdTarea());

        btnGuardarSesion.setText("Actualizar sesion");
    }

    /**
     * Actualiza la sesion que esta en edicion
     */
    private void actualizarSesion() {
        if (sesionEnEdicion == null) return;

        if (tareasSpinner.isEmpty()) {
            Toast.makeText(this, "No hay tareas disponibles", Toast.LENGTH_SHORT).show();
            return;
        }

        String fecha = editTextFechaSesion.getText().toString().trim();
        String duracionStr = editTextDuracionSesion.getText().toString().trim();
        String resumen = editTextResumenSesion.getText().toString().trim();

        // Validacion basica de campos
        if (fecha.isEmpty() || duracionStr.isEmpty() || resumen.isEmpty()) {
            Toast.makeText(this, "Rellena todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        int duracion;
        try {
            duracion = Integer.parseInt(duracionStr);
        } catch (Exception e) {
            Toast.makeText(this, "Duracion no valida", Toast.LENGTH_SHORT).show();
            return;
        }

        int pos = spinnerTareasSesion.getSelectedItemPosition();
        if (pos < 0 || pos >= tareasSpinner.size()) {
            Toast.makeText(this, "Selecciona una tarea valida", Toast.LENGTH_SHORT).show();
            return;
        }

        int idTarea = tareasSpinner.get(pos).getIdTarea();

        // Se actualiza el objeto y se manda al DAO
        sesionEnEdicion.setFecha(fecha);
        sesionEnEdicion.setDuracion(duracion);
        sesionEnEdicion.setResumen(resumen);
        sesionEnEdicion.setIdTarea(idTarea);

        boolean ok = sesionDAO.actualizarSesionEstudio(sesionEnEdicion);

        if (ok) {
            // Se vuelve al modo crear
            sesionEnEdicion = null;
            btnGuardarSesion.setText("Agregar sesion");

            cargarSesionesUsuario();
            limpiarCampos();
            Toast.makeText(this, "Sesion actualizada", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "No se pudo actualizar", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Selecciona en el spinner la tarea que coincide con el id recibido
     *
     * @param idTarea id de la tarea
     */
    private void seleccionarTareaEnSpinner(int idTarea) {
        for (int i = 0; i < tareasSpinner.size(); i++) {
            if (tareasSpinner.get(i).getIdTarea() == idTarea) {
                spinnerTareasSesion.setSelection(i);
                return;
            }
        }
    }

    /**
     * Limpia los campos del formulario
     */
    private void limpiarCampos() {
        editTextFechaSesion.setText("");
        editTextDuracionSesion.setText("");
        editTextResumenSesion.setText("");
    }

    /**
     * Muestra un selector de fecha y lo pone en el EditText
     */
    private void mostrarDatePickerDialog() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog dialog = new DatePickerDialog(this, (view, y, m, d) -> {
            String fecha = d + "/" + (m + 1) + "/" + y;
            editTextFechaSesion.setText(fecha);
        }, year, month, day);

        dialog.show();
    }
    /**
     * Se ejecuta justo antes de que la actividad sea visible
     */
    @Override
    protected void onStart() {
        super.onStart();
    }

    /**
     * Se ejecuta cuando la actividad esta visible y el usuario puede interactuar
     */
    @Override
    protected void onResume() {
        super.onResume();
    }

    /**
     * Se ejecuta cuando otra actividad gana el foco
     */
    @Override
    protected void onPause() {
        super.onPause();
    }

    /**
     * Se ejecuta cuando la actividad deja de ser visible
     */
    @Override
    protected void onStop() {
        super.onStop();
    }

    /**
     * Se ejecuta despues de onStop si la actividad vuelve a primer plano
     */
    @Override
    protected void onRestart() {
        super.onRestart();
    }

    /**
     * Se ejecuta justo antes de que la actividad sea destruida
     */
    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}
