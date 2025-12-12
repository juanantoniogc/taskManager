package com.example.taskmanager.crud;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.taskmanager.ConexionSQLiteHelper;
import com.example.taskmanager.entidades.Usuario;

import java.util.ArrayList;

public class UsuarioDAO {

    // Base de datos SQLite
    private SQLiteDatabase db;

    // Helper para la conexion con la base de datos
    private ConexionSQLiteHelper conn;

    /**
     * Constructor del DAO
     *
     * @param context contexto de la aplicacion
     */
    public UsuarioDAO(Context context) {
        conn = new ConexionSQLiteHelper(context, "taskmanager.db", null, 1);
    }

    /**
     * Inserta un nuevo usuario en la base de datos
     *
     * @param usuario objeto Usuario a insertar
     * @return id del usuario insertado
     */
    public long insertarUsuario(Usuario usuario) {
        db = conn.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("nombre", usuario.getNombre());
        values.put("email", usuario.getEmail());
        values.put("imagen", usuario.getImagen());

        long id = db.insert("usuario", null, values);
        db.close();
        return id;
    }

    /**
     * Obtiene un usuario a partir de su id
     *
     * @param id id del usuario
     * @return objeto Usuario o null si no existe
     */
    public Usuario obtenerUsuario(int id) {
        db = conn.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM usuario WHERE id_usuario = ?",
                new String[]{String.valueOf(id)}
        );

        if (cursor != null) {
            cursor.moveToFirst();

            Usuario usuario = new Usuario(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getInt(3)
            );

            cursor.close();
            db.close();
            return usuario;
        }

        db.close();
        return null;
    }

    /**
     * Obtiene todos los usuarios de la base de datos
     *
     * @return lista con todos los usuarios
     */
    public ArrayList<Usuario> obtenerUsuarios() {
        db = conn.getReadableDatabase();
        ArrayList<Usuario> usuarios = new ArrayList<>();

        Cursor cursor = db.rawQuery("SELECT * FROM usuario", null);

        if (cursor != null) {
            while (cursor.moveToNext()) {
                usuarios.add(new Usuario(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getInt(3)
                ));
            }
            cursor.close();
        }

        db.close();
        return usuarios;
    }

    /**
     * Actualiza los datos de un usuario existente
     *
     * @param usuario objeto Usuario con los datos nuevos
     * @return true si se actualizo correctamente
     */
    public boolean actualizarUsuario(Usuario usuario) {
        db = conn.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("nombre", usuario.getNombre());
        values.put("email", usuario.getEmail());
        values.put("imagen", usuario.getImagen());

        int rows = db.update(
                "usuario",
                values,
                "id_usuario = ?",
                new String[]{String.valueOf(usuario.getIdUsuario())}
        );

        db.close();
        return rows > 0;
    }

    /**
     * Elimina un usuario por su id
     *
     * @param usuarioId id del usuario
     */
    public void eliminarUsuario(int usuarioId) {
        db = conn.getWritableDatabase();
        db.delete("usuario", "id_usuario = ?", new String[]{String.valueOf(usuarioId)});
        db.close();
    }
}
