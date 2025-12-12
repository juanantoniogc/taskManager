package com.example.taskmanager.utilidades;

public class Utilidades {

    // Constantes campos tabla usuario
    public static final String TABLA_USUARIO = "usuario";
    public static final String CAMPO_ID_USUARIO = "id_usuario";
    public static final String CAMPO_NOMBRE_USUARIO = "nombre";
    public static final String CAMPO_EMAIL_USUARIO = "email";
    public static final String CAMPO_IMAGEN_USUARIO = "imagen";

    public static final String CREAR_TABLA_USUARIO = "CREATE TABLE " +
            TABLA_USUARIO + " (" +
            CAMPO_ID_USUARIO + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            CAMPO_NOMBRE_USUARIO + " TEXT, " +
            CAMPO_EMAIL_USUARIO + " TEXT, " +
            CAMPO_IMAGEN_USUARIO + " INTEGER)";

    public static final String TABLA_ASIGNATURA = "asignatura";
    public static final String CAMPO_ID_ASIGNATURA = "id_asignatura";
    public static final String CAMPO_NOMBRE_ASIGNATURA = "nombre";
    public static final String CAMPO_DESCRIPCION_ASIGNATURA = "descripcion";
    public static final String CAMPO_COLOR_ASIGNATURA = "color";
    public static final String CAMPO_ID_USUARIO_ASIGNATURA = "id_usuario";

    public static final String CREAR_TABLA_ASIGNATURA = "CREATE TABLE " +
            TABLA_ASIGNATURA + " (" +
            CAMPO_ID_ASIGNATURA + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            CAMPO_NOMBRE_ASIGNATURA + " TEXT, " +
            CAMPO_DESCRIPCION_ASIGNATURA + " TEXT, " +
            CAMPO_COLOR_ASIGNATURA + " TEXT, " +
            CAMPO_ID_USUARIO_ASIGNATURA + " INTEGER, " +
            "FOREIGN KEY (" + CAMPO_ID_USUARIO_ASIGNATURA + ") REFERENCES " + TABLA_USUARIO + " (" + CAMPO_ID_USUARIO + "))";


    public static final String TABLA_TAREA = "tarea";
    public static final String CAMPO_ID_TAREA = "idTarea";
    public static final String CAMPO_TITULO_TAREA = "titulo";
    public static final String CAMPO_ESTADO_TAREA = "estado";
    public static final String CAMPO_FECHA_LIMITE_TAREA = "fechaLimite";
    public static final String CAMPO_ID_ASIGNATURA_TAREA = "id_asignatura";
    public static final String CAMPO_ID_USUARIO_TAREA = "id_usuario";

    public static final String CREAR_TABLA_TAREA = "CREATE TABLE " +
            TABLA_TAREA + " (" +
            CAMPO_ID_TAREA + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            CAMPO_TITULO_TAREA + " TEXT, " +
            CAMPO_ESTADO_TAREA + " TEXT, " +
            CAMPO_FECHA_LIMITE_TAREA + " TEXT, " +
            CAMPO_ID_ASIGNATURA_TAREA + " INTEGER, " +
            CAMPO_ID_USUARIO_TAREA + " INTEGER, " +
            "FOREIGN KEY (" + CAMPO_ID_ASIGNATURA_TAREA + ") REFERENCES " + TABLA_ASIGNATURA + " (" + CAMPO_ID_ASIGNATURA + "), " +
            "FOREIGN KEY (" + CAMPO_ID_USUARIO_TAREA + ") REFERENCES " + TABLA_USUARIO + " (" + CAMPO_ID_USUARIO + "))";

    public static final String TABLA_SESION_ESTUDIO = "sesion_estudio";
    public static final String CAMPO_ID_SESION_ESTUDIO = "idSesion";
    public static final String CAMPO_FECHA_SESION_ESTUDIO = "fecha";
    public static final String CAMPO_RESUMEN_SESION_ESTUDIO = "resumen";
    public static final String CAMPO_DURACION_SESION_ESTUDIO = "duracion";
    public static final String CAMPO_ID_USUARIO_SESION_ESTUDIO = "id_usuario";
    public static final String CAMPO_ID_TAREA_SESION_ESTUDIO = "id_tarea";

    public static final String CREAR_TABLA_SESION_ESTUDIO = "CREATE TABLE " +
            TABLA_SESION_ESTUDIO + " (" +
            CAMPO_ID_SESION_ESTUDIO + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            CAMPO_FECHA_SESION_ESTUDIO + " TEXT, " +
            CAMPO_RESUMEN_SESION_ESTUDIO + " TEXT, " +
            CAMPO_DURACION_SESION_ESTUDIO + " INTEGER, " +
            CAMPO_ID_USUARIO_SESION_ESTUDIO + " INTEGER, " +
            CAMPO_ID_TAREA_SESION_ESTUDIO + " INTEGER, " +
            "FOREIGN KEY (" + CAMPO_ID_USUARIO_SESION_ESTUDIO + ") REFERENCES " + TABLA_USUARIO + " (" + CAMPO_ID_USUARIO + "), " +
            "FOREIGN KEY (" + CAMPO_ID_TAREA_SESION_ESTUDIO + ") REFERENCES " + TABLA_TAREA + " (" + CAMPO_ID_TAREA + "))";
}
