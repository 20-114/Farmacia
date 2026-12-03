package com.sandoval.chacon.farmacia.dao;

import com.sandoval.chacon.farmacia.model.Medicamento;

import java.util.List;

public class FarmaciaDaoImpl implements FarmaciaDao{
    @Override
    public List<Medicamento> obtenerJuegos() throws FarmaciaDaoException {
        return List.of();
    }

    @Override
    public Medicamento obtenerJuegoPorId(Long id) throws FarmaciaDaoException {
        return null;
    }

    @Override
    public void crearJuego(Medicamento medicamento) throws FarmaciaDaoException {

    }

    @Override
    public void actualizarJuego(Long id, Medicamento medicamento) throws FarmaciaDaoException {

    }

    @Override
    public void eliminarJuegoPorId(Long id) throws FarmaciaDaoException {

    }
}
