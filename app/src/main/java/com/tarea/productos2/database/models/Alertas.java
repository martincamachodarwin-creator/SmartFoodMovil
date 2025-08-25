package com.tarea.productos2.database.models;

public class Alertas {
    public static final String TABLE_NAME = "Alerta";

    public static final String COLUMN_ID = "idAlerta";
    public static final String COLUMN_IDUSUARIO = "idUsuario";
    public static final String COLUMN_IDINGREDIENTEUSUARIO = "idIngredienteUsuario";
    public static final String COLUMN_NOMBREINGREDIENTE = "nombreIngrediente";
    public static final String COLUMN_FECHACADUCIDAD = "fechaCaducidad";
    public static final String COLUMN_FECHANOTIFICACION = "fechaNotificacion";
    public static final String COLUMN_LEIDO = "leido";

    private int idAlerta;
    private int idUsuario;
    private int idIngredienteUsuario;
    private String nombreIngrediente;
    private String fechaCaducidad;
    private String fechaNotificacion;
    private int leido;


    // Consulta Crear Tabla
    public static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_NAME + "("
                    + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + COLUMN_IDUSUARIO + " INTEGER,"
                    + COLUMN_IDINGREDIENTEUSUARIO + " INTEGER,"
                    + COLUMN_NOMBREINGREDIENTE + " TEXT,"
                    + COLUMN_FECHACADUCIDAD + " TEXT,"
                    + COLUMN_FECHANOTIFICACION + " TEXT,"
                    + COLUMN_LEIDO+ " INTEGER"
                    + ")";

    public Alertas() {
    }

    public Alertas(int idAlerta, int idUsuario, int idIngredienteUsuario, String nombreIngrediente, String fechaCaducidad, String fechaNotificacion, int leido) {
        this.idAlerta = idAlerta;
        this.idUsuario = idUsuario;
        this.idIngredienteUsuario = idIngredienteUsuario;
        this.nombreIngrediente = nombreIngrediente;
        this.fechaCaducidad = fechaCaducidad;
        this.fechaNotificacion = fechaNotificacion;
        this.leido = leido;
    }

    public int getIdAlerta() {
        return idAlerta;
    }

    public void setIdAlerta(int idAlerta) {
        this.idAlerta = idAlerta;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdIngredienteUsuario() {
        return idIngredienteUsuario;
    }

    public void setIdIngredienteUsuario(int idIngredienteUsuario) {
        this.idIngredienteUsuario = idIngredienteUsuario;
    }

    public String getNombreIngrediente() {
        return nombreIngrediente;
    }

    public void setNombreIngrediente(String nombreIngrediente) {
        this.nombreIngrediente = nombreIngrediente;
    }

    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(String fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public String getFechaNotificacion() {
        return fechaNotificacion;
    }

    public void setFechaNotificacion(String fechaNotificacion) {
        this.fechaNotificacion = fechaNotificacion;
    }

    public int getLeido() {
        return leido;
    }

    public void setLeido(int leido) {
        this.leido = leido;
    }
}
