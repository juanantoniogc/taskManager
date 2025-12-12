package com.example.taskmanager.crud;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.taskmanager.ConexionSQLiteHelper;
import com.example.taskmanager.entidades.Tarea;

import java.util.ArrayList;

public class TareaDAO {

    // Base de datos SQLite
    private SQLiteDatabase db;

    // Helper para la conexion con la base de datos
    private ConexionSQLiteHelper conn;

    /**
     * Constructor del DAO
     *
     * @param context contexto de la aplicacion
     */
    public TareaDAO(Context context) {
        conn = new ConexionSQLiteHelper(context, "taskmanager.db", null, 1);
    }

    /**
     * Inserta una nueva tarea en la base de datos
     *
     * @param tarea objeto Tarea a insertar
     * @return id de la tarea insertada
     */
    public long insertarTarea(Tarea tarea) {
        db = conn.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("titulo", tarea.getTitulo());
        values.put("estado", tarea.getEstado());
        values.put("fechaLimite", tarea.getFechaLimite());
        values.put("id_asignatura", tarea.getIdAsignatura());
        values.put("id_usuario", tarea.getIdUsuario());

        long id = db.insert("tarea", null, values);
        db.close();
        return id;
    }

    /**
     * Obtiene una tarea a partir de su id
     *
     * @param id id de la tarea
     * @return objeto Tarea o null si no existe
     */
    public Tarea obtenerTarea(int id) {
        db = conn.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM tarea WHERE idTarea = ?",
                new String[]{String.valueOf(id)}
        );

        if (cursor != null) {
            cursor.moveToFirst();

            Tarea tarea = new Tarea(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getInt(4),
                    cursor.getInt(5)
            );

            cursor.close();
            db.close();
            return tarea;
        }

        db.close();
        return null;
    }

    /**
     * Obtiene todas las tareas de la base de datos
     *
     * @return lista con todas las tareas
     */
    public ArrayList<Tarea> obtenerTareas() {
        db = conn.getReadableDatabase();
        ArrayList<Tarea> tareas = new ArrayList<>();

        Cursor cursor = db.rawQuery("SELECT * FROM tarea", null);

        if (cursor != null) {
            while (cursor.moveToNext()) {
                tareas.add(new Tarea(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getInt(4),
                        cursor.getInt(5)
                ));
            }
            cursor.close();
        }

        db.close();
        return tareas;
    }

    /**
     * Obtiene las tareas asociadas a un usuario concreto
     *
     * @param usuarioId id del usuario
     * @return lista de tareas del usuario
     */
    public ArrayList<Tarea> obtenerTareasPorUsuario(int usuarioId) {
        db = conn.getReadableDatabase();
        ArrayList<Tarea> tareasUsuario = new ArrayList<>();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM tarea WHERE id_usuario = ?",
                new String[]{String.valueOf(usuarioId)}
        );

        if (cursor != null) {
            while (cursor.moveToNext()) {
                @SuppressLint("Range")
                Tarea tarea = new Tarea(
                        cursor.getInt(cursor.getColumnIndex("idTarea")),
                        cursor.getString(cursor.getColumnIndex("titulo")),
                        cursor.getString(cursor.getColumnIndex("estado")),
                        cursor.getString(cursor.getColumnIndex("fechaLimite")),
                        cursor.getInt(cursor.getColumnIndex("id_asignatura")),
                        cursor.getInt(cursor.getColumnIndex("id_usuario"))
                );
                tareasUsuario.add(tarea);
            }
            cursor.close();
        }

        db.close();
        return tareasUsuario;
    }

    /**
     * Obtiene el color de una asignatura a partir de su id
     *
     * @param idAsignatura id de la asignatura
     * @return color de la asignatura o null si no existe
     */
    @SuppressLint("Range")
    public String obtenerColorAsignaturaPorId(int idAsignatura) {
        db = conn.getReadableDatabase();
        String color = null;

        Cursor cursor = db.rawQuery(
                "SELECT color FROM asignatura WHERE id_asignatura = ?",
                new String[]{String.valueOf(idAsignatura)}
        );

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                color = cursor.getString(cursor.getColumnIndex("color"));
            }
            cursor.close();
        }

        db.close();
        return color;
    }

    /**
     * Actualiza una tarea existente
     *
     * @param tarea objeto Tarea con los datos actualizados
     * @return true si se actualizo correctamente
     */
    public boolean actualizarTarea(Tarea tarea) {
        db = conn.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("titulo", tarea.getTitulo());
        values.put("estado", tarea.getEstado());
        values.put("fechaLimite", tarea.getFechaLimite());
        values.put("id_asignatura", tarea.getIdAsignatura());
        values.put("id_usuario", tarea.getIdUsuario());

        int rows = db.update(
                "tarea",
                values,
                "idTarea = ?",
                new String[]{String.valueOf(tarea.getIdTarea())}
        );

        db.close();
        return rows > 0;
    }

    /**
     * Elimina una tarea por su id
     *
     * @param id id de la tarea
     * @return true si se elimino correctamente
     */
    public boolean eliminarTarea(int id) {
        db = conn.getWritableDatabase();

        int rows = db.delete(
                "tarea",
                "idTarea = ?",
                new String[]{String.valueOf(id)}
        );

        db.close();
        return rows > 0;
    }

    /**
     * Elimina todas las tareas asociadas a un usuario
     *
     * @param usuarioId id del usuario
     */
    public void eliminarTareasPorUsuario(int usuarioId) {
        db = conn.getWritableDatabase();
        db.delete("tarea", "id_usuario = ?", new String[]{String.valueOf(usuarioId)});
        db.close();
    }
}
