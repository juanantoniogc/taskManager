package com.example.taskmanager;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.taskmanager.crud.UsuarioDAO;
import com.example.taskmanager.crud.AsignaturaDAO;
import com.example.taskmanager.crud.TareaDAO;
import com.example.taskmanager.crud.SesionEstudioDAO;

public class GestionarUsuario extends AppCompatActivity {

    // Texto de bienvenida
    private TextView saludoUsuario;

    // Botones del menu
    private Button botonAsignaturas, botonTareas, botonSesionEstudio, botonCerrarSesion, botonEliminarCuenta;

    // Imagen del usuario
    private ImageView userImageView;

    // Id del usuario actual
    private int usuarioId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestionar_usuario);

        // Se enlazan las vistas con el layout
        saludoUsuario = findViewById(R.id.saludoUsuario);
        userImageView = findViewById(R.id.userImageView);
        botonAsignaturas = findViewById(R.id.botonAsignaturas);
        botonTareas = findViewById(R.id.botonTareas);
        botonSesionEstudio = findViewById(R.id.botonSesionEstudio);
        botonCerrarSesion = findViewById(R.id.botonCerrarSesion);
        botonEliminarCuenta = findViewById(R.id.botonEliminarCuenta);

        // Se obtienen los datos del usuario desde el Intent
        Intent intent = getIntent();
        String usuarioNombre = intent.getStringExtra("usuarioNombre");
        String usuarioEmail = intent.getStringExtra("usuarioEmail");
        usuarioId = intent.getIntExtra("usuarioId", -1);
        int usuarioImagen = intent.getIntExtra("usuarioImagen", -1);

        // Se muestra el saludo con el nombre
        saludoUsuario.setText("Bienvenido, " + usuarioNombre);

        // Se carga la imagen del usuario o una por defecto
        if (usuarioImagen != -1) {
            userImageView.setImageResource(usuarioImagen);
        } else {
            userImageView.setImageResource(R.drawable.sinimagen);
        }

        botonAsignaturas.setOnClickListener(v -> {
            // Se abre la pantalla de asignaturas del usuario
            Intent asignaturasIntent = new Intent(GestionarUsuario.this, GestionarAsignaturas.class);
            asignaturasIntent.putExtra("usuarioId", usuarioId);
            startActivity(asignaturasIntent);
        });

        botonTareas.setOnClickListener(v -> {
            // Se abre la pantalla de tareas del usuario
            Intent tareasIntent = new Intent(GestionarUsuario.this, GestionarTareas.class);
            tareasIntent.putExtra("usuarioId", usuarioId);
            startActivity(tareasIntent);
        });

        botonSesionEstudio.setOnClickListener(v -> {
            // Se abre la pantalla de sesiones de estudio del usuario
            Intent sesionesIntent = new Intent(GestionarUsuario.this, GestionarSesionEstudio.class);
            sesionesIntent.putExtra("usuarioId", usuarioId);
            startActivity(sesionesIntent);
        });

        botonCerrarSesion.setOnClickListener(v -> {
            // Se vuelve al inicio y se cierra esta pantalla
            Intent volverIntent = new Intent(GestionarUsuario.this, MainActivity.class);
            startActivity(volverIntent);
            finish();
        });

        botonEliminarCuenta.setOnClickListener(v -> {
            // Se eliminan los datos del usuario y su contenido
            eliminarCuenta(usuarioId);
        });
    }

    /**
     * Elimina el usuario y los datos asociados en las tablas relacionadas
     *
     * @param usuarioId id del usuario a borrar
     */
    private void eliminarCuenta(int usuarioId) {
        UsuarioDAO usuarioDAO = new UsuarioDAO(this);
        AsignaturaDAO asignaturaDAO = new AsignaturaDAO(this);
        TareaDAO tareaDAO = new TareaDAO(this);
        SesionEstudioDAO sesionEstudioDAO = new SesionEstudioDAO(this);

        try {
            // Se eliminan los datos del usuario
            usuarioDAO.eliminarUsuario(usuarioId);
            asignaturaDAO.eliminarAsignaturasPorUsuario(usuarioId);
            tareaDAO.eliminarTareasPorUsuario(usuarioId);
            sesionEstudioDAO.eliminarSesionesPorUsuario(usuarioId);

            Toast.makeText(GestionarUsuario.this, "Cuenta eliminada correctamente", Toast.LENGTH_SHORT).show();

            // Se vuelve a la pantalla principal
            Intent volverIntent = new Intent(GestionarUsuario.this, MainActivity.class);
            startActivity(volverIntent);
            finish();
        } catch (Exception e) {
            // Si algo falla se muestra un mensaje
            Toast.makeText(GestionarUsuario.this, "Error al eliminar la cuenta", Toast.LENGTH_SHORT).show();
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
