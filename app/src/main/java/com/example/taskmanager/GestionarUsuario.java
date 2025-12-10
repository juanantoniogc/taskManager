package com.example.taskmanager;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.taskmanager.crud.UsuarioDAO;

public class GestionarUsuario extends AppCompatActivity {

    private TextView saludoUsuario;
    private ImageView userImageView;
    private Button botonAsignaturas, botonTareas, botonSesionEstudio, botonCerrarSesion, botonEliminarCuenta;
    private int idUsuario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestionar_usuario);

        saludoUsuario = findViewById(R.id.saludoUsuario);
        userImageView = findViewById(R.id.userImageView);
        botonAsignaturas = findViewById(R.id.botonAsignaturas);
        botonTareas = findViewById(R.id.botonTareas);
        botonSesionEstudio = findViewById(R.id.botonSesionEstudio);
        botonCerrarSesion = findViewById(R.id.botonCerrarSesion);
        botonEliminarCuenta = findViewById(R.id.botonEliminarCuenta);

        Intent intent = getIntent();
        String nombreUsuario = intent.getStringExtra("usuarioNombre");
        String emailUsuario = intent.getStringExtra("usuarioEmail");
        int imagenUsuario = intent.getIntExtra("usuarioImagen", R.drawable.sinimagen);
        idUsuario = intent.getIntExtra("usuarioId", -1);

        saludoUsuario.setText("Bienvenido " + nombreUsuario);
        userImageView.setImageResource(imagenUsuario);

        botonCerrarSesion.setOnClickListener(v -> {
            Intent backIntent = new Intent(GestionarUsuario.this, SeleccionUsuarios.class);
            startActivity(backIntent);
            finish();
        });

        botonEliminarCuenta.setOnClickListener(v -> {
            if (idUsuario != -1) {
                UsuarioDAO usuarioDAO = new UsuarioDAO(GestionarUsuario.this);
                int resultado = usuarioDAO.eliminar(idUsuario);

                if (resultado > 0) {
                    Toast.makeText(GestionarUsuario.this, "Cuenta eliminada", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(GestionarUsuario.this, "Error al eliminar", Toast.LENGTH_SHORT).show();
                }

                Intent intento = new Intent(GestionarUsuario.this, SeleccionUsuarios.class);
                startActivity(intento);
                finish();
            } else {
                Toast.makeText(GestionarUsuario.this, "Usuario no encontrado", Toast.LENGTH_SHORT).show();
            }
        });

        botonAsignaturas.setOnClickListener(v -> {
            Intent intentAsignaturas = new Intent(GestionarUsuario.this, GestionarAsignaturas.class);
            intentAsignaturas.putExtra("usuarioId", idUsuario);
            startActivity(intentAsignaturas);
        });

        botonTareas.setOnClickListener(v -> {
            Intent intentTareas = new Intent(GestionarUsuario.this, GestionarTareas.class);
            intentTareas.putExtra("usuarioId", idUsuario);
            startActivity(intentTareas);
        });

        botonSesionEstudio.setOnClickListener(v -> {
            Intent intentSesionEstudio = new Intent(GestionarUsuario.this, GestionarSesionEstudio.class);
            intentSesionEstudio.putExtra("usuarioId", idUsuario);
            startActivity(intentSesionEstudio);
        });
    }
}