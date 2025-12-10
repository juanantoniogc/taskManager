package com.example.taskmanager.crud;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.taskmanager.ConexionSQLiteHelper;
import com.example.taskmanager.entidades.Usuario;
import com.example.taskmanager.utilidades.Utilidades;
import java.util.ArrayList;
public class UsuarioDAO {
    private ConexionSQLiteHelper conn;
    public UsuarioDAO(Context context) {
        conn = new ConexionSQLiteHelper(context, "bd_task_manager", null, 1);
    }
    // --------- CREATE ---------
    public void insertar(Usuario usuario) {
        SQLiteDatabase db = conn.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(Utilidades.CAMPO_NOMBRE_USUARIO, usuario.getNombre());
        values.put(Utilidades.CAMPO_EMAIL_USUARIO, usuario.getEmail());
        values.put(Utilidades.CAMPO_IMAGEN_USUARIO, usuario.getImagen());
        db.insert(Utilidades.TABLA_USUARIO, null, values);
        db.close();
    }
    // --------- READ ---------
    public ArrayList < Usuario > obtenerTodos() {
        ArrayList < Usuario > lista = new ArrayList < > ();
        SQLiteDatabase db = conn.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + Utilidades.TABLA_USUARIO, null);
        if(cursor.moveToFirst()) {
            do {
                Usuario u = new Usuario();
                u.setId(cursor.getInt(0)); // ID
                u.setNombre(cursor.getString(1)); // Nombre
                u.setEmail(cursor.getString(2)); // Correo
                u.setImagen(cursor.getInt(3)); // Imagen (res recurso drawable)
                lista.add(u);
            } while(cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }
    // --------- UPDATE ---------
    public int actualizar(Usuario usuario) {
        SQLiteDatabase db = conn.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(Utilidades.CAMPO_NOMBRE_USUARIO, usuario.getNombre());
        values.put(Utilidades.CAMPO_EMAIL_USUARIO, usuario.getEmail());
        values.put(Utilidades.CAMPO_IMAGEN_USUARIO, usuario.getImagen());
        String whereClause = Utilidades.CAMPO_ID_USUARIO + "=?";
        String[] whereArgs = {
                String.valueOf(usuario.getId())
        };
        return db.update(Utilidades.TABLA_USUARIO, values, whereClause, whereArgs);
    }
    // --------- DELETE ---------
    public int eliminar(int id) {
        SQLiteDatabase db = conn.getWritableDatabase();

        return db.delete(Utilidades.TABLA_USUARIO, Utilidades.CAMPO_ID_USUARIO + "=?", new String[] {
                String.valueOf(id)
        });
    }
}