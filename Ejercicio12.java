/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio12;

/**
 *
 * @author javie
 */
import java.util.Scanner;
public class Ejercicio12 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Pedir datos
        System.out.print("Ingrese el nombre del trabajador: ");
        String nombreTrabajador = scanner.nextLine();

        System.out.print("Ingrese el número de horas trabajadas en la semana: ");
        double horasTrabajadas = scanner.nextDouble();

        System.out.print("Ingrese el valor recibido por una hora normal de trabajo: ");
        double valorHoraNormal = scanner.nextDouble();

        // Constantes
        final int HORAS_NORMALES_LIMITE = 40;
        final int HORAS_EXTRAS_DOBLE_LIMITE = 8;

        // Variables de pago
        double pagoTotal = 0;
        double pagoHorasNormales = 0;
        double pagoHorasExtras = 0;

        if (horasTrabajadas <= HORAS_NORMALES_LIMITE) {
            // Todas normales
            pagoTotal = horasTrabajadas * valorHoraNormal;

        } else {
            // Hay extras
            pagoHorasNormales = HORAS_NORMALES_LIMITE * valorHoraNormal;
            double horasExtras = horasTrabajadas - HORAS_NORMALES_LIMITE;

            if (horasExtras <= HORAS_EXTRAS_DOBLE_LIMITE) {
                pagoHorasExtras = horasExtras * (valorHoraNormal * 2);

            } else {
                double pagoPrimeras8 = HORAS_EXTRAS_DOBLE_LIMITE * (valorHoraNormal * 2);
                double horasExtrasTriple = horasExtras - HORAS_EXTRAS_DOBLE_LIMITE;
                double pagoTriple = horasExtrasTriple * (valorHoraNormal * 3);

                pagoHorasExtras = pagoPrimeras8 + pagoTriple;
            }

            pagoTotal = pagoHorasNormales + pagoHorasExtras;
        }

        // Mostrar resultado
        System.out.println("\nCálculo de pago para: " + nombreTrabajador);
        System.out.println("Horas trabajadas: " + horasTrabajadas);
        System.out.printf("Valor por hora normal: $%.2f\n", valorHoraNormal);
        System.out.printf("Monto total a recibir: $%.2f\n", pagoTotal);

        scanner.close();
    }
}
