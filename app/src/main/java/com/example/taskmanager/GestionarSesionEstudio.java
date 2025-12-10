package com.example.taskmanager;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.taskmanager.crud.SesionEstudioDAO;
import com.example.taskmanager.entidades.SesionEstudio;

public class GestionarSesionEstudio extends AppCompatActivity {

    private EditText sesionFechaEditText, sesionResumenEditText;
    private Button guardarSesionButton;
    private TextView totalSesionesTextView;
    private SesionEstudioDAO sesionEstudioDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestionar_sesion_estudio);

        // Inicializar vistas
        sesionFechaEditText = findViewById(R.id.sesionFechaEditText);
        sesionResumenEditText = findViewById(R.id.sesionResumenEditText);
        guardarSesionButton = findViewById(R.id.guardarSesionButton);
        totalSesionesTextView = findViewById(R.id.totalSesionesTextView);

        // Inicializar el DAO de sesiones de estudio
        sesionEstudioDAO = new SesionEstudioDAO(this);

        // Mostrar el número total de sesiones
        mostrarTotalSesiones();

        // Configurar el botón de guardar sesión
        guardarSesionButton.setOnClickListener(v -> {
            String fecha = sesionFechaEditText.getText().toString();
            String resumen = sesionResumenEditText.getText().toString();

            // Validar que los campos no estén vacíos
            if (fecha.isEmpty() || resumen.isEmpty()) {
                Toast.makeText(GestionarSesionEstudio.this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            // Crear la nueva sesión de estudio
            SesionEstudio nuevaSesion = new SesionEstudio();
            nuevaSesion.setFecha(fecha);
            nuevaSesion.setResumen(resumen);

            // Insertar la sesión de estudio en la base de datos
            int id = sesionEstudioDAO.insertar(nuevaSesion);

            if (id != -1) {
                // Si se insertó correctamente, mostramos un mensaje
                Toast.makeText(GestionarSesionEstudio.this, "Sesión de estudio guardada correctamente", Toast.LENGTH_SHORT).show();

                // Refrescar el total de sesiones
                mostrarTotalSesiones();
            } else {
                // En caso de error al insertar
                Toast.makeText(GestionarSesionEstudio.this, "Error al guardar la sesión de estudio", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Método para mostrar el total de sesiones de estudio
    private void mostrarTotalSesiones() {
        // Obtener el total de sesiones de estudio de la base de datos
        int totalSesiones = sesionEstudioDAO.obtenerTotalSesiones();

        // Mostrar el total en el TextView
        totalSesionesTextView.setText("Total de Sesiones: " + totalSesiones);
    }
}
