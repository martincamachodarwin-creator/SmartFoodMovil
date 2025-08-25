package com.tarea.productos2.database.models;

public class IngredienteUsuario {
    public static final String TABLE_NAME = "IngredienteUsuario";

    public static final String COLUMN_ID = "idIngredienteUsuario";
    public static final String COLUMN_IDINGREDIENTE = "idIngrediente";
    public static final String COLUMN_IDUSUARIO = "idUsuario";
    public static final String COLUMN_FECHACADUCIDAD = "fechaCaducidad";
    public static final String COLUMN_CANTIDAD = "cantidad";
    public static final String COLUMN_UNIDAD = "unidad";
    public static final String COLUMN_UBICACION = "ubicacion";

    private int idIngredienteUsuario;
    private int idIngrediente;
    private int idUsuario;
    private String fechaCaducidad;
    private int cantidad;
    private String unidad;
    private String ubicacion;


    // Consulta Crear Tabla
    public static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_NAME + "("
                    + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + COLUMN_IDINGREDIENTE + " TEXT,"
                    + COLUMN_IDUSUARIO + " TEXT,"
                    + COLUMN_FECHACADUCIDAD + " TEXT,"
                    + COLUMN_CANTIDAD + " TEXT,"
                    + COLUMN_UNIDAD + " TEXT,"
                    + COLUMN_UBICACION+ " INTEGER"
                    + ")";

    public IngredienteUsuario() {
    }

    public IngredienteUsuario(int idIngredienteUsuario, int idIngrediente, int idUsuario, String fechaCaducidad
            , int cantidad,String unidad,String ubicacion) {
        this.idIngredienteUsuario = idIngredienteUsuario;
        this.idIngrediente = idIngrediente;
        this.idUsuario = idUsuario;
        this.fechaCaducidad = fechaCaducidad;
        this.cantidad = cantidad;
        this.unidad = unidad;
        this.ubicacion = ubicacion;
    }

    public int getIdIngredienteUsuario() {
        return idIngredienteUsuario;
    }

    public void setIdIngredienteUsuario(int idIngredienteUsuario) {
        this.idIngredienteUsuario = idIngredienteUsuario;
    }

    public int getIdIngrediente() {
        return idIngrediente;
    }

    public void setIdIngrediente(int idIngrediente) {
        this.idIngrediente = idIngrediente;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(String fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getUnidad() {
        return unidad;
    }

    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }
}
