package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {


    static void main() {

        Estudiante estudiante1= new Estudiante(12345678, "Juan","aa",10.0);

        Estudiante estudiante3= new Estudiante(123, "Juan","aa",8.0);
        try{

        Estudiante estudiante2= new Estudiante(null, "Juan","aa",7.0);
        estudiante1.setNota(-1.0);
        }
        catch (RuntimeException e) {
            System.out.println(e);
        }


        //
        RegistroNotas registroNotas= new RegistroNotas();
        registroNotas.agregarEstudiante(estudiante1);
        registroNotas.agregarEstudiante(estudiante3);

        registroNotas.guardarNotas();


        registroNotas.ordenarEstudiantesPorNota();


        registroNotas.eliminarPorDNI(12345678);

        registroNotas.guardarNotas();

       System.out.println( registroNotas.leerArchivo());

//        Scanner scanner= new Scanner(System.in);
//        Integer num1,num2;
//
//
//        try{
//        IO.println("ingresa dos n° y obtene el cociente: ");
//        num1= scanner.nextInt();
//        num2= scanner.nextInt();
//
//        IO.println(num1/num2);}
//        catch ( InputMismatchException | ArithmeticException e) {
//            //throw new ArithmeticException();
//            System.err.println("no se ejecuto lo del bloque try... "+ e);
//        }finally{
//
//            IO.println("esto se ejecuta sin importar si se activo el bloque catch...");
//        }
//
//
//
//        IO.println("continua....");



    }
}
