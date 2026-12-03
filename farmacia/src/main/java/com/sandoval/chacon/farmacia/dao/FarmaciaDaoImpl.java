package com.sandoval.chacon.farmacia.dao;

import com.sandoval.chacon.farmacia.database.ConexionDB;
import com.sandoval.chacon.farmacia.model.Comprimido;
import com.sandoval.chacon.farmacia.model.Jarabe;
import com.sandoval.chacon.farmacia.model.Medicamento;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FarmaciaDaoImpl implements FarmaciaDao{

    private static final String LISTAR = "SELECT id, requiereReceta, descripcion, anioVencimiento, precio, formato "
            +"FROM medicamentos; ";

    private static final String CREAR = "INSERT INTO medicamentos(requiereReceta, descripcion, anioVencimiento, precio, formato) " +
            "VALUES (?, ?, ?, ?, ?)";

    private static final String ACTUALIZAR = "UPDATE medicamentos SET " +
            "requiereReceta = ?, descripcion = ?, anioVencimiento = ?, precio = ?, formato = ? " +
            "WHERE id = ?";

    private static final String ELIMINAR = "DELETE FROM medicamentos WHERE id = ?";

    private static final String BUSCAR_POR_ID = "SELECT "
            + "id, requiereReceta, descripcion, anioVencimiento, precio, formato "
            + "FROM medicamentos"
            +"WHERE id = ?";


    @Override
    public List<Medicamento> listarMedicamentos() throws FarmaciaDaoException {
        List<Medicamento> listaMedicamentos = new ArrayList<>();
        try {
            Connection con = ConexionDB.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(LISTAR);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                String tipoComprimido = rs.getString("tipoComprimido");
                Long id = rs.getLong("id");
                Boolean receta = rs.getBoolean("requiereReceta");
                String descripcion = rs.getString("descripcion");
                Integer anioVencimiento = rs.getInt("anioVencimiento");
                Double precio = rs.getDouble("precio");
                Boolean esRecubierto = rs.getBoolean("esRecubierto");
                Boolean esPediatrico = rs.getBoolean("esPediatrico");
                String sabor = rs.getString("sabor");

                if (tipoComprimido.equals("Comprimido")){
                    Comprimido med = new Comprimido(id, receta, descripcion, anioVencimiento, precio, esRecubierto, tipoComprimido);
                    listaMedicamentos.add(med);
                } else if (tipoComprimido.equals("Jarabe")){
                    Jarabe med = new Jarabe(id, receta, descripcion, anioVencimiento, precio, esPediatrico, sabor);
                    listaMedicamentos.add(med);
                }
            }
        } catch (SQLException e) {
            throw new FarmaciaDaoException("Error SQL: "+ e.getMessage());
        }
        return listaMedicamentos;
    }

    @Override
    public Medicamento buscarMedicamentoPorId(Long id) throws FarmaciaDaoException {
        Medicamento medicamento = null;
        try {
            Connection con = ConexionDB.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(BUSCAR_POR_ID);
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                String tipoComprimido = rs.getString("tipoComprimido");
                Long idMedicamento = rs.getLong("id");
                Boolean receta = rs.getBoolean("requiereReceta");
                String descripcion = rs.getString("descripcion");
                Integer anioVencimiento = rs.getInt("anioVencimiento");
                Double precio = rs.getDouble("precio");
                Boolean esRecubierto = rs.getBoolean("esRecubierto");
                Boolean esPediatrico = rs.getBoolean("esPediatrico");
                String sabor = rs.getString("sabor");
                if (tipoComprimido.equals("Comprimido")){
                    Comprimido med = new Comprimido(id, receta, descripcion, anioVencimiento, precio, esRecubierto, tipoComprimido);
                    medicamento = med;
                } else if (tipoComprimido.equals("Jarabe")){
                    Jarabe med = new Jarabe(id, receta, descripcion, anioVencimiento, precio, esPediatrico, sabor);
                    medicamento = med;
                }
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

        @Override
    public void crearMedicamento(Medicamento medicamento) throws FarmaciaDaoException {
            try {
                Connection con = ConexionDB.obtenerConexion();
                PreparedStatement ps = con.prepareStatement(CREAR);
                if (medicamento instanceof Comprimido) {
                    Comprimido med = (Comprimido) medicamento;
                    ps.setBoolean(1, med.getRequiereReceta());
                    ps.setString(2, med.getDescripcion());
                    ps.setLong(3, med.getAnioVencimiento());
                    ps.setDouble(4, med.getPrecio());
                    ps.setString(5, "Comprimido");
                    ps.executeUpdate();

                } else if (medicamento instanceof Jarabe) {
                    Jarabe med = (Jarabe) medicamento;
                    ps.setBoolean(1, med.getRequiereReceta());
                    ps.setString(2, med.getDescripcion());
                    ps.setLong(3, med.getAnioVencimiento());
                    ps.setDouble(4, med.getPrecio());
                    ps.setString(5, "Jarabe");
                    ps.executeUpdate();
                }
            } catch (SQLException ex) {
                System.out.println("Error SQL:" + ex.getMessage());
                throw new FarmaciaDaoException("Error SQL:" + ex.getMessage());
            }
    }

    @Override
    public void actualizarMedicamento(Long id, Medicamento medicamento) throws FarmaciaDaoException {
        try {
            Connection con = ConexionDB.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(ACTUALIZAR);
            if (medicamento instanceof Comprimido) {
                Comprimido med = (Comprimido) medicamento;
                ps.setBoolean(1, med.getRequiereReceta());
                ps.setString(2, med.getDescripcion());
                ps.setLong(3, med.getAnioVencimiento());
                ps.setDouble(4, med.getPrecio());
                ps.setString(5, "Comprimido");
                ps.setLong(6, id);
                ps.executeUpdate();

            } else if (medicamento instanceof Jarabe) {
                Jarabe med = (Jarabe) medicamento;
                ps.setBoolean(1, med.getRequiereReceta());
                ps.setString(2, med.getDescripcion());
                ps.setLong(3, med.getAnioVencimiento());
                ps.setDouble(4, med.getPrecio());
                ps.setString(5, "Jarabe");
                ps.setLong(6, id);
                ps.executeUpdate();
            }

        } catch (SQLException ex) {
            System.out.println("Error SQL:" + ex.getMessage());
            throw new FarmaciaDaoException("Error SQL:" + ex.getMessage());
        }
    }

    @Override
    public void eliminarMedicamentoPorId(Long id) throws FarmaciaDaoException {
        try {
            Connection con = ConexionDB.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(ELIMINAR);

            ps.setLong(1, id);
            ps.executeUpdate();

        } catch (SQLException ex) {
            System.out.println("Error SQL:" + ex.getMessage());
            throw new FarmaciaDaoException("Error SQL:" + ex.getMessage());
        }
    }
}
