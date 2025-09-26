package ar.org.centro8.java.curso.entidades.relaciones.herencia;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)

public class ClienteEmpresa extends Cliente{
    //Atributos
    private String nombreFantasia; 
    private String cuit;
    
    //Constructores
    public ClienteEmpresa(String nroCliente, String nombreFantasia, String cuit) {
        super(nroCliente);
        this.nombreFantasia = nombreFantasia;
        this.cuit = cuit;
    } 
}
