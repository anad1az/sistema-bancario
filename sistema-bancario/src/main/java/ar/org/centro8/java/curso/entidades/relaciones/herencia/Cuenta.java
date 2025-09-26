package ar.org.centro8.java.curso.entidades.relaciones.herencia;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class Cuenta {
    private int nroCuenta; 
    private Cliente cliente; 
    private double saldo; 

    public void depositarEfectivo(double monto){
        setSaldo( getSaldo() + monto);
    }

    public void extraerEfectivo(double monto){
        if(getSaldo() - monto < 0){
            System.out.println("saldo insuficiente");
        } else setSaldo(getSaldo() - monto);    
    }
}