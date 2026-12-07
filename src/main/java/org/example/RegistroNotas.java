package org.example;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RegistroNotas {

    private List<Estudiante> estudiantes= new ArrayList<>();

    private final String ARCHIVO ="./src/registroNotas.txt";

    public void agregarEstudiante(Estudiante e){
     //no quiero que se repitan....
        estudiantes.add(e);
    }

    public void ordenarEstudiantesPorNota(){
        System.out.println("la lista antes de ordenar "+ this.estudiantes);
        Collections.sort(estudiantes);
        System.out.println("la lista después de ordenar "+ this.estudiantes);

    }


    public boolean eliminarPorDNI( Integer dni){
        if(dni == null) { throw new RuntimeException("Ingrese un dni válido.");}

        boolean respuesta = estudiantes.removeIf(estudiante -> estudiante.getDNI().equals(dni));

        System.out.println(" pudo eliminarlo? "+ respuesta);
        return respuesta;
    }


    //guardar en un archivo el registro

    public void guardarNotas()  { //throws IOException
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(ARCHIVO));
            for (Estudiante e : estudiantes) {
                writer.println(e.getDNI() + "," + e.getNota());
            }
            writer.close();
        }catch (IOException e){
            System.err.println("error al guardar los registros" + e);
        }

    }

    //leer los datos del archivo
    public List<Estudiante> leerArchivo(){
        List<Estudiante> estudiantes= new ArrayList<>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader(ARCHIVO));
            String infoEstudiante= reader.readLine();
            while (infoEstudiante != null){

                String[] datos= infoEstudiante.split(",");
                Integer dni= Integer.valueOf(datos[0]);
                Double nota= Double.valueOf(datos[1]);

                Estudiante estudianteLeido= new Estudiante(dni," "," ", nota);
                estudiantes.add(estudianteLeido);

                //importante indicarle que lea la siguiente linea;
                infoEstudiante= reader.readLine();

            }

            reader.close();

       }
        catch (FileNotFoundException e) {
            System.err.println("error al buscar el archivo" + e);
      }
        catch (IOException e) {
            System.err.println("error al leer el archivo" + e);
        }

        return estudiantes;

    }

}
