package com.example.taskmanager;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.taskmanager.utilidades.Utilidades;


public class ConexionSQLiteHelper extends SQLiteOpenHelper {

    public ConexionSQLiteHelper(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(Utilidades.CREAR_TABLA_USUARIO);
        db.execSQL(Utilidades.CREAR_TABLA_ASIGNATURA);
        db.execSQL(Utilidades.CREAR_TABLA_TAREA);
        db.execSQL(Utilidades.CREAR_TABLA_SESION_ESTUDIO);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int versionAntigua, int versionNueva) {
        db.execSQL("DROP TABLE IF EXISTS " + Utilidades.TABLA_USUARIO);
        db.execSQL("DROP TABLE IF EXISTS " + Utilidades.TABLA_ASIGNATURA);
        db.execSQL("DROP TABLE IF EXISTS " + Utilidades.TABLA_TAREA);
        db.execSQL("DROP TABLE IF EXISTS " + Utilidades.TABLA_SESION_ESTUDIO);
        onCreate(db);
    }
}
