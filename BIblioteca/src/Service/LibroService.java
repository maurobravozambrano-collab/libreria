/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Model.Libro;
import Repository.LibroRepository;

/**
 *
 * @author mauro
 */
public class LibroService {
     private final LibroRepository repo;
    public LibroService(LibroRepository repo) {
        this.repo = repo;
    }
    public void registrar(Libro l) {
        if (l.getNombre().isBlank())
            throw new IllegalArgumentException("Nombre vacío");
        repo.guardar(l);
    }
}
