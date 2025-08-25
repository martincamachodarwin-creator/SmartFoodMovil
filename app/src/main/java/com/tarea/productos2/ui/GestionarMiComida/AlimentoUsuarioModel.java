package com.tarea.productos2.ui.GestionarMiComida;

public class AlimentoUsuarioModel {
    private String nombre;
    private int cantidad;
    private String unidad;

    public AlimentoUsuarioModel() {
    }

    public AlimentoUsuarioModel(String nombre, int cantidad, String unidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.unidad = unidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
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
}
