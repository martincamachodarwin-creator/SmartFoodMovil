package com.tarea.productos2.database.models;

public class ListaCompra
{
    public static final String TABLE_NAME = "ListaCompra";

    public static final String COLUMN_ID = "idListaCompra";
    public static final String COLUMN_NOMBRE = "nombre";
    public static final String COLUMN_IDUSUARIO= "idUsuario";

    private int idListaCompra;
    private String nombre;
    private int idUsuario;

    public static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_NAME + "("
                    + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + COLUMN_NOMBRE + " TEXT,"
                    + COLUMN_IDUSUARIO + " INTEGER"
                    + ")";

    public ListaCompra() {
    }

    public ListaCompra(int idListaCompra, String nombre, int idUsuario) {
        this.idListaCompra = idListaCompra;
        this.nombre = nombre;
        this.idUsuario = idUsuario;

    }

    public int getIdListaCompra() {
        return idListaCompra;
    }

    public void setIdListaCompra(int idListaCompra) {
        this.idListaCompra = idListaCompra;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
}
