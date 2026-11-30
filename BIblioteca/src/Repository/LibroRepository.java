/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Repository;

import Model.Libro;
import java.util.Optional;

/**
 *
 * @author mauro
 */
public interface LibroRepository {
   void guardar (Libro libro) ;
   Optional<Libro> buscarPorId(int id);
}

