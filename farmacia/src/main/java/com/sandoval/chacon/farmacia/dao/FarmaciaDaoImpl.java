package com.sandoval.chacon.farmacia.dao;

import com.sandoval.chacon.farmacia.database.ConexionDB;
import com.sandoval.chacon.farmacia.model.Comprimido;
import com.sandoval.chacon.farmacia.model.Inyectable;
import com.sandoval.chacon.farmacia.model.Jarabe;
import com.sandoval.chacon.farmacia.model.Medicamento;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FarmaciaDaoImpl implements FarmaciaDao{

    private static final String LISTAR = "SELECT id, requiereReceta, descripcion, anioVencimiento, precio, " +
            "esPediatrico, sabor, " +
            "esRecubierto, tipoComprimido, " +
            "viaAdministracion, requiereRefrigeracion, ampollasPorCaja, volumenMl "
            +"FROM medicamentos ";

    private static final String CREAR = "INSERT INTO medicamentos(requiereReceta, descripcion, anioVencimiento, precio, " +
            "esPediatrico, sabor, " +
            "esRecubierto, tipoComprimido," +
            "viaAdministracion, requiereRefrigeracion, ampollasPorCaja, volumenMl) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?,?,?,?,?)";

    private static final String ACTUALIZAR = "UPDATE medicamentos SET " +
            "requiereReceta = ?, descripcion = ?, anioVencimiento = ?, precio = ?, " +
            "esPediatrico = ?, sabor = ?, " +
            "esRecubierto = ?, tipoComprimido = ?, " +
            "viaAdministracion = ?, requiereRefrigeracion = ?, ampollasPorCaja = ?, volumenMl = ?" +
            "WHERE id = ?";

    private static final String ELIMINAR = "DELETE FROM medicamentos WHERE id = ? ";

    private static final String BUSCAR_POR_ID = "SELECT "
            + "id, requiereReceta, descripcion, anioVencimiento, precio, " +
            "esPediatrico, sabor, " +
            "esRecubierto, tipoComprimido," +
            "viaAdministracion, requiereRefrigeracion, ampollasPorCaja, volumenMl "
            + "FROM medicamentos "
            +"WHERE id = ?";


    @Override
    public List<Medicamento> listarMedicamentos() throws FarmaciaDaoException {
        List<Medicamento> listaMedicamentos = new ArrayList<>();
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(LISTAR);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                listaMedicamentos.add(mapearMedicamento(rs));
            }
        } catch (SQLException e) {
            throw new FarmaciaDaoException("Error SQL: " + e.getMessage());
        }
        return listaMedicamentos;
    }

    @Override
    public Medicamento buscarMedicamentoPorId(Long id) throws FarmaciaDaoException {
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(BUSCAR_POR_ID)) {

            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearMedicamento(rs);
                }
            }
            return null;
        } catch (SQLException e) {
            throw new FarmaciaDaoException("Error SQL: " + e.getMessage());
        }
    }

        @Override
    public void crearMedicamento(Medicamento medicamento) throws FarmaciaDaoException {
            try (Connection con = ConexionDB.obtenerConexion();
                 PreparedStatement ps = con.prepareStatement(CREAR)) {

                asignarParametros(ps, medicamento);
                ps.executeUpdate();
            } catch (SQLException ex) {
                throw new FarmaciaDaoException("Error SQL: " + ex.getMessage());
            }
    }

    @Override
    public void actualizarMedicamento(Long id, Medicamento medicamento) throws FarmaciaDaoException {
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(ACTUALIZAR)) {

            asignarParametros(ps, medicamento);
            ps.setLong(13, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new FarmaciaDaoException("Error SQL: " + ex.getMessage());
        }
    }

    @Override
    public void eliminarMedicamentoPorId(Long id) throws FarmaciaDaoException {
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(ELIMINAR)) {

            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new FarmaciaDaoException("Error SQL: " + ex.getMessage());
        }
    }

    private Medicamento mapearMedicamento(ResultSet rs) throws SQLException {
        Long id = rs.getLong("id");
        Boolean receta = rs.getBoolean("requiereReceta");
        String descripcion = rs.getString("descripcion");
        int anioVencimiento = rs.getInt("anioVencimiento");
        Double precio = rs.getDouble("precio");

        String tipoComprimido = rs.getString("tipoComprimido");
        if (tipoComprimido != null && !tipoComprimido.equals("null")) {
            Boolean esRecubierto = rs.getBoolean("esRecubierto");
            return new Comprimido(id, receta, descripcion, anioVencimiento, precio, esRecubierto, tipoComprimido);
        } else {
            String sabor = rs.getString("sabor");
            if (sabor != null && !sabor.equals("null")){
                Boolean esPediatrico = rs.getBoolean("esPediatrico");
                return new Jarabe(id, receta, descripcion, anioVencimiento, precio, esPediatrico, sabor);
            } else {
                String viaAdministracion = rs.getString("viaAdministracion");
                Boolean requiereRefrigeracion = rs.getBoolean("requiereRefrigeracion");
                int ampollasPorCaja = rs.getInt("ampollasPorCaja");
                Double volumenMl = rs.getDouble("volumenMl");
                return new Inyectable(id, receta, descripcion, anioVencimiento, precio, viaAdministracion, requiereRefrigeracion, ampollasPorCaja, volumenMl);
            }
        }
    }

    private void asignarParametros(PreparedStatement ps, Medicamento medicamento) throws SQLException {
        ps.setBoolean(1, medicamento.getRequiereReceta());
        ps.setString(2, medicamento.getDescripcion());
        ps.setInt(3, medicamento.getAnioVencimiento());
        ps.setDouble(4, medicamento.getPrecio());

        if (medicamento instanceof Comprimido med) {
            ps.setNull(5, Types.BOOLEAN);
            ps.setNull(6, Types.VARCHAR);
            ps.setBoolean(7, med.getEsRecubierto());
            ps.setString(8, med.getTipoComprimido());
            ps.setNull(9, Types.VARCHAR);
            ps.setNull(10, Types.BOOLEAN);
            ps.setNull(11, Types.NUMERIC);
            ps.setNull(12, Types.DOUBLE);
        } else if (medicamento instanceof Jarabe med) {
            ps.setBoolean(5, med.getEsPediatrico());
            ps.setString(6, med.getSabor());
            ps.setNull(7, Types.BOOLEAN);
            ps.setNull(8, Types.VARCHAR);
            ps.setNull(9, Types.VARCHAR);
            ps.setNull(10, Types.BOOLEAN);
            ps.setNull(11, Types.NUMERIC);
            ps.setNull(12, Types.DOUBLE);
        } else if (medicamento instanceof Inyectable med){
            ps.setNull(5, Types.BOOLEAN);
            ps.setNull(6, Types.VARCHAR);
            ps.setNull(7, Types.BOOLEAN);
            ps.setNull(8, Types.VARCHAR);
            ps.setString(9, med.getViaAdministracion());
            ps.setBoolean(10, med.getRequiereRefrigeracion());
            ps.setInt(11, med.getAmpollasPorCaja());
            ps.setDouble(12, med.getVolumenMl());
        }
    }


}
