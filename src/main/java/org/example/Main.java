package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner sc;

    public static void edadAnimales() {
        int edad;
        do {
            System.out.println("Ingrese la edad del peludo");
            edad = sc.nextInt();
            if (edad <= 0) {
                System.out.println("Ingrese una edad valida");

            }
        } while (edad <= 0);

        System.out.println("Registrando peludo...\n");
    }


    public static void main(String[] args) {

        ArrayList<Animal> animals = new ArrayList();
        animals.add(new Perro("Molly ", 8));
        animals.add(new Perro("Migue ", 5));
        animals.add(new Perro("Stanley ", 15));
        animals.add(new Gato("Luna ", 2));
        animals.add(new Gato("Coco ", 4));
        animals.add(new Gato("Pelusa ", 6));
        int opcion = 0;


        while (opcion != 6) {
            System.out.println("");
            System.out.println("1. Registrar perro");
            System.out.println("2. Registrar gato");
            System.out.println("3. Interactua con Molly y Luna");
            System.out.println("4. Muestrame todas las mascotas");
            System.out.println("5. Adoptar mascota");
            System.out.println("6. Salir");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    edadAnimales();

                    break;

                case 2:
                    edadAnimales();

                    break;

                case 3:

                    Perro dog = new Perro("Molly", 8);
                    dog.interactuar();

                    Gato cat = new Gato("Luna", 8);
                    cat.interactuar();

                    break;
                case 4:
                    for (int i = 0; i < animals.size(); ++i) {
                        Animal animal = (Animal) animals.get(i);
                        System.out.println("=========================");
                        System.out.println("Indice: " + i);
                        System.out.println("Nombre: " + animal.getNombre());
                        System.out.println("Edad: " + animal.getEdad());
                    }
                    break;


                case 5:
                    System.out.println("Que mascota deseas adoptar");
                    for (int i = 0; i < animals.size(); ++i) {
                        Animal animal = animals.get(i);
                        System.out.println("=========================");
                        System.out.println("Indice: " + i);
                        System.out.println("Nombre: " + animal.getNombre());
                        System.out.println("Edad: " + animal.getEdad());
                    }
                    opcion = sc.nextInt();
                    if (opcion >= 0 && opcion < animals.size()) {
                        Animal adoptado = animals.get(opcion);
                        System.out.println("Adoptaste a " + adoptado.getNombre());
                        System.out.println("No te vamos a extrañar " + adoptado.getNombre() + "!");
                    } else {
                        System.out.println("Numero invalido");
                    }
                    animals.remove(opcion);


                    break;


                case 6:
                    System.out.println("Saliendo...");
                    break;


            }


        }

    }

    static {
        sc = new Scanner(System.in);
    }
}


/*
CODIDO PARA IMPRIMIR PERRO Y GATO "mueve la cola, ronronea!"

        Perro dog = new Perro("Molly", 8);
        dog.interactuar();

        Gato cat = new Gato("Luna", 8);
        cat.interactuar();

 */

/*
            CODIGO DO-WHILE

            int edad;
            do {
                System.out.println("Ingrese la edad");
                edad = sc.nextInt();

                if (edad <= 0){
                    System.out.println("Edad no valida");
                }
            }while (edad <=0);

             */
