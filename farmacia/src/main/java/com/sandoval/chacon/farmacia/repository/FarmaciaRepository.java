package com.sandoval.chacon.farmacia.repository;

import com.sandoval.chacon.farmacia.dao.FarmaciaDaoException;
import com.sandoval.chacon.farmacia.model.Medicamento;

import java.util.List;

public interface FarmaciaRepository {
    List<Medicamento> listarMedicamentos() throws FarmaciaDaoException;
    Medicamento obtenerMedicamentoPorId(Long id) throws FarmaciaDaoException;
    void crearMedicamento(Medicamento medicamento) throws FarmaciaDaoException;
    void actualizarMedicamento(Long id, Medicamento medicamento) throws FarmaciaDaoException;
    void eliminarMedicamentoPorId(Long id) throws FarmaciaDaoException;
}
