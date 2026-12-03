package com.sandoval.chacon.farmacia.dao;

import com.sandoval.chacon.farmacia.model.Medicamento;

import java.util.List;

public interface FarmaciaDao {
    List<Medicamento> obtenerJuegos() throws FarmaciaDaoException;
    Medicamento obtenerJuegoPorId(Long id) throws FarmaciaDaoException;
    void crearJuego(Medicamento medicamento) throws FarmaciaDaoException;
    void actualizarJuego(Long id, Medicamento medicamento) throws FarmaciaDaoException;
    void eliminarJuegoPorId(Long id) throws FarmaciaDaoException;
}
