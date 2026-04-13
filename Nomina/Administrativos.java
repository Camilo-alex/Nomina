public class Administrativos extends Empleado {
    
    private Dependencia dependencia;
    private String cargo;
    private Bonificacion bonificacion;

    public Dependencia getDependencia() { 
        return dependencia; 
    }
    public String getCargo() { 
        return cargo; 
    }
    public Bonificacion getBonificacion() { 
        return bonificacion; 
    }

    public void setDependencia(Dependencia dependencia) { 
        this.dependencia = dependencia; 
    }
    public void setCargo(String cargo) { 
        this.cargo = cargo; 
    }
    public void setBonificacion(Bonificacion bonificacion) { 
        this.bonificacion = bonificacion; 
    }
}