/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Controlador;

/**
 *
 * @author felip
 */
import Modelo.NotaTexto;
import Vista.VistaNotaTexto;

public class Controlador {

    public static void main(String[] args) throws Exception {

        NotaTexto nota = new NotaTexto();
        VistaNotaTexto vista = new VistaNotaTexto();

        System.out.print("Ingrese una nota entre 0 y 10: ");
        System.out.println("Este es mi otro cambio hecho");

        int valor = vista.pedirNota();   // entrada
        nota.setNota(valor);             // setter

        String texto = nota.convertirATexto(); // lógica
        vista.mostrarNota(texto);                // salida
    }
}
