package org.example;

abstract class Animal { //PASO 1.1

    private String nombre; //PASO 1.2
    private int edad;


    public Animal(String nombre, int edad) { //PASO 1.3
        this.nombre = nombre;
        this.edad = edad;
    }


    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return this.edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public abstract void interactuar();//PASO 1.4









     /*   //DIFERENTES CONSTRUCTORES CON DIFERENTES PARAMETROS
    public Animal(String nombre){
        System.out.println("soy el constructor de un parametro");
    }

    public Animal(){
        System.out.println("soy un constructor vacio");
    }

     */
}



