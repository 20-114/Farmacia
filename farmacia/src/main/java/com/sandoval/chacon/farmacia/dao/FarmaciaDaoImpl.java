package com.sandoval.chacon.farmacia.dao;

import com.sandoval.chacon.farmacia.model.Medicamento;

import java.util.List;

public class FarmaciaDaoImpl implements FarmaciaDao{

    private static final String LISTAR = "SEELCT id, receta, descripcion, anio_de_vencimiento, precio, formato "
            +"FROM medicamentos; ";

    private static final String CREAR = "INSERT INTO medicamentos(receta, descripcion, anio_de_vencimiento, precio, formato) " +
            "VALUES (?, ?, ?, ?, ?)";

    private static final String ACTUALIZAR = "UPDATE medicamentos SET " +
            "receta = ?, descripcion = ?, anio_de_vencimiento = ?, precio = ?, formato = ? " +
            "WHERE id = ?";

    private static final String ELIMINAR = "DELETE FROM medicamentos WHERE id = ?";

    private static final String BUSCAR_POR_ID = "SELECT "
            + "id, receta, descripcion, anio_de_vencimiento, precio, formato "
            + "FROM medicamentos"
            +"WHERE id = ?";

    @Override
    public List<Medicamento> obtenerMedicamentos() throws FarmaciaDaoException {
        return List.of();
    }

    @Override
    public Medicamento obtenerMedicamentoPorId(Long id) throws FarmaciaDaoException {
        return null;
    }

    @Override
    public void crearMedicamento(Medicamento medicamento) throws FarmaciaDaoException {

    }

    @Override
    public void actualizarMedicamento(Long id, Medicamento medicamento) throws FarmaciaDaoException {

    }

    @Override
    public void eliminarMedicamentoPorId(Long id) throws FarmaciaDaoException {

    }
}
