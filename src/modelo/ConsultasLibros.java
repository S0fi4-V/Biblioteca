/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.sql.Connection;
import java.sql.*;
import java.sql.PreparedStatement;

public class ConsultasLibros extends Conexion{
    
    public boolean registrar(Libros libro){
        Connection con = getConexion();
        
        String sql  = "INSERT INTO libros(isbn, titulo, autor, editorial, stock) VALUES (?,?,?,?,?)";
        
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, libro.getIsbn());
            ps.setString(2, libro.getTitulo());
            ps.setString(3, libro.getAutor());
            ps.setString(4, libro.getEditorial());
            ps.setInt(5, libro.getStock());
            
            ps.execute();
            return true;
            
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }finally{
            
            try{
                con.close();
            }catch(SQLException e){
                System.err.println(e);
            }
        }
    }
    
     public boolean buscar (Libros libro){
        Connection con = getConexion();
        ResultSet rs = null;  
        
        String sql  = "SELECT * FROM libros WHERE isbn = ?";
        
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,libro.getIsbn());
            rs = ps.executeQuery();
            
            if(rs.next()){
                
                libro.setIsbn(rs.getString("isbn"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAutor(rs.getString("autor"));
                libro.setEditorial(rs.getString("editorial"));
                libro.setStock(Integer.parseInt(rs.getString("stock")));
                return true;
                   
            }
            
                return false;
            
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }finally{
            
            try{
                con.close();
            }catch(SQLException e){
                System.err.println(e);
            }
        }
    }
     
    public boolean modificar(Libros libro){
        Connection con = getConexion();
        
        String sql  = "UPDATE libros SET  titulo = ?, autor =  ?, editorial = ?, stock = ? WHERE isbn = ?";
        
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setString(3, libro.getEditorial());
            ps.setInt(4, libro.getStock());
            ps.setString(5,libro.getIsbn());
            ps.execute();
            return true;
            
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }finally{
            
            try{
                con.close();
            }catch(SQLException e){
                System.err.println(e);
            }
        }
    }
    
     public boolean eliminar (Libros libro){
        Connection con = getConexion();
       
        
        String sql  = "DELETE FROM libros WHERE isbn = ?";
        
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,libro.getIsbn());
            ps.execute();
            return true;
            
            
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }finally{
            
            try{
                con.close();
            }catch(SQLException e){
                System.err.println(e);
            }
        }
    }
}
