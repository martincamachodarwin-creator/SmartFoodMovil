package com.tarea.productos2.ui.Alertas;

public class AlertaUsuarioModel {

    int idAlerta;
    private String fechaNotificacion;
    private String nombreAlimento;
    private String fechaCaducidad;

    public AlertaUsuarioModel(int idAlerta,String fechaNotificacion, String nombreAlimento, String fechaCaducidad) {
        this.idAlerta = idAlerta;
        this.fechaNotificacion = fechaNotificacion;
        this.nombreAlimento = nombreAlimento;
        this.fechaCaducidad = fechaCaducidad;
    }

    public int getIdAlerta() {
        return idAlerta;
    }

    public void setIdAlerta(int idAlerta) {
        this.idAlerta = idAlerta;
    }

    public String getFechaNotificacion() {
        return fechaNotificacion;
    }

    public void setFechaNotificacion(String fechaNotificacion) {
        this.fechaNotificacion = fechaNotificacion;
    }

    public String getNombreAlimento() {
        return nombreAlimento;
    }

    public void setNombreAlimento(String nombreAlimento) {
        this.nombreAlimento = nombreAlimento;
    }

    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(String fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }
}
