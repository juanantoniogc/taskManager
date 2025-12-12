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
import com.example.taskmanager.crud.AsignaturaDAO;
import com.example.taskmanager.crud.SesionEstudioDAO;
import com.example.taskmanager.entidades.Asignatura;
import com.example.taskmanager.entidades.SesionEstudio;

import java.util.List;

public class SesionEstudioAdapter extends RecyclerView.Adapter<SesionEstudioAdapter.ViewHolder> {

    /**
     * Interfaz para manejar la accion de editar una sesion
     */
    public interface OnSesionClickListener {
        void onEditarSesion(SesionEstudio sesion);
    }

    // Lista de sesiones que se van a mostrar
    private final List<SesionEstudio> listaSesiones;

    // DAO para gestionar operaciones sobre sesiones
    private final SesionEstudioDAO sesionDAO;

    // DAO para obtener la asignatura asociada a la sesion
    private final AsignaturaDAO asignaturaDAO;

    // Listener para las acciones del usuario
    private final OnSesionClickListener listener;

    /**
     * Constructor del adaptador
     *
     * @param context contexto de la aplicacion
     * @param listaSesiones lista de sesiones de estudio
     * @param listener listener para la accion de editar
     */
    public SesionEstudioAdapter(Context context, List<SesionEstudio> listaSesiones, OnSesionClickListener listener) {
        this.listaSesiones = listaSesiones;
        this.listener = listener;
        this.sesionDAO = new SesionEstudioDAO(context);
        this.asignaturaDAO = new AsignaturaDAO(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Se infla el layout del item de sesion de estudio
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_sesion_estudio, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        // Se obtiene la sesion correspondiente a la posicion actual
        SesionEstudio sesion = listaSesiones.get(position);

        // Se muestran los datos principales de la sesion
        holder.textViewFecha.setText(sesion.getFecha());
        holder.textViewDuracion.setText("Duracion: " + sesion.getDuracion() + " min");
        holder.textViewResumen.setText(sesion.getResumen());

        // Se obtiene la asignatura asociada a la tarea de la sesion
        Asignatura asignatura = asignaturaDAO.obtenerAsignaturaPorTarea(sesion.getIdTarea());
        if (asignatura != null) {
            holder.textViewAsignatura.setText(asignatura.getNombre());
            try {
                // Se aplica el color de la asignatura
                holder.viewColorAsignatura.setBackgroundColor(
                        Color.parseColor(asignatura.getColor())
                );
            } catch (Exception e) {
                // Color por defecto si el formato no es valido
                holder.viewColorAsignatura.setBackgroundColor(Color.GRAY);
            }
        } else {
            // Caso en el que no hay asignatura asociada
            holder.textViewAsignatura.setText("Sin asignatura");
            holder.viewColorAsignatura.setBackgroundColor(Color.GRAY);
        }

        // Accion para editar la sesion
        holder.btnEditar.setOnClickListener(v -> listener.onEditarSesion(sesion));

        // Accion para eliminar la sesion
        holder.btnEliminar.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;

            boolean ok = sesionDAO.eliminarSesionEstudio(
                    listaSesiones.get(pos).getIdSesion()
            );

            if (ok) {
                listaSesiones.remove(pos);
                notifyItemRemoved(pos);
                notifyItemRangeChanged(pos, listaSesiones.size());
            }
        });
    }

    @Override
    public int getItemCount() {
        // Devuelve el numero total de sesiones
        return listaSesiones.size();
    }

    /**
     * ViewHolder que contiene las vistas de cada item de sesion.
     */
    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView textViewFecha, textViewDuracion, textViewResumen;
        TextView textViewAsignatura;
        View viewColorAsignatura;
        Button btnEditar, btnEliminar;

        ViewHolder(@NonNull View itemView) {
            super(itemView);

            // Referencias a los elementos del layout
            textViewFecha = itemView.findViewById(R.id.textViewFechaSesion);
            textViewDuracion = itemView.findViewById(R.id.textViewDuracionSesion);
            textViewResumen = itemView.findViewById(R.id.textViewResumenSesion);
            textViewAsignatura = itemView.findViewById(R.id.textViewAsignatura);
            viewColorAsignatura = itemView.findViewById(R.id.viewColorAsignatura);
            btnEditar = itemView.findViewById(R.id.btnEditarSesion);
            btnEliminar = itemView.findViewById(R.id.btnEliminarSesion);
        }
    }
}
