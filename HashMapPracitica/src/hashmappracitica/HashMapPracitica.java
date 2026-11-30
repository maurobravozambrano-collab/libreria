/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hashmappracitica;

import Modelo.Estudiante;
import java.util.HashMap;

/**
 *
 * @author mauro
 */
public class HashMapPracitica {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here =
            HashMap<String,Estudiante> estudiantes=new HashMap <>();
            
            Estudiante e1 = new Estudiante("Maria", 9.5);
            Estudiante e2 = new Estudiante("Juan ", 7);
            Estudiante e3 = new Estudiante("Pedro", 8.5);
            Estudiante e4 = new Estudiante("Luis", 6.5);
            Estudiante e5 = new Estudiante("Carlos", 8.5);
            
           estudiantes.put("E01", e1);
           estudiantes.put("E02", e2);
           estudiantes.put("E03", e3);
           estudiantes.put("E04", e4);
           estudiantes.put("E05", e5);
            
            
            System.out.println(estudiantes);
            
        
    }
    
}
