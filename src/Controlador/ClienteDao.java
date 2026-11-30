package Controlador;

import Conexion.Conexion;
import Modelo.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import Interfaces.IEliminable;
import Interfaces.IListable;
import Interfaces.IModificable;
import Interfaces.IRegistrable;

/**
 *
 * @author USUARIO
 */
public class ClienteDao implements IRegistrable<Cliente>, IListable<Cliente>, IModificable<Cliente>, IEliminable {

    // Antes: Conexion cn = new Conexion();
    Conexion cn = Conexion.getInstancia();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    //metodo registrar cliente
    @Override
    public boolean registrar(Cliente cl){
        String sql = "INSERT INTO clientes (dni, nombre, telefono, direccion) VALUES (?,?,?,?)";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, cl.getDni());
            ps.setString(2, cl.getNombre());
            ps.setString(3, cl.getTelefono());
            ps.setString(4, cl.getDireccion());
            ps.execute();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return false;
        } finally { // CIERRE A LA CONEXION DE BASE DE DATOS
            try {
                con.close();
            } catch (SQLException e) {
                System.out.println(e.toString());
            }
        }
    }

    //aqui se crea el metodo listar cliente
    @Override
    public List<Cliente> listar(){
        List<Cliente> ListaCl = new ArrayList<>();
        String sql = "SELECT * FROM clientes";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Cliente cl = new Cliente();
                cl.setId(rs.getInt("id"));
                cl.setDni(rs.getString("dni"));
                cl.setNombre(rs.getString("nombre"));
                cl.setTelefono(rs.getString("telefono"));
                cl.setDireccion(rs.getString("direccion"));
                ListaCl.add(cl);
            }
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
        return ListaCl;
    }

    //metodo para eliminar el cliente la cual recibe como parametro el id
    @Override
    public boolean eliminar(int id){
        String sql = "DELETE FROM clientes WHERE id = ?";
        try {
            con = cn.getConnection(); // ajuste: abrir la conexión
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.execute(); // ejecutar la consulta sql para eliminar el cliente de la base de datos
            return true;
        } catch (SQLException e) {
            System.out.println(e.toString());
            return false;
        } finally {
            try {
                if (con != null) con.close();
            } catch (SQLException ex) {
                System.out.println(ex.toString());
            }
        }
    }

    @Override
    public boolean modificar(Cliente cl){ //define una consulta SQL para actualizar la información de un cliente en la tabla cliente basandose en su id
        String sql = "UPDATE clientes SET dni=?, nombre=?, telefono=?, direccion=? WHERE id=?";
        try {
            con = cn.getConnection(); // ajuste: abrir la conexión
            ps = con.prepareStatement(sql);   //prepara la consulta sql para su ejecucion
            ps.setString(1, cl.getDni());
            ps.setString(2, cl.getNombre());//asigna el valor del nombre del cliente al segundo marcador de posición en la consulta SQL.
            ps.setString(3, cl.getTelefono());//Asigna el valor del teléfono del cliente al tercer marcador de posición en la consulta SQL.
            ps.setString(4, cl.getDireccion());
            ps.setInt(5, cl.getId());
            ps.execute();//ejecuta la consulta sql para modificar la informacion del cliente
            return true;
        } catch (SQLException e) {
            System.out.println(e.toString());
            return false; // en resumen devuelve true si la modificacion es exitosa y false si no lo es
        } finally { //aqui se asegura de cerrar la conexion con la base de datos
            try {
                if (con != null) con.close();
            } catch (SQLException e) {
                System.out.println(e.toString());
            }
        }
    }

    public Cliente Buscarcliente(int dni){
        Cliente cl = new Cliente();
        String sql = "SELECT * FROM clientes WHERE dni = ?";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, dni);
            rs = ps.executeQuery();
            if (rs.next()) {
                cl.setId(rs.getInt("id"));
                cl.setNombre(rs.getString("nombre"));
                cl.setTelefono(rs.getString("telefono"));
                cl.setDireccion(rs.getString("direccion"));
            }
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
        return cl;
    }

    public boolean EliminarUsuario(int id){
        String sql = "DELETE FROM usuarios WHERE id = ?";
        try {
            con = cn.getConnection(); // ajuste: abrir la conexión
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.execute();
            return true;
        } catch (SQLException e) {
            System.out.println(e.toString());
            return false;
        } finally {
            try {
                if (con != null) con.close();
            } catch (SQLException ex) {
                System.out.println(ex.toString());
            }
        }
    }
}
