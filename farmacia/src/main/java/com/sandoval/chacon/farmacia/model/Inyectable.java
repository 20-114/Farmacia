package com.sandoval.chacon.farmacia.model;

public class Inyectable extends Medicamento{
    private String viaAdministracion;
    private Boolean requiereRefrigeracion;
    private int ampollasPorCaja;
    private Double volumenMl;


    public Inyectable(){}


    public Inyectable(Long id, Boolean requiereReceta, String descripcion,
                      int anioVencimiento, Double precio,
                      String viaAdministracion, Boolean requiereRefrigeracion,
                      int ampollasPorCaja, Double volumenMl) {
        super(id, requiereReceta, descripcion, anioVencimiento, precio);
        setViaAdministracion(viaAdministracion);
        setRequiereRefrigeracion(requiereRefrigeracion);
        setAmpollasPorCaja(ampollasPorCaja);
        setVolumenMl(volumenMl);
    }
    public String getViaAdministracion(){
        return viaAdministracion;
    }
    public void setViaAdministracion(String viaAdministracion){
        if(viaAdministracion==null|| viaAdministracion.trim().isEmpty()){
            throw new IllegalArgumentException("Debe tener alguna vía de administración.");
        }
        String via = viaAdministracion.trim();
        if (!via.matches("[\\p{L} ]{3,30}")){
            throw new IllegalArgumentException("La vía de administración debe tener entre 3 y 30 letras(sin numeros ni símbolos)");
        }
        this.viaAdministracion = via;
    }
    public Boolean getRequiereRefrigeracion(){
        return requiereRefrigeracion;
    }

    public void setRequiereRefrigeracion(Boolean requiereRefrigeracion){
        if(requiereRefrigeracion==null){
            throw new IllegalArgumentException("Debe indicar si requiere refrigeración.");
        }
        this.requiereRefrigeracion = requiereRefrigeracion;
    }
    public int getAmpollasPorCaja(){
        return ampollasPorCaja;
    }


    public void setAmpollasPorCaja(int ampollasPorCaja){
        if(ampollasPorCaja<1 || ampollasPorCaja>100){
            throw new IllegalArgumentException(("Las ampollas por caja deben estar entre el 1 y el 100."));
        }
        this.ampollasPorCaja = ampollasPorCaja;
    }
    public Double getVolumenMl(){
        return volumenMl;
    }


    public void setVolumenMl(Double volumenMl){
        if(volumenMl==null || volumenMl.isNaN()||volumenMl<=0||volumenMl>1000){
            throw new IllegalArgumentException("El volúmen debe ser mayor que 0 e inferior a 1000ml.");
        }
        this.volumenMl = volumenMl;
    }
    @Override
    public String toString() {
        return super.toString()
                + ",Via:" + viaAdministracion
                + ",Refrigeracion:" + requiereRefrigeracion
                + ",Ampollas:" + ampollasPorCaja
                + ",Volumen:" + volumenMl;
    }

}
