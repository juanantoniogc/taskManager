package com.example.taskmanager.adaptadores;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanager.GestionarUsuario;
import com.example.taskmanager.R;
import com.example.taskmanager.entidades.Usuario;

import java.util.List;

public class UsuarioAdapter extends RecyclerView.Adapter<UsuarioAdapter.UsuarioViewHolder> {

    // Lista de usuarios que se van a mostrar
    private List<Usuario> listaUsuarios;

    // Contexto necesario para lanzar actividades
    private Context context;

    /**
     * Constructor del adaptador
     *
     * @param context contexto de la actividad
     * @param listaUsuarios lista de usuarios
     */
    public UsuarioAdapter(Context context, List<Usuario> listaUsuarios) {
        this.context = context;
        this.listaUsuarios = listaUsuarios;
    }

    /**
     * ViewHolder que contiene las vistas de cada item de usuario
     */
    public static class UsuarioViewHolder extends RecyclerView.ViewHolder {

        ImageView userImageView;
        TextView userNameTextView, userEmailTextView;

        /**
         * Constructor para inicializar las vistas del item
         *
         * @param itemView vista del item del RecyclerView
         */
        public UsuarioViewHolder(@NonNull View itemView) {
            super(itemView);

            // Referencias a los elementos del layout
            userImageView = itemView.findViewById(R.id.userImageView);
            userNameTextView = itemView.findViewById(R.id.userNameTextView);
            userEmailTextView = itemView.findViewById(R.id.userEmailTextView);
        }
    }

    @NonNull
    @Override
    public UsuarioViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Se infla el layout del item de usuario
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_usuario, parent, false);
        return new UsuarioViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UsuarioViewHolder holder, int position) {
        // Se obtiene el usuario correspondiente a la posicion actual
        Usuario usuario = listaUsuarios.get(position);

        // Se muestran los datos del usuario
        holder.userNameTextView.setText(usuario.getNombre());
        holder.userEmailTextView.setText(usuario.getEmail());

        // Se carga la imagen del usuario
        holder.userImageView.setImageResource(usuario.getImagen());

        // Accion al pulsar sobre el item del usuario
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, GestionarUsuario.class);

            // Se pasan los datos del usuario a la siguiente actividad
            intent.putExtra("usuarioId", usuario.getIdUsuario());
            intent.putExtra("usuarioNombre", usuario.getNombre());
            intent.putExtra("usuarioEmail", usuario.getEmail());
            intent.putExtra("usuarioImagen", usuario.getImagen());

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        // Devuelve el numero total de usuarios
        return listaUsuarios.size();
    }
}
