/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio1;
import java.util.*;
/**
 *
 * @author Aprendiz
 */
public class Ejercicio1 {
    private static Scanner input= new Scanner (System.in);
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("programa para repetir 10 veces la palabra dada");
        System.out.println("ingrese la palabra ");
        var palabra = input.next();
        for  (int i=0 ; i<10; i++){
            System.out.println( i+ " "+palabra);
        }
            
    }
    
}
