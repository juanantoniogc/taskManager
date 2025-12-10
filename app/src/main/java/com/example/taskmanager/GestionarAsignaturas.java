package com.example.taskmanager;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.example.taskmanager.crud.AsignaturaDAO;
import com.example.taskmanager.entidades.Asignatura;

import java.util.ArrayList;

public class GestionarAsignaturas extends AppCompatActivity {

    private LinearLayout layoutAsignaturas;
    private AsignaturaDAO asignaturaDAO;
    private EditText nombreAsignaturaEditText, descripcionAsignaturaEditText, colorHexEditText;
    private Button botonGuardarAsignatura;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestionar_asignaturas);

        // Inicializamos el layout donde se mostrarán las asignaturas
        layoutAsignaturas = findViewById(R.id.assignmentsListLayout);
        // Inicializamos los campos de entrada
        nombreAsignaturaEditText = findViewById(R.id.assignNameEditText);
        descripcionAsignaturaEditText = findViewById(R.id.assignDescriptionEditText);
        colorHexEditText = findViewById(R.id.colorHexEditText);
        botonGuardarAsignatura = findViewById(R.id.saveAssignmentButton);

        // Inicializamos el DAO de asignaturas
        asignaturaDAO = new AsignaturaDAO(this);

        // Cargar las asignaturas al iniciar la actividad
        mostrarAsignaturas();

        // Configurar el botón de guardar asignatura
        botonGuardarAsignatura.setOnClickListener(v -> {
            String nombre = nombreAsignaturaEditText.getText().toString();
            String descripcion = descripcionAsignaturaEditText.getText().toString();
            String colorHex = colorHexEditText.getText().toString();

            // Validar que todos los campos no estén vacíos
            if (nombre.isEmpty() || descripcion.isEmpty() || colorHex.isEmpty()) {
                Toast.makeText(GestionarAsignaturas.this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            // Crear una nueva asignatura
            Asignatura nuevaAsignatura = new Asignatura();
            nuevaAsignatura.setNombre(nombre);
            nuevaAsignatura.setDescripcion(descripcion);
            nuevaAsignatura.setColor(colorHex);

            // Insertar la asignatura en la base de datos
            int id = asignaturaDAO.insertar(nuevaAsignatura);

            if (id != -1) {
                // Si se insertó correctamente, mostramos un mensaje y refrescamos la lista
                Toast.makeText(GestionarAsignaturas.this, "Asignatura guardada correctamente", Toast.LENGTH_SHORT).show();
                mostrarAsignaturas();  // Actualizamos la lista
            } else {
                // En caso de error al insertar
                Toast.makeText(GestionarAsignaturas.this, "Error al guardar la asignatura", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void mostrarAsignaturas() {
        // Limpiar la vista de asignaturas
        layoutAsignaturas.removeAllViews();

        // Obtener las asignaturas de la base de datos
        ArrayList<Asignatura> listaAsignaturas = asignaturaDAO.obtenerTodos();

        // Si no hay asignaturas, mostrar un mensaje
        if (listaAsignaturas.isEmpty()) {
            Toast.makeText(this, "No hay asignaturas", Toast.LENGTH_SHORT).show();
            return;
        }

        // Añadir cada asignatura a la vista
        for (Asignatura asignatura : listaAsignaturas) {
            // Crear un CardView para cada asignatura
            CardView cardView = new CardView(this);
            LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            cardView.setLayoutParams(cardParams);
            cardView.setRadius(12); // Bordes redondeados
            cardView.setCardElevation(6); // Elevación para un efecto de sombra

            // Crear un LinearLayout dentro del CardView para colocar los elementos
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(LinearLayout.VERTICAL);
            linearLayout.setPadding(16, 16, 16, 16);

            // Crear el TextView para el nombre y la descripción
            TextView textView = new TextView(this);
            textView.setText(asignatura.getNombre() + "\n" + asignatura.getDescripcion());
            textView.setTextSize(18);

            // Obtener el color de la asignatura en formato String (Hexadecimal)
            String colorString = asignatura.getColor();  // El color almacenado en la base de datos

            // Si el color es válido, lo convertimos a un valor de color
            try {
                textView.setTextColor(Color.parseColor(colorString)); // Convertir de String (hexadecimal) a color
            } catch (IllegalArgumentException e) {
                textView.setTextColor(Color.BLACK); // Si el color no es válido, usamos negro
            }

            linearLayout.addView(textView); // Añadir el TextView al LinearLayout

            // Añadir el LinearLayout al CardView
            cardView.addView(linearLayout);

            // Agregar el CardView a la vista principal
            layoutAsignaturas.addView(cardView);
        }
    }
}
