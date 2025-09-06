/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrotemperaturas;

/**
 *
 * @author Joel Solorzano
 */
public class RegistroTemperaturas {

    public static void main(String[] args) {
         String[] ciudades = {"Milagro", "Guayaquil"};
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        int Semanas = 2;
        int Ciudades = ciudades.length;
        int Dias = dias.length;
         double[][][] temperaturas = new double[Ciudades][Semanas][Dias];
         // Semana 1
        temperaturas[0][0] = new double[]{20.5, 16.0, 23.8, 16.2, 25.7, 16.5, 28.1}; // Milagro
        temperaturas[1][0] = new double[]{28.0, 29.5, 29.0, 30.1, 28.5, 29.8, 30.0}; // Guayaquil
         // Semana 2
        temperaturas[0][1] = new double[]{21.8, 24.2, 15.0, 28.5, 22.9, 26.3, 30.1}; // Milagro
        temperaturas[1][1] = new double[]{27.5, 28.8, 28.2, 29.0, 27.9, 28.5, 28.3}; // Guayaquil
        System.out.println("Promedio de Temperaturas por Ciudad y Semana");
        System.out.println(" ");

        for (int i = 0; i < Ciudades; i++) {
            System.out.println("Ciudad de: " + ciudades[i]);
            for (int j = 0; j < Semanas; j++) {
                double sumaTemperaturas = 0.0;
                for (int k = 0; k < Dias; k++) {
                    sumaTemperaturas += temperaturas[i][j][k];
                }
                double promedio = sumaTemperaturas / Dias;
                System.out.printf("Promedio Semana %d: %.2f°C%n", (j + 1), promedio);
            }
            System.out.println(" ");
        }
    }
}
    

