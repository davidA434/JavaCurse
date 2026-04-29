package org.example;

public class Gato extends Animal {//PASO 2.2


    public Gato(String nombre, int edad) {
        super(nombre, edad);

    }

    //PASO 2.3
    @Override
    public void interactuar() {
        System.out.println(getNombre() + " ronronea!");
    }

}
