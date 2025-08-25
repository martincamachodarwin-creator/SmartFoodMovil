package com.tarea.productos2.database.models;

public class Ingrediente {
    public static final String TABLE_NAME = "Ingrediente";

    public static final String COLUMN_ID = "idIngrediente";
    public static final String COLUMN_NOMBRE = "nombreIngrediente";
    public static final String COLUMN_TIPOALIMENTO = "tipoAlimento";
    public static final String COLUMN_CATEGORIA = "categoria";
    public static final String COLUMN_FOTOBUENESTADO = "fotoBuenEstado";
    public static final String COLUMN_FOTOMALESTADO = "fotoMalEstado";
    public static final String COLUMN_UMBRALBUENESTADO = "umbralBuenEstado";
    public static final String COLUMN_UMBRALMALESTADO = "umbralMalEstado";

    private int idIngrediente;
    private String nombreIngrediente;
    private String tipoAlimento;
    private String categoria;
    private String fotoBuenEstado;
    private String fotoMalEstado;
    private int umbralBuenEstado;
    private int umbralMalEstado;



    // Consulta Crear Tabla
    public static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_NAME + "("
                    + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + COLUMN_NOMBRE + " TEXT,"
                    + COLUMN_TIPOALIMENTO + " TEXT,"
                    + COLUMN_CATEGORIA + " TEXT,"
                    + COLUMN_FOTOBUENESTADO + " TEXT,"
                    + COLUMN_FOTOMALESTADO + " TEXT,"
                    + COLUMN_UMBRALBUENESTADO+ " INTEGER,"
                    + COLUMN_UMBRALMALESTADO + " INTEGER"
                    + ")";

    public Ingrediente() {
    }

    public Ingrediente(int idIngrediente, String nombreIngrediente, String tipoAlimento, String categoria
                        , String fotoBuenEstado,String fotoMalEstado,int umbralBuenEstado, int umbralMalEstado) {
        this.idIngrediente = idIngrediente;
        this.nombreIngrediente = nombreIngrediente;
        this.tipoAlimento = tipoAlimento;
        this.categoria = categoria;
        this.fotoBuenEstado = fotoBuenEstado;
        this.fotoMalEstado = fotoMalEstado;
        this.umbralBuenEstado = umbralBuenEstado;
        this.umbralMalEstado = umbralMalEstado;

    }

    public int getIdIngrediente() {
        return idIngrediente;
    }

    public void setIdIngrediente(int idIngrediente) {
        this.idIngrediente = idIngrediente;
    }

    public String getNombreIngrediente() {
        return nombreIngrediente;
    }

    public void setNombreIngrediente(String nombreIngrediente) {
        this.nombreIngrediente = nombreIngrediente;
    }

    public String getTipoAlimento() {
        return tipoAlimento;
    }

    public void setTipoAlimento(String tipoAlimento) {
        this.tipoAlimento = tipoAlimento;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getFotoBuenEstado() {
        return fotoBuenEstado;
    }

    public void setFotoBuenEstado(String fotoBuenEstado) {
        this.fotoBuenEstado = fotoBuenEstado;
    }

    public String getFotoMalEstado() {
        return fotoMalEstado;
    }

    public void setFotoMalEstado(String fotoMalEstado) {
        this.fotoMalEstado = fotoMalEstado;
    }

    public int getUmbralBuenEstado() {
        return umbralBuenEstado;
    }

    public void setUmbralBuenEstado(int umbralBuenEstado) {
        this.umbralBuenEstado = umbralBuenEstado;
    }

    public int getUmbralMalEstado() {
        return umbralMalEstado;
    }

    public void setUmbralMalEstado(int umbralMalEstado) {
        this.umbralMalEstado = umbralMalEstado;
    }
}
