/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package linkedlist;

import Modelo.Turno;
import java.util.LinkedList;
/**
 *
 * @author mauro
 */
public class LinkedListPractica {
   
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        LinkedList<Turno> fila=new LinkedList<>();
        
        Turno t1=new Turno(1,"Angelica");
        Turno t2=new Turno(2,"Maria");
       
        
        fila.addLast(t1);
        fila.addLast (t2);
        
        System.out.println("Turnos:" + fila);
        Turno t3 = new Turno (1, "Angelica 2");
        
        fila.addFirst(t3);
        
        System.out.println ("Turnos:" + fila);
        
         fila.removeFirst();
        System.out.println("Turnos:" + fila);
    }
    
}
