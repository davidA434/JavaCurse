package org.example;

public class Perro extends Animal {//PASO 2.1

    public Perro(String nombre, int edad) {
        super(nombre, edad);

    }

    //PASO 2.3
    @Override
    public void interactuar() {
        System.out.println(getNombre() + " mueve la cola");
    }

}
