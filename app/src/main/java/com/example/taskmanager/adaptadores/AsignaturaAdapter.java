package com.example.taskmanager.adaptadores;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanager.R;
import com.example.taskmanager.entidades.Asignatura;

import java.util.List;

public class AsignaturaAdapter extends RecyclerView.Adapter<AsignaturaAdapter.AsignaturaViewHolder> {

    // Lista de asignaturas que se van a mostrar
    private List<Asignatura> listaAsignaturas;

    // Listener para gestionar las acciones de editar y eliminar
    private OnAsignaturaClickListener listener;

    /**
     * Interfaz para manejar los clics sobre los botones de cada asignatura
     */
    public interface OnAsignaturaClickListener {
        void onEditarClick(Asignatura asignatura);
        void onEliminarClick(Asignatura asignatura);
    }

    /**
     * Constructor del adaptador
     *
     * @param listaAsignaturas lista de asignaturas a mostrar
     * @param listener listener para los botones de editar y eliminar
     */
    public AsignaturaAdapter(List<Asignatura> listaAsignaturas, OnAsignaturaClickListener listener) {
        this.listaAsignaturas = listaAsignaturas;
        this.listener = listener;
    }

    /**
     * ViewHolder que contiene las vistas de cada item del RecyclerView.
     */
    public static class AsignaturaViewHolder extends RecyclerView.ViewHolder {

        TextView textViewNombre, textViewDescripcion;
        Button btnEditar, btnEliminar;
        View itemView;

        public AsignaturaViewHolder(@NonNull View itemView) {
            super(itemView);
            this.itemView = itemView;

            // Referencias a los elementos del layout del item
            textViewNombre = itemView.findViewById(R.id.textViewNombre);
            textViewDescripcion = itemView.findViewById(R.id.textViewDescripcion);
            btnEditar = itemView.findViewById(R.id.btnEditar);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }

    @NonNull
    @Override
    public AsignaturaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflamos el layout del item de asignatura
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_asignatura, parent, false);
        return new AsignaturaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AsignaturaViewHolder holder, int position) {
        // Obtenemos la asignatura correspondiente a la posicion actual
        Asignatura asignatura = listaAsignaturas.get(position);

        // Mostramos los datos de la asignatura
        holder.textViewNombre.setText(asignatura.getNombre());
        holder.textViewDescripcion.setText(asignatura.getDescripcion());

        // Se aplica el color de fondo segun el color guardado en la asignatura
        holder.itemView.setBackgroundColor(Color.parseColor(asignatura.getColor()));

        // Accion del boton editar
        holder.btnEditar.setOnClickListener(v -> listener.onEditarClick(asignatura));

        // Accion del boton eliminar
        holder.btnEliminar.setOnClickListener(v -> listener.onEliminarClick(asignatura));
    }

    @Override
    public int getItemCount() {
        // Devuelve el numero total de asignaturas
        return listaAsignaturas.size();
    }
}
