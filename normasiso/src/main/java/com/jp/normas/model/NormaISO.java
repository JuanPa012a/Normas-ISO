package com.jp.normas.model;

import java.io.Serializable;
import java.time.LocalDate;

public class NormaISO implements Serializable {
    private String codigo;
    private String titulo;
    private String descripcion;
    private LocalDate fechaPublicacion;
    private String estado;
    private static final long serialVersionUID = 1L;
    
    public NormaISO() {
    }

    public NormaISO(String codigo, String titulo, String descripcion, LocalDate fechaPublicacion, String estado) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fechaPublicacion = fechaPublicacion;
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Código: " + codigo + "\n" +
               "Título: " + titulo + "\n" +
               "Descripción: " + descripcion + "\n" +
               "Fecha de Publicación: " + fechaPublicacion + "\n" +
               "Estado: " + estado;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setFechaPublicacion(LocalDate fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

}
