package com.tarea.productos2.database.models;

public class ItemListaCompra {
    public static final String TABLE_NAME = "ItemListaCompra";

    public static final String COLUMN_ID = "idItemLista";
    public static final String COLUMN_IDLISTACOMPRA = "idListaCompra";
    public static final String COLUMN_IDINGREDIENTE = "idIngrediente";
    public static final String COLUMN_CANTIDAD= "cantidad";
    public static final String COLUMN_UNIDAD = "unidad";
    public static final String COLUMN_COMPRADO = "comprado";

    private int idItemLista;
    private int idListaCompra;
    private int idIngrediente;
    private int cantidad;
    private String unidad;
    private int comprado;

    public static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_NAME + "("
                    + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + COLUMN_IDLISTACOMPRA + " INTEGER,"
                    + COLUMN_IDINGREDIENTE + " INTEGER,"
                    + COLUMN_CANTIDAD + " INTEGER,"
                    + COLUMN_UNIDAD + " TEXT,"
                    + COLUMN_COMPRADO + " INTEGER"
                    + ")";

    public ItemListaCompra() {
    }

    public ItemListaCompra(int idItemLista,int idListaCompra,int idIngrediente, int cantidad, String unidad, int comprado) {
        this.idItemLista = idItemLista;
        this.idListaCompra = idListaCompra;
        this.idIngrediente = idIngrediente;
        this.cantidad = cantidad;
        this.unidad = unidad;
        this.comprado = comprado;

    }

    public int getIdItemLista() {
        return idItemLista;
    }

    public void setIdItemLista(int idItemLista) {
        this.idItemLista = idItemLista;
    }

    public int getIdListaCompra() {
        return idListaCompra;
    }

    public void setIdListaCompra(int idListaCompra) {
        this.idListaCompra = idListaCompra;
    }

    public int getIdIngrediente() {
        return idIngrediente;
    }

    public void setIdIngrediente(int idIngrediente) {
        this.idIngrediente = idIngrediente;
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

    public int getComprado() {
        return comprado;
    }

    public void setComprado(int comprado) {
        this.comprado = comprado;
    }
}
