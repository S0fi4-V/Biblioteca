/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto17_mvc_crud_b;

import controlador.CtrLibro;
import modelo.ConsultasLibros;
import modelo.Libros;
import vista.frmLibros;

/**
 *
 * @author sofiv
 */
public class Proyecto17_mvc_crud_b {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        frmLibros vista = new frmLibros();
        Libros libro = new Libros();
        ConsultasLibros consulta = new ConsultasLibros();
        CtrLibro controlador = new CtrLibro (libro, consulta, vista);
        
        controlador.iniciar();
        vista.setVisible(true);
    }
    
}
