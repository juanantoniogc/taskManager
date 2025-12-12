package com.example.taskmanager.crud;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.taskmanager.ConexionSQLiteHelper;
import com.example.taskmanager.entidades.SesionEstudio;

import java.util.ArrayList;

public class SesionEstudioDAO {

    // Base de datos SQLite
    private SQLiteDatabase db;

    // Helper para abrir y gestionar la base de datos
    private ConexionSQLiteHelper conn;

    /**
     * Constructor del DAO
     *
     * @param context contexto de la aplicacion
     */
    public SesionEstudioDAO(Context context) {
        conn = new ConexionSQLiteHelper(context, "taskmanager.db", null, 1);
    }

    /**
     * Inserta una sesion de estudio en la base de datos
     *
     * @param sesionEstudio sesion a insertar
     * @return id de la sesion insertada
     */
    public long insertarSesionEstudio(SesionEstudio sesionEstudio) {
        db = conn.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("fecha", sesionEstudio.getFecha());
        values.put("resumen", sesionEstudio.getResumen());
        values.put("duracion", sesionEstudio.getDuracion());
        values.put("id_usuario", sesionEstudio.getIdUsuario());
        values.put("id_tarea", sesionEstudio.getIdTarea());

        long id = db.insert("sesion_estudio", null, values);
        db.close();
        return id;
    }

    /**
     * Obtiene una sesion de estudio por su id
     *
     * @param id id de la sesion
     * @return sesion encontrada o null si no existe
     */
    public SesionEstudio obtenerSesionEstudio(int id) {
        db = conn.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM sesion_estudio WHERE idSesion = ?",
                new String[]{String.valueOf(id)}
        );

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                SesionEstudio sesionEstudio = new SesionEstudio(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getInt(3),
                        cursor.getInt(4),
                        cursor.getInt(5)
                );

                cursor.close();
                db.close();
                return sesionEstudio;
            }
            cursor.close();
        }

        db.close();
        return null;
    }

    /**
     * Obtiene todas las sesiones de estudio
     *
     * @return lista con todas las sesiones
     */
    public ArrayList<SesionEstudio> obtenerSesionesEstudio() {
        db = conn.getReadableDatabase();
        ArrayList<SesionEstudio> sesiones = new ArrayList<>();

        Cursor cursor = db.rawQuery("SELECT * FROM sesion_estudio", null);

        if (cursor != null) {
            while (cursor.moveToNext()) {
                sesiones.add(new SesionEstudio(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getInt(3),
                        cursor.getInt(4),
                        cursor.getInt(5)
                ));
            }
            cursor.close();
        }

        db.close();
        return sesiones;
    }

    /**
     * Obtiene las sesiones de estudio de un usuario concreto
     *
     * @param usuarioId id del usuario
     * @return lista de sesiones del usuario
     */
    public ArrayList<SesionEstudio> obtenerSesionesPorUsuario(int usuarioId) {
        db = conn.getReadableDatabase();
        ArrayList<SesionEstudio> sesiones = new ArrayList<>();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM sesion_estudio WHERE id_usuario = ?",
                new String[]{String.valueOf(usuarioId)}
        );

        if (cursor != null) {
            while (cursor.moveToNext()) {
                sesiones.add(new SesionEstudio(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getInt(3),
                        cursor.getInt(4),
                        cursor.getInt(5)
                ));
            }
            cursor.close();
        }

        db.close();
        return sesiones;
    }

    /**
     * Actualiza una sesion de estudio existente
     *
     * @param sesionEstudio sesion con los datos nuevos
     * @return true si se actualizo correctamente
     */
    public boolean actualizarSesionEstudio(SesionEstudio sesionEstudio) {
        db = conn.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("fecha", sesionEstudio.getFecha());
        values.put("resumen", sesionEstudio.getResumen());
        values.put("duracion", sesionEstudio.getDuracion());
        values.put("id_usuario", sesionEstudio.getIdUsuario());
        values.put("id_tarea", sesionEstudio.getIdTarea());

        int rows = db.update(
                "sesion_estudio",
                values,
                "idSesion = ?",
                new String[]{String.valueOf(sesionEstudio.getIdSesion())}
        );

        db.close();
        return rows > 0;
    }

    /**
     * Elimina una sesion de estudio por su id
     *
     * @param id id de la sesion
     * @return true si se elimino correctamente
     */
    public boolean eliminarSesionEstudio(int id) {
        db = conn.getWritableDatabase();

        int rows = db.delete(
                "sesion_estudio",
                "idSesion = ?",
                new String[]{String.valueOf(id)}
        );

        db.close();
        return rows > 0;
    }

    /**
     * Elimina todas las sesiones de un usuario
     *
     * @param usuarioId id del usuario
     */
    public void eliminarSesionesPorUsuario(int usuarioId) {
        db = conn.getWritableDatabase();
        db.delete("sesion_estudio", "id_usuario = ?", new String[]{String.valueOf(usuarioId)});
        db.close();
    }
}
