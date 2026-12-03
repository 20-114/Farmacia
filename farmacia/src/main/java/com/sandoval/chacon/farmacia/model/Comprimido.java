package com.sandoval.chacon.farmacia.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Comprimido extends Medicamento{
    public static final List<String> TIPOS=
            Arrays.asList("Analgesico","Antibiotico","Antihistamínico");

    private Boolean esRecubierto;
    private String tipoComprimido;

    public Comprimido(){
        super();
    }
    public Comprimido(Long id,
                      Boolean requiereReceta,
                      String descripcion,
                      int anioVencimiento,
                      Double precio,
                      Boolean esRecubierto,
                      String tipoComprimido){
        super(id, requiereReceta, descripcion, anioVencimiento, precio);
        setEsRecubierto(esRecubierto);
        setTipoComprimido(tipoComprimido);
    }

    public Boolean getEsRecubierto(){
        return esRecubierto;
    }
    public void setEsRecubierto(Boolean esRecubierto){
        if(esRecubierto==null){
            throw new IllegalArgumentException("Debe indicar si es recubierto.");
        }
        this.esRecubierto = esRecubierto;
    }
    public String getTipoComprimido(){
        return tipoComprimido;
    }
    public void setTipoComprimido(String tipoComprimido){
        if(tipoComprimido==null||!TIPOS.contains(tipoComprimido)){
            throw new IllegalArgumentException("Tipo de comprimido no valido. Opciones posibles:"+ TIPOS);
        }
        this.tipoComprimido = tipoComprimido;
    }
    @Override
    public String toString(){
        return super.toString()
                +",Recubierto"+ esRecubierto
                +",Tipo;"+ tipoComprimido;
    }

}
