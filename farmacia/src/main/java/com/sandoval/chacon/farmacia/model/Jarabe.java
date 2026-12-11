package com.sandoval.chacon.farmacia.model;
import java.util.Arrays;
import java.util.List;

public class Jarabe extends Medicamento{
    public static final List<String> SABORES=
            Arrays.asList("Frutilla","Naranja","Cereza,");

    private Boolean esPediatrico;
    private String sabor;

    public Jarabe (){
        super();
    }

    public Jarabe(Long id, Boolean requiereReceta, String descripcion,
                  int anioVencimiento, Double precio,
                  Boolean esPediatrico, String sabor){
        super(id, requiereReceta, descripcion, anioVencimiento, precio);
        setEsPediatrico(esPediatrico);
        setSabor(sabor);
    }
    public Boolean getEsPediatrico(){
        return esPediatrico;
    }
    public void setEsPediatrico(Boolean esPediatrico){
        if(esPediatrico==null){
            throw new IllegalArgumentException("err.jarabe.pediatrico_nulo");
        }
        this.esPediatrico = esPediatrico;
    }
    public String getSabor(){
        return sabor;
    }
    public void setSabor(String sabor){
        if(sabor==null||!SABORES.contains(sabor)){
            throw new IllegalArgumentException("err.jarabe.sabor_invalido"+ SABORES);
        }
        this.sabor = sabor;
    }
    @Override
    public String toString() {
        return super.toString()
                + ", Pediátrico: " + esPediatrico
                + ", Sabor: " + sabor;
    }


}
