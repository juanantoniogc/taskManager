package com.example.taskmanager.crud;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.taskmanager.ConexionSQLiteHelper;
import com.example.taskmanager.entidades.Asignatura;
import com.example.taskmanager.utilidades.Utilidades;
import java.util.ArrayList;
public class AsignaturaDAO {
    private ConexionSQLiteHelper conn;
    public AsignaturaDAO(Context context) {
        conn = new ConexionSQLiteHelper(context, "bd_task_manager", null, 1);
    }
    // --------- CREATE ---------
    public int insertar(Asignatura asignatura) {
        SQLiteDatabase db = conn.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(Utilidades.CAMPO_NOMBRE_ASIGNATURA, asignatura.getNombre());
        values.put(Utilidades.CAMPO_DESCRIPCION_ASIGNATURA, asignatura.getDescripcion());
        values.put(Utilidades.CAMPO_COLOR_ASIGNATURA, asignatura.getColor());
        db.insert(Utilidades.TABLA_ASIGNATURA, null, values);
        db.close();
        return asignatura.getId();
    }
    // --------- READ ---------
    public ArrayList < Asignatura > obtenerTodos() {
        ArrayList < Asignatura > lista = new ArrayList < > ();
        SQLiteDatabase db = conn.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + Utilidades.TABLA_ASIGNATURA, null);
        if(cursor.moveToFirst()) {
            do {
                Asignatura a = new Asignatura();
                a.setId(cursor.getInt(0)); // ID
                a.setNombre(cursor.getString(1)); // Nombre
                a.setDescripcion(cursor.getString(2)); // Descripción
                a.setColor(cursor.getString(3)); // Color
                lista.add(a);
            } while(cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }
    // --------- UPDATE ---------
    public int actualizar(Asignatura asignatura) {
        SQLiteDatabase db = conn.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(Utilidades.CAMPO_NOMBRE_ASIGNATURA, asignatura.getNombre());
        values.put(Utilidades.CAMPO_DESCRIPCION_ASIGNATURA, asignatura.getDescripcion());
        values.put(Utilidades.CAMPO_COLOR_ASIGNATURA, asignatura.getColor());
        String whereClause = Utilidades.CAMPO_ID_ASIGNATURA + "=?";
        String[] whereArgs = {
                String.valueOf(asignatura.getId())
        };
        return db.update(Utilidades.TABLA_ASIGNATURA, values, whereClause, whereArgs);
    }
    // --------- DELETE ---------
    public int eliminar(int id) {
        SQLiteDatabase db = conn.getWritableDatabase();
        return db.delete(Utilidades.TABLA_ASIGNATURA, Utilidades.CAMPO_ID_ASIGNATURA + "=?", new String[] {
                String.valueOf(id)
        });
    }
}