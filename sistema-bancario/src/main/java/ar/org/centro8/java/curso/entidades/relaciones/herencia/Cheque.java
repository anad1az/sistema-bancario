package ar.org.centro8.java.curso.entidades.relaciones.herencia;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class Cheque {
    private double montoCheque;
    private String bancoEmisor; 
    private LocalDate fechaPago; 
}
