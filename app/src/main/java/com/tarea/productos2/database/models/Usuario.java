package com.tarea.productos2.database.models;

public class Usuario {
    public static final String TABLE_NAME = "Usuario";

    public static final String COLUMN_ID = "idUsuario";
    public static final String COLUMN_NOMBRE = "nombre";
    public static final String COLUMN_FECHANACIMIENTO = "fechaNacimiento";
    public static final String COLUMN_GENERO = "genero";
    public static final String COLUMN_CORREO = "correo";
    public static final String COLUMN_CONTRASENA = "conttrasena";
    public static final String COLUMN_TIPOUSUARIO = "tipoUsuario";


    private int idUsuario;
    private String nombre;
    private String fechaNacimiento;
    private String genero;
    private String correo;
    private String contrasena;
    private String tipoUsuario;


    // Consulta Crear Tabla
    public static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_NAME + "("
                    + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + COLUMN_NOMBRE + " TEXT,"
                    + COLUMN_FECHANACIMIENTO + " TEXT,"
                    + COLUMN_GENERO + " TEXT,"
                    + COLUMN_CORREO + " TEXT,"
                    + COLUMN_CONTRASENA + " TEXT,"
                    + COLUMN_TIPOUSUARIO + " TEXT"
                    + ")";

    public Usuario() {
    }

    public Usuario(int idUsuario, String nombre, String fechaNacimiento, String genero, String correo, String contrasena, String tipoUsuario) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.genero = genero;
        this.correo = correo;
        this.contrasena = contrasena;
        this.tipoUsuario = tipoUsuario;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }
}
