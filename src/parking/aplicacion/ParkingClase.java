/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package parking.aplicacion;

import parking.modelo.Vehiculo;

/**
 *
 * @author Antonio
 */
public class ParkingClase {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // prueba que debe ser correcta
        try {
            Vehiculo v1 = new Vehiculo("1234ABC", "Juan Manuel Ivars", "Seat Panda rojo", true);
            System.out.println("Vehiculo creado : " + v1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        // prueba sin descripcion
        try {
            Vehiculo v2 = new Vehiculo("1234ABC", "Juan Manuel Ivars", "", true);
            System.out.println("Vehiculo creado : " + v2);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        // prueba sin propietario
        try {
            Vehiculo v3 = new Vehiculo("1234ABC", "", "Renaul 5 Copa Turbo", true);
            System.out.println("Vehiculo creado : " + v3);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // prueba matricula muy corta
        try {
            Vehiculo v4 = new Vehiculo("1234AB", "", "Renaul 5 Copa Turbo", true);
            System.out.println("Vehiculo creado : " + v4);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // prueba matricula muy larga
        try {
            Vehiculo v5 = new Vehiculo("1234ABCD", "", "Renaul 5 Copa Turbo", true);
            System.out.println("Vehiculo creado : " + v5);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // prueba matricula error en cifras
        try {
            Vehiculo v6 = new Vehiculo("123ABCD", "Ana Soto", "Renaul 5 Copa Turbo", true);
            System.out.println("Vehiculo creado : " + v6);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // prueba matricula error en letras
        try {
            Vehiculo v7 = new Vehiculo("1234aBC", "Ana Soto", "Renaul 5 Copa Turbo", true);
            System.out.println("Vehiculo creado : " + v7);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }

}
