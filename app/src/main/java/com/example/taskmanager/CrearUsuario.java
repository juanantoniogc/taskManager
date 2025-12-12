package com.example.taskmanager;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.taskmanager.crud.UsuarioDAO;
import com.example.taskmanager.entidades.Usuario;

public class CrearUsuario extends AppCompatActivity {

    // Campos de entrada del usuario
    private EditText campoNombre, campoCorreo;

    // Grupo de radios para elegir imagen
    private RadioGroup grupoRadios;

    // Boton para guardar el usuario
    private Button botonGuardar;

    // DAO para insertar usuarios en la base de datos
    private UsuarioDAO usuarioDAO;

    // Boton de volver a la pantalla anterior
    private ImageView botonVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crear_usuario);

        // Se enlazan las vistas con el layout
        campoNombre = findViewById(R.id.userNameEditText);
        campoCorreo = findViewById(R.id.userEmailEditText);
        grupoRadios = findViewById(R.id.radioButtonGroup);
        botonGuardar = findViewById(R.id.saveUserButton);
        botonVolver = findViewById(R.id.botonVolver2);

        botonVolver.setOnClickListener(v -> {
            // Cierra la activity y vuelve a la anterior
            finish();
        });

        // Se crea el DAO para trabajar con la tabla usuario
        usuarioDAO = new UsuarioDAO(this);

        botonGuardar.setOnClickListener(v -> {
            String nombre = campoNombre.getText().toString();
            String correo = campoCorreo.getText().toString();

            // Validacion basica para que no se guarde nada vacio
            if (nombre.isEmpty() || correo.isEmpty()) {
                Toast.makeText(CrearUsuario.this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            // Validacion del formato del correo
            if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                Toast.makeText(CrearUsuario.this, "Por favor, ingresa un correo electronico valido", Toast.LENGTH_SHORT).show();
                return;
            }

            // Se comprueba que radio esta seleccionado para asignar la imagen
            int idRadioSeleccionado = grupoRadios.getCheckedRadioButtonId();
            int imagenSeleccionada = R.drawable.sinimagen;

            if (idRadioSeleccionado != -1) {
                RadioButton radioSeleccionado = findViewById(idRadioSeleccionado);

                if (radioSeleccionado.getId() == R.id.radioButton1) {
                    imagenSeleccionada = R.drawable.a;
                } else if (radioSeleccionado.getId() == R.id.radioButton2) {
                    imagenSeleccionada = R.drawable.b;
                } else if (radioSeleccionado.getId() == R.id.radioButton3) {
                    imagenSeleccionada = R.drawable.c;
                } else if (radioSeleccionado.getId() == R.id.radioButton4) {
                    imagenSeleccionada = R.drawable.d;
                }
            }

            // Se crea el objeto usuario con los datos del formulario
            Usuario usuarioNuevo = new Usuario();
            usuarioNuevo.setNombre(nombre);
            usuarioNuevo.setEmail(correo);
            usuarioNuevo.setImagen(imagenSeleccionada);

            // Se guarda el usuario en SQLite
            usuarioDAO.insertarUsuario(usuarioNuevo);
            Toast.makeText(CrearUsuario.this, "Usuario creado correctamente", Toast.LENGTH_SHORT).show();

            // Se vuelve a la pantalla de seleccion de usuarios
            Intent intent = new Intent(CrearUsuario.this, SeleccionUsuarios.class);
            startActivity(intent);
        });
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
