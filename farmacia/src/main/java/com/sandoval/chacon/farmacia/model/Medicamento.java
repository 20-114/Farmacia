package com.sandoval.chacon.farmacia.model;
import java.time.Year;

public abstract class Medicamento {
    private Long id;
    private Boolean requiereReceta;
    private String descripcion;
    private int anioVencimiento;
    private Double precio;

    public Medicamento(){
    }

    public Medicamento(Long id,Boolean requiereReceta,String descripcion,int anioVencimiento,Double precio){
        setId(id);
        setRequiereReceta(requiereReceta);
        setDescripcion(descripcion);
        setAnioVencimiento(anioVencimiento);
        setPrecio(precio);
    }
    public Long getId(){
        return id;
    }
    public void setId(Long id){
//        if (id == null|| id<=0){
//            throw new IllegalArgumentException("El id debe ser mayor a 0.");
//        }
        this.id = id;
    }
    public Boolean getRequiereReceta() {
        return requiereReceta;
    }
    public void setRequiereReceta(Boolean requiereReceta){
        if (requiereReceta==null){
            throw new IllegalArgumentException("err.receta.nulo");
        }
        this.requiereReceta = requiereReceta;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion){
        if(descripcion == null|| descripcion.trim().isEmpty() || descripcion.length() > 200){
            throw new IllegalArgumentException("err.descripcion.vacia");
        }
        this.descripcion = descripcion;
    }
    public int getAnioVencimiento(){
        return anioVencimiento;
    }
    public void setAnioVencimiento(int anioVencimiento){
        if(anioVencimiento < 2020){
            throw new IllegalArgumentException("err.anio.rango");
        }
        this.anioVencimiento = anioVencimiento;
    }
    public Double getPrecio(){
        return precio;
    }
    public void setPrecio(Double precio) {
        if(precio==null||precio<=0){
            throw new IllegalArgumentException("err.precio.rango");
        }
        this.precio = precio;
    }
    public String getVencimiento() {
        int anioActual = Year.now().getValue();
        if (anioVencimiento<anioActual){
            return "estado.vencido";
        }else if (anioVencimiento==anioActual){
            return "estado.por_vencer";
        }else{
            return "estado.vigente";
        }
    }
    @Override
    public String toString(){
        return "Id:"+ id
                +",Receta" + requiereReceta
                +",Descripcion"+ descripcion
                +",Vencimiento"+ anioVencimiento
                +",Precio"+ precio;
    }
}
