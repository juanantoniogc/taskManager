package com.example.taskmanager;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.taskmanager.crud.AsignaturaDAO;
import com.example.taskmanager.crud.TareaDAO;
import com.example.taskmanager.entidades.Asignatura;
import com.example.taskmanager.entidades.Tarea;

import java.util.ArrayList;

public class GestionarTareas extends AppCompatActivity {

    private Spinner spinnerAsignaturas, spinnerTareas;
    private EditText tituloTareaEditText, fechaLimiteTareaEditText;
    private Button btnCompletarTarea;
    private RadioGroup radioGroupEstadoTarea;

    private AsignaturaDAO asignaturaDAO;
    private TareaDAO tareaDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestionar_tarea);

        spinnerAsignaturas = findViewById(R.id.spinnerAsignaturas);
        spinnerTareas = findViewById(R.id.spinnerTareas);
        tituloTareaEditText = findViewById(R.id.tituloTareaEditText);
        fechaLimiteTareaEditText = findViewById(R.id.fechaLimiteTareaEditText);
        btnCompletarTarea = findViewById(R.id.btnCompletarTarea);
        radioGroupEstadoTarea = findViewById(R.id.radioGroupEstadoTarea);

        asignaturaDAO = new AsignaturaDAO(this);
        tareaDAO = new TareaDAO(this);

        cargarAsignaturas();
        cargarTareas();

        btnCompletarTarea.setOnClickListener(v -> completarTarea());
    }

    private void cargarAsignaturas() {
        ArrayList<Asignatura> listaAsignaturas = asignaturaDAO.obtenerTodos();

        if (listaAsignaturas.isEmpty()) {
            Toast.makeText(this, "No hay asignaturas", Toast.LENGTH_SHORT).show();
        } else {
            ArrayAdapter<Asignatura> asignaturasAdapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_spinner_item, listaAsignaturas);
            asignaturasAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinnerAsignaturas.setAdapter(asignaturasAdapter);
        }
    }

    private void cargarTareas() {
        ArrayList<Tarea> listaTareas = tareaDAO.obtenerTodos();
        ArrayList<Tarea> tareasNoCompletadas = new ArrayList<>();

        // Filtrar las tareas que no están completadas
        for (Tarea tarea : listaTareas) {
            if (!tarea.getEstado().equals("Completada")) {
                tareasNoCompletadas.add(tarea);
            }
        }

        if (tareasNoCompletadas.isEmpty()) {
            Toast.makeText(this, "No hay tareas pendientes", Toast.LENGTH_SHORT).show();
        } else {
            ArrayAdapter<Tarea> tareasAdapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_spinner_item, tareasNoCompletadas);
            tareasAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinnerTareas.setAdapter(tareasAdapter);
        }
    }

    private void completarTarea() {
        int idAsignatura = spinnerAsignaturas.getSelectedItemPosition();
        String tituloTarea = tituloTareaEditText.getText().toString();
        String fechaLimiteTarea = fechaLimiteTareaEditText.getText().toString();

        if (tituloTarea.isEmpty() || fechaLimiteTarea.isEmpty()) {
            Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        int estadoId = radioGroupEstadoTarea.getCheckedRadioButtonId();
        RadioButton radioButton = findViewById(estadoId);
        String estado = radioButton.getText().toString();

        Tarea tarea = new Tarea();
        tarea.setTitulo(tituloTarea);
        tarea.setFechaLimite(fechaLimiteTarea);
        tarea.setEstado(estado);

        tareaDAO.insertar(tarea);
        Toast.makeText(this, "Tarea guardada correctamente", Toast.LENGTH_SHORT).show();
    }
}
