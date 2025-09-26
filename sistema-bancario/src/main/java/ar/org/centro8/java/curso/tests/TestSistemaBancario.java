package ar.org.centro8.java.curso.tests;

import ar.org.centro8.java.curso.entidades.relaciones.herencia.ClienteIndividual;

public class TestSistemaBancario {
    public static void main(String[] args) {
        //TEST CLIENTE
        ClienteIndividual clienteIndividual1 = new ClienteIndividual("1", "Juan", "Garcia", "27564990");
        System.out.println("Cliente individual 1: " + clienteIndividual1);
    }

}
