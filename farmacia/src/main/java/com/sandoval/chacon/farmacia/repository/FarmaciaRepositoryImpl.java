package com.sandoval.chacon.farmacia.repository;

import com.sandoval.chacon.farmacia.dao.FarmaciaDaoException;
import com.sandoval.chacon.farmacia.dao.FarmaciaDaoImpl;
import com.sandoval.chacon.farmacia.model.Medicamento;

import java.util.ArrayList;
import java.util.List;

public class FarmaciaRepositoryImpl implements FarmaciaRepository{
    FarmaciaDaoImpl dao;

    public FarmaciaRepositoryImpl(){
        this.dao = new FarmaciaDaoImpl();
    }

    @Override
    public List<Medicamento> listarMedicamentos() throws FarmaciaDaoException {
        List<Medicamento> lista = null;
        lista = this.dao.listarMedicamentos();
        if (lista == null){
            return new ArrayList<>();
        }
        return lista;
    }

    @Override
    public Medicamento obtenerMedicamentoPorId(Long id) throws FarmaciaDaoException {
        return this.dao.buscarMedicamentoPorId(id);

    }

    @Override
    public void crearMedicamento(Medicamento medicamento) throws FarmaciaDaoException {
        this.dao.crearMedicamento(medicamento);
    }

    @Override
    public void actualizarMedicamento(Long id, Medicamento medicamento) throws FarmaciaDaoException {
        this.dao.actualizarMedicamento(id, medicamento);
    }

    @Override
    public void eliminarMedicamentoPorId(Long id) throws FarmaciaDaoException {
        this.dao.eliminarMedicamentoPorId(id);
    }
}
