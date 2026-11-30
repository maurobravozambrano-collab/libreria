/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repository;

import Model.Libro;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 *
 * @author mauro
 */
public class LibroRepositoryMemory implements LibroRepository{
    private final Map<Integer, Libro> datos = new HashMap<>();
    public void guardar(Libro l) {
        datos.put(l.getId(), l);
    }
    public Optional<Libro> buscarPorId(int id) {
        return Optional.ofNullable(datos.get(id));
    }
}
