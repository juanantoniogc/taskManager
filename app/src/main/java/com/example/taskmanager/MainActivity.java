package com.example.taskmanager;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.taskmanager.crud.UsuarioDAO;
import com.example.taskmanager.entidades.Usuario;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Ajuste para márgenes del sistema (como barras de estado)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Crear un Handler para esperar 4 segundos y luego pasar a la actividad Prueba
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Después de 4 segundos, se inicia la actividad Prueba
                Intent intent = new Intent(MainActivity.this, SeleccionUsuarios.class); // Asegúrate de que Prueba.class esté bien declarada
                startActivity(intent);  // Ejecuta el Intent y abre Prueba
                finish();  // Finaliza la actividad actual (MainActivity)
            }
        }, 4000); // 4000 milisegundos = 4 segundos
    }
}
