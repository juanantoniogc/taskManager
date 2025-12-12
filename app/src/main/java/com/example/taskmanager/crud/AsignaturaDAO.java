package com.example.taskmanager.crud;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.taskmanager.ConexionSQLiteHelper;
import com.example.taskmanager.entidades.Asignatura;

import java.util.ArrayList;

public class AsignaturaDAO {

    // Base de datos SQLite
    private SQLiteDatabase db;

    // Helper para la conexion con la base de datos
    private ConexionSQLiteHelper conn;

    /**
     * Constructor del DAO
     *
     * @param context contexto de la aplicacion
     */
    public AsignaturaDAO(Context context) {
        conn = new ConexionSQLiteHelper(context, "taskmanager.db", null, 1);
    }

    /**
     * Inserta una nueva asignatura en la base de datos
     *
     * @param asignatura objeto Asignatura a insertar
     * @return id de la asignatura insertada
     */
    public long insertarAsignatura(Asignatura asignatura) {
        db = conn.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("nombre", asignatura.getNombre());
        values.put("descripcion", asignatura.getDescripcion());
        values.put("color", asignatura.getColor());
        values.put("id_usuario", asignatura.getIdUsuario());

        long id = db.insert("asignatura", null, values);
        db.close();
        return id;
    }

    /**
     * Obtiene una asignatura a partir de su id
     *
     * @param id id de la asignatura
     * @return objeto Asignatura o null si no existe
     */
    public Asignatura obtenerAsignatura(int id) {
        db = conn.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM asignatura WHERE id_asignatura = ?",
                new String[]{String.valueOf(id)}
        );

        if (cursor != null) {
            cursor.moveToFirst();

            Asignatura asignatura = new Asignatura(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getInt(4)
            );

            cursor.close();
            db.close();
            return asignatura;
        }

        db.close();
        return null;
    }

    /**
     * Obtiene todas las asignaturas de la base de datos
     *
     * @return lista con todas las asignaturas
     */
    public ArrayList<Asignatura> obtenerAsignaturas() {
        db = conn.getReadableDatabase();
        ArrayList<Asignatura> asignaturas = new ArrayList<>();

        Cursor cursor = db.rawQuery("SELECT * FROM asignatura", null);

        if (cursor != null) {
            while (cursor.moveToNext()) {
                asignaturas.add(
                        new Asignatura(
                                cursor.getInt(0),
                                cursor.getString(1),
                                cursor.getString(2),
                                cursor.getString(3),
                                cursor.getInt(4)
                        )
                );
            }
            cursor.close();
        }

        db.close();
        return asignaturas;
    }

    /**
     * Obtiene la asignatura asociada a una tarea concreta
     *
     * @param idTarea id de la tarea
     * @return objeto Asignatura o null si no existe
     */
    public Asignatura obtenerAsignaturaPorTarea(int idTarea) {
        db = conn.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT a.* FROM asignatura a " +
                        "INNER JOIN tarea t ON a.id_asignatura = t.id_asignatura " +
                        "WHERE t.idTarea = ?",
                new String[]{String.valueOf(idTarea)}
        );

        if (cursor != null && cursor.moveToFirst()) {
            Asignatura asignatura = new Asignatura(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getInt(4)
            );

            cursor.close();
            db.close();
            return asignatura;
        }

        if (cursor != null) cursor.close();
        db.close();
        return null;
    }

    /**
     * Obtiene las asignaturas asociadas a un usuario
     *
     * @param usuarioId id del usuario
     * @return lista de asignaturas del usuario
     */
    @SuppressLint("Range")
    public ArrayList<Asignatura> obtenerAsignaturasPorUsuario(int usuarioId) {
        db = conn.getReadableDatabase();
        ArrayList<Asignatura> asignaturasUsuario = new ArrayList<>();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM asignatura WHERE id_usuario = ?",
                new String[]{String.valueOf(usuarioId)}
        );

        if (cursor != null) {
            while (cursor.moveToNext()) {
                Asignatura asignatura = new Asignatura(
                        cursor.getInt(cursor.getColumnIndex("id_asignatura")),
                        cursor.getString(cursor.getColumnIndex("nombre")),
                        cursor.getString(cursor.getColumnIndex("descripcion")),
                        cursor.getString(cursor.getColumnIndex("color")),
                        cursor.getInt(cursor.getColumnIndex("id_usuario"))
                );
                asignaturasUsuario.add(asignatura);
            }
            cursor.close();
        }

        db.close();
        return asignaturasUsuario;
    }

    /**
     * Actualiza los datos de una asignatura existente
     *
     * @param asignatura objeto Asignatura con los datos actualizados
     * @return true si se actualizo correctamente
     */
    public boolean actualizarAsignatura(Asignatura asignatura) {
        db = conn.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("nombre", asignatura.getNombre());
        values.put("descripcion", asignatura.getDescripcion());
        values.put("color", asignatura.getColor());
        values.put("id_usuario", asignatura.getIdUsuario());

        int rows = db.update(
                "asignatura",
                values,
                "id_asignatura = ?",
                new String[]{String.valueOf(asignatura.getIdAsignatura())}
        );

        db.close();
        return rows > 0;
    }

    /**
     * Elimina una asignatura y todas sus tareas asociadas
     *
     * @param idAsignatura id de la asignatura
     */
    public void eliminarAsignaturaYTareas(int idAsignatura) {
        db = conn.getWritableDatabase();

        // Se eliminan primero las tareas asociadas
        db.delete("tarea", "id_asignatura = ?", new String[]{String.valueOf(idAsignatura)});

        // Se elimina la asignatura
        db.delete("asignatura", "id_asignatura = ?", new String[]{String.valueOf(idAsignatura)});

        db.close();
    }

    /**
     * Elimina todas las asignaturas asociadas a un usuario
     *
     * @param usuarioId id del usuario
     */
    public void eliminarAsignaturasPorUsuario(int usuarioId) {
        db = conn.getWritableDatabase();
        db.delete("asignatura", "id_usuario = ?", new String[]{String.valueOf(usuarioId)});
        db.close();
    }
}
