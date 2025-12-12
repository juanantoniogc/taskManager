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

import com.example.taskmanager.crud.AsignaturaDAO;
import com.example.taskmanager.crud.TareaDAO;
import com.example.taskmanager.entidades.Asignatura;
import com.example.taskmanager.entidades.Tarea;
import com.example.taskmanager.adaptadores.TareaAdapter;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class GestionarTareas extends AppCompatActivity {

    // Campos del formulario
    private EditText editTextNombreTarea, editTextDescripcionTarea, editTextFechaLimite;

    // Boton para crear la tarea
    private Button btnAgregarTarea;

    // Recycler para mostrar las tareas
    private RecyclerView recyclerViewTareas;
    private TareaAdapter tareaAdapter;
    private List<Tarea> listaTareas;

    // Spinner para elegir la asignatura
    private Spinner spinnerAsignaturas;

    // DAOs para trabajar con SQLite
    private AsignaturaDAO asignaturaDAO;
    private TareaDAO tareaDAO;

    // Usuario actual
    private int usuarioId;

    // Boton de volver
    private ImageView imageViewBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestionar_tareas);

        // Se enlazan las vistas con el layout
        editTextNombreTarea = findViewById(R.id.editTextNombreTarea);
        editTextDescripcionTarea = findViewById(R.id.editTextDescripcionTarea);
        editTextFechaLimite = findViewById(R.id.editTextFechaLimite);
        btnAgregarTarea = findViewById(R.id.btnAgregarTarea);
        recyclerViewTareas = findViewById(R.id.recyclerViewTareas);
        spinnerAsignaturas = findViewById(R.id.spinnerAsignaturas);
        imageViewBack = findViewById(R.id.imageViewBack);

        // Accion para volver a la activity anterior
        imageViewBack.setOnClickListener(v -> finish());

        // Se crean los DAOs
        asignaturaDAO = new AsignaturaDAO(this);
        tareaDAO = new TareaDAO(this);

        // Se obtiene el id del usuario desde el Intent
        usuarioId = getIntent().getIntExtra("usuarioId", -1);
        if (usuarioId == -1) {
            Toast.makeText(this, "Usuario no valido", Toast.LENGTH_SHORT).show();
            return;
        }

        // Se cargan las asignaturas en el spinner
        cargarAsignaturas();

        // Se configura el RecyclerView con las tareas del usuario
        recyclerViewTareas.setLayoutManager(new LinearLayoutManager(this));
        listaTareas = tareaDAO.obtenerTareasPorUsuario(usuarioId);
        tareaAdapter = new TareaAdapter(listaTareas, this, tareaDAO);
        recyclerViewTareas.setAdapter(tareaAdapter);

        // Accion para crear una tarea nueva
        btnAgregarTarea.setOnClickListener(v -> agregarTarea());

        // Al pulsar la fecha se abre el calendario
        editTextFechaLimite.setOnClickListener(v -> mostrarDatePickerDialog());
    }

    /**
     * Carga las asignaturas del usuario en el spinner usando solo el nombre
     * Si no hay asignaturas se desactiva el formulario para no crear tareas sueltas
     */
    private void cargarAsignaturas() {
        List<Asignatura> asignaturas = asignaturaDAO.obtenerAsignaturasPorUsuario(usuarioId);
        List<String> nombresAsignaturas = new ArrayList<>();

        // Si no hay asignaturas no se puede crear tareas
        if (asignaturas.isEmpty()) {
            Toast.makeText(this, "No tienes asignaturas creadas. Crea una asignatura primero", Toast.LENGTH_SHORT).show();
            spinnerAsignaturas.setEnabled(false);
            btnAgregarTarea.setEnabled(false);
            return;
        }

        // Si hay asignaturas se habilita todo
        spinnerAsignaturas.setEnabled(true);
        btnAgregarTarea.setEnabled(true);

        for (Asignatura asignatura : asignaturas) {
            nombresAsignaturas.add(asignatura.getNombre());
        }

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, nombresAsignaturas);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerAsignaturas.setAdapter(spinnerAdapter);
    }

    /**
     * Crea una tarea nueva con los datos del formulario y la guarda en SQLite
     */
    private void agregarTarea() {
        String nombreTarea = editTextNombreTarea.getText().toString().trim();
        String descripcionTarea = editTextDescripcionTarea.getText().toString().trim();
        String fechaLimiteTarea = editTextFechaLimite.getText().toString().trim();

        // Se obtiene el nombre seleccionado del spinner
        String nombreAsignatura = spinnerAsignaturas.getSelectedItem().toString();

        // Validacion basica de campos
        if (nombreTarea.isEmpty() || descripcionTarea.isEmpty() || fechaLimiteTarea.isEmpty()) {
            Toast.makeText(this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        // Se busca la asignatura real a partir del nombre
        Asignatura asignaturaSeleccionada = obtenerAsignaturaPorNombre(nombreAsignatura);

        if (asignaturaSeleccionada != null) {
            // Se crea la tarea en estado pendiente por defecto
            Tarea nuevaTarea = new Tarea(
                    0,
                    nombreTarea,
                    "Pendiente",
                    fechaLimiteTarea,
                    asignaturaSeleccionada.getIdAsignatura(),
                    usuarioId
            );

            tareaDAO.insertarTarea(nuevaTarea);
            listaTareas.add(nuevaTarea);
            tareaAdapter.notifyDataSetChanged();

            Toast.makeText(this, "Tarea agregada", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Busca una asignatura del usuario por su nombre
     *
     * @param nombreAsignatura nombre elegido en el spinner
     * @return asignatura encontrada o null si no existe
     */
    private Asignatura obtenerAsignaturaPorNombre(String nombreAsignatura) {
        List<Asignatura> asignaturas = asignaturaDAO.obtenerAsignaturasPorUsuario(usuarioId);

        for (Asignatura asignatura : asignaturas) {
            if (asignatura.getNombre().equals(nombreAsignatura)) {
                return asignatura;
            }
        }

        return null;
    }

    /**
     * Muestra un selector de fecha y lo pone en el EditText
     */
    private void mostrarDatePickerDialog() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this, (view, year1, monthOfYear, dayOfMonth) -> {
            String fechaSeleccionada = dayOfMonth + "/" + (monthOfYear + 1) + "/" + year1;
            editTextFechaLimite.setText(fechaSeleccionada);
        }, year, month, day);

        datePickerDialog.show();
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
