package com.sandoval.chacon.farmacia.dao;

import com.sandoval.chacon.farmacia.model.Medicamento;

import java.util.List;

public interface FarmaciaDao {
    List<Medicamento> listarMedicamentos() throws FarmaciaDaoException;
    Medicamento buscarMedicamentoPorId(Long id) throws FarmaciaDaoException;
    void crearMedicamento(Medicamento medicamento) throws FarmaciaDaoException;
    void actualizarMedicamento(Long id, Medicamento medicamento) throws FarmaciaDaoException;
    void eliminarMedicamentoPorId(Long id) throws FarmaciaDaoException;
}
