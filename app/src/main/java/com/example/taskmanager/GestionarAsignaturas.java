package com.example.taskmanager;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanager.crud.AsignaturaDAO;
import com.example.taskmanager.entidades.Asignatura;
import com.example.taskmanager.adaptadores.AsignaturaAdapter;

import java.util.ArrayList;
import java.util.List;

public class GestionarAsignaturas extends AppCompatActivity {

    // Campos para crear o editar una asignatura
    private EditText editTextNombre, editTextDescripcion;

    // Boton que sirve tanto para agregar como para actualizar
    private Button btnAgregarAsignatura;

    // Lista y recycler para mostrar las asignaturas
    private RecyclerView recyclerViewAsignaturas;
    private AsignaturaAdapter asignaturaAdapter;
    private ArrayList<Asignatura> listaAsignaturas;

    // Radios para elegir el color de la asignatura
    private RadioGroup radioGroupColores;

    // Usuario actual
    private int usuarioId;

    // Boton de volver
    private ImageView imageViewBack;

    // DAO para operaciones con la tabla asignatura
    private AsignaturaDAO asignaturaDAO;

    // Si no es null significa que estamos editando
    private Asignatura asignaturaEditando;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestionar_asignaturas);

        // Se enlazan las vistas con el layout
        editTextNombre = findViewById(R.id.editTextNombre);
        editTextDescripcion = findViewById(R.id.editTextDescripcion);
        btnAgregarAsignatura = findViewById(R.id.btnAgregarAsignatura);
        radioGroupColores = findViewById(R.id.radioGroupColores);
        recyclerViewAsignaturas = findViewById(R.id.recyclerViewAsignaturas);
        imageViewBack = findViewById(R.id.imageViewBack);

        // Se crea el DAO para trabajar con SQLite
        asignaturaDAO = new AsignaturaDAO(this);

        // Accion para volver a la pantalla anterior
        imageViewBack.setOnClickListener(v -> finish());

        // Se obtiene el id del usuario desde el Intent
        usuarioId = getIntent().getIntExtra("usuarioId", -1);

        // Si no hay usuario valido se corta la activity
        if (usuarioId == -1) {
            Toast.makeText(this, "Usuario no valido", Toast.LENGTH_SHORT).show();
            return;
        }

        // Se cargan las asignaturas y se filtran por usuario
        List<Asignatura> todasLasAsignaturas = asignaturaDAO.obtenerAsignaturas();
        listaAsignaturas = new ArrayList<>();

        for (Asignatura asignatura : todasLasAsignaturas) {
            if (asignatura.getIdUsuario() == usuarioId) {
                listaAsignaturas.add(asignatura);
            }
        }

        // Aviso si el usuario no tiene asignaturas
        if (listaAsignaturas.isEmpty()) {
            Toast.makeText(this, "No se encontraron asignaturas para este usuario", Toast.LENGTH_SHORT).show();
        }

        // Se configura el RecyclerView con su adaptador
        recyclerViewAsignaturas.setLayoutManager(new LinearLayoutManager(this));
        asignaturaAdapter = new AsignaturaAdapter(listaAsignaturas, new AsignaturaAdapter.OnAsignaturaClickListener() {
            @Override
            public void onEditarClick(Asignatura asignatura) {
                // Se cargan los datos en los campos para editar
                editTextNombre.setText(asignatura.getNombre());
                editTextDescripcion.setText(asignatura.getDescripcion());

                // Se marca el color correspondiente
                setColorSeleccionado(asignatura.getColor());

                // Se guarda la referencia para saber que toca actualizar
                asignaturaEditando = asignatura;

                // Cambia el texto del boton para que se entienda mejor
                btnAgregarAsignatura.setText("Actualizar");
            }

            @Override
            public void onEliminarClick(Asignatura asignatura) {
                // Se elimina de la lista y de la base de datos
                listaAsignaturas.remove(asignatura);
                asignaturaDAO.eliminarAsignaturaYTareas(asignatura.getIdAsignatura());
                asignaturaAdapter.notifyDataSetChanged();
                Toast.makeText(GestionarAsignaturas.this, "Asignatura eliminada", Toast.LENGTH_SHORT).show();
            }
        });

        recyclerViewAsignaturas.setAdapter(asignaturaAdapter);

        // El boton cambia de funcion segun si estamos editando o no
        btnAgregarAsignatura.setOnClickListener(v -> {
            if (asignaturaEditando == null) {
                agregarAsignatura();
            } else {
                actualizarAsignatura();
            }
        });
    }

    /**
     * Crea una asignatura nueva con los datos del formulario
     */
    private void agregarAsignatura() {
        String nombre = editTextNombre.getText().toString().trim();
        String descripcion = editTextDescripcion.getText().toString().trim();
        String color = getColorSeleccionado();

        // Validacion basica de campos
        if (nombre.isEmpty() || descripcion.isEmpty()) {
            Toast.makeText(this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        if (color == null) {
            Toast.makeText(this, "Por favor, seleccione un color para la asignatura", Toast.LENGTH_SHORT).show();
            return;
        }

        // Se crea la asignatura y se guarda
        Asignatura nuevaAsignatura = new Asignatura(0, nombre, descripcion, color, usuarioId);
        asignaturaDAO.insertarAsignatura(nuevaAsignatura);
        listaAsignaturas.add(nuevaAsignatura);
        asignaturaAdapter.notifyDataSetChanged();

        Toast.makeText(this, "Asignatura agregada", Toast.LENGTH_SHORT).show();
    }

    /**
     * Actualiza la asignatura que se ha seleccionado para editar
     */
    private void actualizarAsignatura() {
        String nombre = editTextNombre.getText().toString().trim();
        String descripcion = editTextDescripcion.getText().toString().trim();
        String color = getColorSeleccionado();

        // Validacion basica de campos
        if (nombre.isEmpty() || descripcion.isEmpty()) {
            Toast.makeText(this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        if (color == null) {
            Toast.makeText(this, "Por favor, seleccione un color para la asignatura", Toast.LENGTH_SHORT).show();
            return;
        }

        // Se actualizan los valores del objeto
        asignaturaEditando.setNombre(nombre);
        asignaturaEditando.setDescripcion(descripcion);
        asignaturaEditando.setColor(color);

        // Se actualiza en SQLite y se refresca la lista
        asignaturaDAO.actualizarAsignatura(asignaturaEditando);
        asignaturaAdapter.notifyDataSetChanged();

        // Se vuelve al modo crear
        asignaturaEditando = null;
        editTextNombre.setText("");
        editTextDescripcion.setText("");
        radioGroupColores.clearCheck();
        btnAgregarAsignatura.setText("Agregar Asignatura");

        Toast.makeText(this, "Asignatura actualizada", Toast.LENGTH_SHORT).show();
    }

    /**
     * Devuelve el color seleccionado en el RadioGroup en formato hex
     *
     * @return color en hex o null si no hay seleccion
     */
    private String getColorSeleccionado() {
        int checkedRadioButtonId = radioGroupColores.getCheckedRadioButtonId();

        if (checkedRadioButtonId != -1) {
            RadioButton radioButton = findViewById(checkedRadioButtonId);
            String colorSeleccionado = radioButton.getText().toString();

            // Se convierten nombres de color a valores hex
            switch (colorSeleccionado) {
                case "Rojo":
                    return "#FFABAB";
                case "Verde":
                    return "#A8E6CF";
                case "Azul":
                    return "#a8c2ff";
                case "Amarillo":
                    return "#FFF3B0";
                default:
                    return null;
            }
        }

        return null;
    }

    /**
     * Marca el radio button correspondiente segun el color guardado
     *
     * @param color color en formato hex
     */
    private void setColorSeleccionado(String color) {
        switch (color) {
            case "#FFABAB":
                ((RadioButton) findViewById(R.id.radioButtonRojo)).setChecked(true);
                break;
            case "#A8E6CF":
                ((RadioButton) findViewById(R.id.radioButtonVerde)).setChecked(true);
                break;
            case "#a8c2ff":
                ((RadioButton) findViewById(R.id.radioButtonAzul)).setChecked(true);
                break;
            case "#FFF3B0":
                ((RadioButton) findViewById(R.id.radioButtonAmarillo)).setChecked(true);
                break;
        }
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
