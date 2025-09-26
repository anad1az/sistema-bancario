 package ar.org.centro8.java.curso.entidades.relaciones.herencia;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)

public class CuentaConvertibilidad extends CuentaCorriente{
    //Atributos de Cuenta Convertibilidad
    private double saldoEnDolares;
    
    //Constructores
    public CuentaConvertibilidad(int nroCuenta, Cliente cliente, double saldo, double montoDescubierto,
            double saldoEnDolares) {
        super(nroCuenta, cliente, saldo, montoDescubierto);
        this.saldoEnDolares = saldoEnDolares;
    }

    // Métodos CuentaConvertibilidad
    public void depositarDolares(double monto){
        setSaldoEnDolares(getSaldoEnDolares() + monto);
    }

    public void extraerDolares(double monto){
        if(getSaldoEnDolares() - monto < 0) System.out.println("Fondos de dólares insuficientes para realiza esta operación");
        else setSaldoEnDolares(getSaldoEnDolares() - monto);
    }

}