package ar.org.centro8.java.curso.entidades.relaciones.herencia;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString (callSuper = true)

public class CajaAhorro extends Cuenta{
    private double tasaInteres;

    public CajaAhorro(int nroCuenta, Cliente cliente, double saldo, double tasaInteres) {
        super(nroCuenta, cliente, saldo);
        this.tasaInteres = tasaInteres;
    }     

    public void cobrarInteres(double monto){
        //ya sé que va Math.round pero no recuerdo cómo era exactamente. 
        setSaldo(getSaldo() + monto * (tasaInteres/100));
    }
}
