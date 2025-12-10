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

    private List<Usuario> listaUsuarios;
    private Context context;

    /**
     * Constructor del adaptador, se pasa el contexto y la lista de usuarios
     *
     * @param context El contexto de la actividad
     * @param listaUsuarios La lista de objetos Usuario que se mostrará en el RecyclerView
     */
    public UsuarioAdapter(Context context, List<Usuario> listaUsuarios) {
        this.context = context;
        this.listaUsuarios = listaUsuarios;
    }

    public static class UsuarioViewHolder extends RecyclerView.ViewHolder {
        ImageView userImageView;
        TextView userNameTextView, userEmailTextView;

        /**
         * Constructor para inicializar las vistas del ViewHolder
         *
         * @param itemView La vista del item individual en el RecyclerView
         */
        public UsuarioViewHolder(@NonNull View itemView) {
            super(itemView);
            userImageView = itemView.findViewById(R.id.userImageView); // ImageView para la imagen de usuario
            userNameTextView = itemView.findViewById(R.id.userNameTextView); // TextView para el nombre de usuario
            userEmailTextView = itemView.findViewById(R.id.userEmailTextView); // TextView para el correo del usuario
        }
    }

    /**
     * Crea el ViewHolder para cada item del RecyclerView
     *
     * @param parent El contenedor del RecyclerView
     * @param viewType El tipo de vista
     * @return El ViewHolder que contiene las vistas del item
     */
    @NonNull
    @Override
    public UsuarioViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflamos el layout de un item de usuario y lo pasamos al ViewHolder
        View view = LayoutInflater.from(context).inflate(R.layout.item_usuario, parent, false);
        return new UsuarioViewHolder(view);
    }

    /**
     * Asocia los datos del usuario a las vistas en el ViewHolder
     *
     * @param holder El ViewHolder donde se mostrarán los datos
     * @param position La posición del usuario dentro de la lista
     */
    @Override
    public void onBindViewHolder(@NonNull UsuarioViewHolder holder, int position) {
        // Obtiene el usuario en la posición correspondiente
        Usuario usuario = listaUsuarios.get(position);

        // Establece los datos en las vistas
        holder.userNameTextView.setText(usuario.getNombre());
        holder.userEmailTextView.setText(usuario.getEmail());

        // Carga la imagen del usuario
        holder.userImageView.setImageResource(usuario.getImagen());

        // Cuando el usuario hace clic en una CardView
        holder.itemView.setOnClickListener(v -> {
            // Crea un Intent para pasar a la actividad GestionarUsuario
            Intent intent = new Intent(context, GestionarUsuario.class);

            // Pasamos todos los datos del usuario a la nueva actividad
            intent.putExtra("usuarioId", usuario.getId());
            intent.putExtra("usuarioNombre", usuario.getNombre());
            intent.putExtra("usuarioEmail", usuario.getEmail());
            intent.putExtra("usuarioImagen", usuario.getImagen());
            // Inicia la actividad
            context.startActivity(intent);
        });
    }

    /**
     * Devuelve el número total de items en la lista
     *
     * @return El número total de usuarios en la lista
     */
    @Override
    public int getItemCount() {
        return listaUsuarios.size();
    }
}
