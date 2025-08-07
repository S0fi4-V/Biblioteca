/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import javax.swing.JOptionPane;
import modelo.ConsultasLibros;
import modelo.Libros;
import vista.frmLibros;

/**
 *
 * @author sofiv
 */
public class CtrLibro {
    
        private Libros libro;
        private ConsultasLibros consulta;
        private frmLibros vista;

    public CtrLibro(Libros libro, ConsultasLibros consulta, frmLibros vista) {
        this.libro = libro;
        this.consulta = consulta;
        this.vista = vista;
        
         this.vista.getBtnGuardar().addActionListener(e-> guardar());
         this.vista.getBtnBuscar().addActionListener(e-> buscar());
         this.vista.getBtnModificar().addActionListener(e-> modificar());
         this.vista.getBtnEliminar().addActionListener(e-> eliminar());
         this.vista.getBtnLimpiar().addActionListener(e-> limpiarFormulario());
    }
        
     public void iniciar(){
        vista.setTitle("Libros");
        vista.setLocationRelativeTo(null);
    }
    
    public void guardar(){
        this.libro.setIsbn(this.vista.getTxtIsbn().getText());
        this.libro.setTitulo(this.vista.getTxtTitulo().getText());
        this.libro.setAutor(this.vista.getTxtAutor().getText());
        this.libro.setEditorial(this.vista.getTxtEditorial().getText());
        this.libro.setStock(Integer.parseInt(this.vista.getTxtStock().getText()));
        
        if(this.consulta.registrar(libro)){
            JOptionPane.showMessageDialog(null,"Registro Guardado");
        }else{
            JOptionPane.showMessageDialog(null,"Error al guardar");
        }
    }
    
    public void buscar(){
        this.libro.setIsbn(this.vista.getTxtIsbn().getText());
        
        if(this.consulta.buscar(libro)){
            
            this.vista.setTxtIsbn(this.libro.getIsbn());
            this.vista.setTxtTitulo(this.libro.getTitulo());
            this.vista.setTxtAutor(this.libro.getAutor());
            this.vista.setTxtEditorial(this.libro.getEditorial());
            this.vista.setTxtStock(Integer.toString(this.libro.getStock()));
        }else{
            JOptionPane.showMessageDialog(null,"No se encontro el libro");
            this.limpiarFormulario();
        }
    }
        
    private void limpiarFormulario(){
           
            this.vista.getTxtIsbn().setText(null);
            this.vista.getTxtTitulo().setText(null);
            this.vista.getTxtAutor().setText(null);
            this.vista.getTxtEditorial().setText(null);
            this.vista.getTxtStock().setText(null);
    }
    
    public void modificar(){
        this.libro.setIsbn(this.vista.getTxtIsbn().getText());
        this.libro.setTitulo(this.vista.getTxtTitulo().getText());
        this.libro.setAutor(this.vista.getTxtAutor().getText());
        this.libro.setEditorial(this.vista.getTxtEditorial().getText());
        this.libro.setStock(Integer.parseInt(this.vista.getTxtStock().getText()));
        
        if(this.consulta.modificar(libro)){
            JOptionPane.showMessageDialog(null,"Modificacion Exitosa");
        }else{
            JOptionPane.showMessageDialog(null,"Error al modificar");
        }
    }
    
    public void eliminar(){
        this.libro.setIsbn(this.vista.getTxtIsbn().getText());
  
        
        if(this.consulta.eliminar(libro)){
            JOptionPane.showMessageDialog(null,"Se elimino exitosamente");
        }else{
            JOptionPane.showMessageDialog(null,"Error al eliminar");
        }
    }
    
}
