package com.example.taskmanager.adaptadores;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanager.R;
import com.example.taskmanager.crud.TareaDAO;
import com.example.taskmanager.entidades.Tarea;

import java.util.List;

public class TareaAdapter extends RecyclerView.Adapter<TareaAdapter.TareaViewHolder> {

    // Lista de tareas que se van a mostrar
    private List<Tarea> listaTareas;

    // Contexto necesario para inflar layouts
    private Context context;

    // DAO para gestionar operaciones sobre tareas
    private TareaDAO tareaDAO;

    /**
     * Constructor del adaptador
     *
     * @param listaTareas lista de tareas
     * @param context contexto de la aplicacion
     * @param tareaDAO DAO para acceder a la base de datos
     */
    public TareaAdapter(List<Tarea> listaTareas, Context context, TareaDAO tareaDAO) {
        this.listaTareas = listaTareas;
        this.context = context;
        this.tareaDAO = tareaDAO;
    }

    @NonNull
    @Override
    public TareaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Se infla el layout del item de tarea
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_tarea, parent, false);
        return new TareaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TareaViewHolder holder, int position) {
        // Se obtiene la tarea correspondiente a la posicion actual
        Tarea tarea = listaTareas.get(position);

        // Se muestran los datos principales de la tarea
        holder.textViewTitulo.setText(tarea.getTitulo());
        holder.textViewEstado.setText(tarea.getEstado());
        holder.textViewFecha.setText(tarea.getFechaLimite());

        // Se obtiene el color de la asignatura asociada a la tarea
        String colorAsignatura = tareaDAO.obtenerColorAsignaturaPorId(
                tarea.getIdAsignatura()
        );

        // Se aplica el color de fondo si existe
        if (colorAsignatura != null) {
            holder.itemView.setBackgroundColor(Color.parseColor(colorAsignatura));
        }

        // Accion para cambiar el estado de la tarea
        holder.btnEditar.setOnClickListener(v -> {
            String nuevoEstado = tarea.getEstado().equals("Pendiente")
                    ? "Completada"
                    : "Pendiente";

            tarea.setEstado(nuevoEstado);
            tareaDAO.actualizarTarea(tarea);
            notifyDataSetChanged();
        });

        // Accion para eliminar la tarea
        holder.btnEliminar.setOnClickListener(v -> {
            tareaDAO.eliminarTarea(tarea.getIdTarea());
            listaTareas.remove(position);
            notifyItemRemoved(position);
        });
    }

    @Override
    public int getItemCount() {
        // Devuelve el numero total de tareas
        return listaTareas.size();
    }

    /**
     * ViewHolder que contiene las vistas de cada item de tarea.
     */
    public static class TareaViewHolder extends RecyclerView.ViewHolder {

        TextView textViewTitulo, textViewEstado, textViewFecha;
        Button btnEditar, btnEliminar;

        public TareaViewHolder(View itemView) {
            super(itemView);

            // Referencias a los elementos del layout
            textViewTitulo = itemView.findViewById(R.id.textViewTitulo);
            textViewEstado = itemView.findViewById(R.id.textViewEstado);
            textViewFecha = itemView.findViewById(R.id.textViewFecha);
            btnEditar = itemView.findViewById(R.id.btnEditar);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }
}
