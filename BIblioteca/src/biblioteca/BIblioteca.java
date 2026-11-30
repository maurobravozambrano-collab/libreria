/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package biblioteca;

import Model.Libro;
import Repository.LibroRepository;
import Repository.LibroRepositoryMemory;
import Service.LibroService;

/**
 *
 * @author mauro
 */
public class BIblioteca {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        LibroRepository repo = new LibroRepositoryMemory();
        
        LibroService servicio=new LibroService(repo);
        
        Libro l1=new Libro(1,"De la tierra a la luna");
        
        Libro l2=new Libro(2,"50 sombras de Gray");
        Libro l3=new Libro(3,"It"); 
        Libro l4=new Libro(4,"Angeles y Demonios");
        
        servicio.registrar(l1);
        servicio.registrar(l2);
        
        repo.buscarPorId(1).ifPresent(l->{
           System.out.println(l.getNombre());
        });
    }
    
}
