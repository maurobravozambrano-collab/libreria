/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author mauro
 */
public class Turno {
    
    private int numero;
    private String cliente;

    public Turno(int numero, String cliente) {
        this.numero = numero;
        this.cliente = cliente;
    }

   

        public int getNumero() {
            return numero;
        }

        public void setNumero(int numero) {
            this.numero = numero;
        }

        public String getCliente() {
            return cliente;
        }

        public void setCliente(String cliente) {
            this.cliente = cliente;
        }

        @Override
        public String toString() {
            return "Turno{" + "numero=" + numero + ", cliente=" + cliente + '}';
        }

        
        
}
