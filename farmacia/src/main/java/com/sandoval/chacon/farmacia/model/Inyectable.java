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
            throw new IllegalArgumentException("err.inyectable.via_vacia");
        }
        String via = viaAdministracion.trim();
        if (!via.matches("[\\p{L} ]{3,30}")){
            throw new IllegalArgumentException("err.inyectable.via_formato");
        }
        this.viaAdministracion = via;
    }
    public Boolean getRequiereRefrigeracion(){
        return requiereRefrigeracion;
    }

    public void setRequiereRefrigeracion(Boolean requiereRefrigeracion){
        if(requiereRefrigeracion==null){
            throw new IllegalArgumentException("err.inyectable.refrigeracion_nulo");
        }
        this.requiereRefrigeracion = requiereRefrigeracion;
    }
    public int getAmpollasPorCaja(){
        return ampollasPorCaja;
    }


    public void setAmpollasPorCaja(int ampollasPorCaja){
        if(ampollasPorCaja<1 || ampollasPorCaja>100){
            throw new IllegalArgumentException(("err.inyectable.ampollas_rango"));
        }
        this.ampollasPorCaja = ampollasPorCaja;
    }
    public Double getVolumenMl(){
        return volumenMl;
    }


    public void setVolumenMl(Double volumenMl){
        if(volumenMl==null || volumenMl.isNaN()||volumenMl<=0||volumenMl>1000){
            throw new IllegalArgumentException("err.inyectable.volumen_rango");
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
