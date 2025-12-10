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

    private EditText campoNombre, campoCorreo;
    private RadioGroup grupoRadios;
    private Button botonGuardar;
    private UsuarioDAO usuarioDAO;

    private ImageView botonVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crear_usuario);

        // Inicializamos las vistas
        campoNombre = findViewById(R.id.userNameEditText);
        campoCorreo = findViewById(R.id.userEmailEditText);
        grupoRadios = findViewById(R.id.radioButtonGroup);
        botonGuardar = findViewById(R.id.saveUserButton);
        botonVolver = findViewById(R.id.botonVolver2);

        botonVolver.setOnClickListener(v -> {
            // Volver a la actividad anterior
            finish();
        });

        // Instanciamos el DAO
        usuarioDAO = new UsuarioDAO(this);

        // Evento del botón "Guardar usuario"
        botonGuardar.setOnClickListener(v -> {
            String nombre = campoNombre.getText().toString();
            String correo = campoCorreo.getText().toString();

            // Validamos que los campos no estén vacíos
            if (nombre.isEmpty() || correo.isEmpty()) {
                Toast.makeText(CrearUsuario.this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            // Validar que el correo electrónico tenga un formato válido
            if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                Toast.makeText(CrearUsuario.this, "Por favor, ingresa un correo electrónico válido", Toast.LENGTH_SHORT).show();
                return;
            }

            // Verificamos cuál RadioButton está seleccionado y asignamos la imagen correspondiente
            int idRadioSeleccionado = grupoRadios.getCheckedRadioButtonId();
            int imagenSeleccionada = R.drawable.sinimagen;  // Imagen por defecto

            // Usamos un bloque condicional en lugar de switch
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

            // Creamos el nuevo usuario
            Usuario usuarioNuevo = new Usuario();
            usuarioNuevo.setNombre(nombre);
            usuarioNuevo.setEmail(correo);
            usuarioNuevo.setImagen(imagenSeleccionada);

            // Insertamos el usuario en la base de datos
            usuarioDAO.insertar(usuarioNuevo);
            Toast.makeText(CrearUsuario.this, "Usuario creado correctamente", Toast.LENGTH_SHORT).show();

            // Volver a la actividad anterior (SeleccionUsuarios) con Intent
            Intent intent = new Intent(CrearUsuario.this, SeleccionUsuarios.class);
            startActivity(intent);
        });
    }
}
