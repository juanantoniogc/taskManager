package com.example.taskmanager.crud;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.taskmanager.ConexionSQLiteHelper;
import com.example.taskmanager.entidades.Tarea;
import com.example.taskmanager.utilidades.Utilidades;
import java.util.ArrayList;
public class TareaDAO {
    private ConexionSQLiteHelper conn;
    public TareaDAO(Context context) {
        conn = new ConexionSQLiteHelper(context, "bd_task_manager", null, 1);
    }
    // --------- CREATE ---------
    public void insertar(Tarea tarea) {
        SQLiteDatabase db = conn.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(Utilidades.CAMPO_TITULO_TAREA, tarea.getTitulo());
        values.put(Utilidades.CAMPO_ESTADO_TAREA, tarea.getEstado());
        values.put(Utilidades.CAMPO_FECHA_LIMITE_TAREA, tarea.getFechaLimite());
        values.put(Utilidades.CAMPO_ID_ASIGNATURA_TAREA, tarea.getId());
        db.insert(Utilidades.TABLA_TAREA, null, values);
        db.close();
    }
    // --------- READ ---------
    public ArrayList < Tarea > obtenerTodos() {
        ArrayList < Tarea > lista = new ArrayList < > ();
        SQLiteDatabase db = conn.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + Utilidades.TABLA_TAREA, null);
        if(cursor.moveToFirst()) {
            do {
                Tarea t = new Tarea();
                t.setId(cursor.getInt(0)); // ID
                t.setTitulo(cursor.getString(1)); // Título
                t.setEstado(cursor.getString(2)); // Estado
                t.setFechaLimite(cursor.getString(3)); // Fecha límite
                t.setId(cursor.getInt(4)); // ID Asignatura
                lista.add(t);
            } while(cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }
    // --------- UPDATE ---------
    public int actualizar(Tarea tarea) {
        SQLiteDatabase db = conn.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(Utilidades.CAMPO_TITULO_TAREA, tarea.getTitulo());
        values.put(Utilidades.CAMPO_ESTADO_TAREA, tarea.getEstado());
        values.put(Utilidades.CAMPO_FECHA_LIMITE_TAREA, tarea.getFechaLimite());
        values.put(Utilidades.CAMPO_ID_ASIGNATURA_TAREA, tarea.getId());
        String whereClause = Utilidades.CAMPO_ID_TAREA + "=?";
        String[] whereArgs = {
                String.valueOf(tarea.getId())
        };
        return db.update(Utilidades.TABLA_TAREA, values, whereClause, whereArgs);
    }
    // --------- DELETE ---------
    public int eliminar(int id) {
        SQLiteDatabase db = conn.getWritableDatabase();
        return db.delete(Utilidades.TABLA_TAREA, Utilidades.CAMPO_ID_TAREA + "=?", new String[] {
                String.valueOf(id)
        });
    }
}