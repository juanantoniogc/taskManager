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

public class SeleccionUsuarios extends AppCompatActivity {

    private RecyclerView recyclerView;
    private Button createNewUserButton;
    private UsuarioDAO usuarioDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_seleccion_usuarios);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inicializa el DAO de Usuario para la base de datos
        usuarioDAO = new UsuarioDAO(this);

        // Configura el RecyclerView para mostrar los usuarios
        recyclerView = findViewById(R.id.usersRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this)); // Usamos un LinearLayoutManager

        // Configura el botón para crear un nuevo usuario
        createNewUserButton = findViewById(R.id.createNewUserButton);
        createNewUserButton.setOnClickListener(v -> {
            Intent intent= new Intent(this, CrearUsuario.class);
            startActivity(intent);
        });

        // Cargar los usuarios desde la base de datos
        cargarUsuarios();
    }

    private void cargarUsuarios() {
        ArrayList<Usuario> usersList = usuarioDAO.obtenerTodos();

        // Si no hay usuarios en la base de datos, redirige a la actividad de creación
        if (usersList.isEmpty()) {
            // Muestra un mensaje y redirige al crear un nuevo usuario
            Toast.makeText(this, "No hay usuarios. Crea uno nuevo.", Toast.LENGTH_SHORT).show();
        } else {
            // Si hay usuarios, configuramos el RecyclerView con los usuarios
            UsuarioAdapter adapter = new UsuarioAdapter(this, usersList);
            recyclerView.setAdapter(adapter);
        }
    }
}
