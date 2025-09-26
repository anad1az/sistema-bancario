package ar.org.centro8.java.curso.entidades.relaciones.herencia;

import java.lang.annotation.Documented;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)

public class CuentaCorriente extends Cuenta{
    private double montoDescubierto;

    public CuentaCorriente(int nroCuenta, Cliente cliente, double saldo, double montoDescubierto) {
        super(nroCuenta, cliente, saldo);
        this.montoDescubierto = montoDescubierto;
    } 


    //me tira error porque me dice que tengo que poner double en vez de Cheque. 
    public void depositarCheque(Cheque montoCheque){ 
        setSaldo(getSaldo() + montoCheque);
    }

    @Override
    public void extraerEfectivo(double monto){
        if(getSaldo() + montoDescubierto < monto){
            System.out.println("saldo insuficiente");
        } else setSaldo(getSaldo() - monto);    
    }
}

