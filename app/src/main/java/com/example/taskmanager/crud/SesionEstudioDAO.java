package com.example.taskmanager.crud;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.taskmanager.ConexionSQLiteHelper;
import com.example.taskmanager.entidades.SesionEstudio;
import com.example.taskmanager.utilidades.Utilidades;
import java.util.ArrayList;
public class SesionEstudioDAO {
    private ConexionSQLiteHelper conn;
    public SesionEstudioDAO(Context context) {
        conn = new ConexionSQLiteHelper(context, "bd_task_manager", null, 1);
    }
    // --------- CREATE ---------
    public int insertar(SesionEstudio sesionEstudio) {
        SQLiteDatabase db = conn.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(Utilidades.CAMPO_FECHA_SESION_ESTUDIO, sesionEstudio.getFecha());
        values.put(Utilidades.CAMPO_RESUMEN_SESION_ESTUDIO, sesionEstudio.getResumen());
        values.put(Utilidades.CAMPO_DURACION_SESION_ESTUDIO, sesionEstudio.getDuracion());
        values.put(Utilidades.CAMPO_ID_USUARIO_SESION_ESTUDIO, sesionEstudio.getId());
        db.insert(Utilidades.TABLA_SESION_ESTUDIO, null, values);
        db.close();
        return sesionEstudio.getId();
    }
    // --------- READ ---------
    public ArrayList < SesionEstudio > obtenerTodos() {
        ArrayList < SesionEstudio > lista = new ArrayList < > ();
        SQLiteDatabase db = conn.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + Utilidades.TABLA_SESION_ESTUDIO, null);
        if(cursor.moveToFirst()) {
            do {
                SesionEstudio s = new SesionEstudio();
                s.setId(cursor.getInt(0)); // ID
                s.setFecha(cursor.getString(1)); // Fecha
                s.setResumen(cursor.getString(2)); // Resumen
                s.setDuracion(cursor.getInt(3)); // Duración
                s.setId(cursor.getInt(4)); // ID Usuario
                lista.add(s);
            } while(cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }
    // --------- UPDATE ---------
    public int actualizar(SesionEstudio sesionEstudio) {
        SQLiteDatabase db = conn.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(Utilidades.CAMPO_FECHA_SESION_ESTUDIO, sesionEstudio.getFecha());
        values.put(Utilidades.CAMPO_RESUMEN_SESION_ESTUDIO, sesionEstudio.getResumen());
        values.put(Utilidades.CAMPO_DURACION_SESION_ESTUDIO, sesionEstudio.getDuracion());
        values.put(Utilidades.CAMPO_ID_USUARIO_SESION_ESTUDIO, sesionEstudio.getId());
        String whereClause = Utilidades.CAMPO_ID_SESION_ESTUDIO + "=?";
        String[] whereArgs = {
                String.valueOf(sesionEstudio.getId())
        };
        return db.update(Utilidades.TABLA_SESION_ESTUDIO, values, whereClause, whereArgs);
    }
    // --------- DELETE ---------
    public int eliminar(int id) {
        SQLiteDatabase db = conn.getWritableDatabase();
        return db.delete(Utilidades.TABLA_SESION_ESTUDIO, Utilidades.CAMPO_ID_SESION_ESTUDIO + "=?", new String[] {
                String.valueOf(id)
        });
    }
    public int obtenerTotalSesiones() {
        SQLiteDatabase db = conn.getReadableDatabase();

        String query = "SELECT COUNT(*) FROM sesion_estudio";
        Cursor cursor = db.rawQuery(query, null);

        int totalSesiones = 0;
        if (cursor.moveToFirst()) {
            totalSesiones = cursor.getInt(0);
        }

        cursor.close();
        db.close();
        return totalSesiones;
    }
}