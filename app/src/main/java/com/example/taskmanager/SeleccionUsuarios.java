package com.example.taskmanager;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanager.adaptadores.UsuarioAdapter;
import com.example.taskmanager.crud.UsuarioDAO;
import com.example.taskmanager.entidades.Usuario;

import java.util.ArrayList;

/**
 * Activity donde se muestran los usuarios disponibles
 * Desde aqui se puede seleccionar uno o crear uno nuevo
 */
public class SeleccionUsuarios extends AppCompatActivity {

    // Recycler para mostrar los usuarios
    private RecyclerView recyclerView;

    // Boton para crear un nuevo usuario
    private Button createNewUserButton;

    // DAO para acceder a la tabla usuario
    private UsuarioDAO usuarioDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Habilita el modo edge to edge
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_seleccion_usuarios);

        // Ajusta los margenes segun las barras del sistema
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Se crea el DAO de usuario
        usuarioDAO = new UsuarioDAO(this);

        // Se configura el RecyclerView
        recyclerView = findViewById(R.id.usersRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Accion para crear un usuario nuevo
        createNewUserButton = findViewById(R.id.createNewUserButton);
        createNewUserButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, CrearUsuario.class);
            startActivity(intent);
        });

        // Se cargan los usuarios guardados
        cargarUsuarios();
    }

    /**
     * Carga los usuarios desde la base de datos y los muestra en el RecyclerView
     */
    private void cargarUsuarios() {
        ArrayList<Usuario> usersList = usuarioDAO.obtenerUsuarios();

        // Si no hay usuarios se muestra un aviso
        if (usersList.isEmpty()) {
            Toast.makeText(this, "No hay usuarios. Crea uno nuevo", Toast.LENGTH_SHORT).show();
        } else {
            // Si hay usuarios se cargan en el RecyclerView
            UsuarioAdapter adapter = new UsuarioAdapter(this, usersList);
            recyclerView.setAdapter(adapter);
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
