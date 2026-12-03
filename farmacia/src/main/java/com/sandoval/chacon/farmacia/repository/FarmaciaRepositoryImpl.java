package com.sandoval.chacon.farmacia.repository;

import com.sandoval.chacon.farmacia.dao.FarmaciaDaoException;
import com.sandoval.chacon.farmacia.model.Medicamento;

import java.util.List;

public class FarmaciaRepositoryImpl implements FarmaciaRepository{
    FarmaciaRepositoryImpl dao;

    @Override
    public List<Medicamento> listarMedicamentos() throws FarmaciaDaoException {
        return this.dao.listarMedicamentos();
    }

    @Override
    public Medicamento obtenerMedicamentoPorId(Long id) throws FarmaciaDaoException {
        return this.dao.obtenerMedicamentoPorId(id);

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
