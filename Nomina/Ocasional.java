public class Ocasional extends Profesores {
    
    private int mesesContrato;
    private double salarioMes;
    private String modalidad;

    public int getMesesContrato() { 
        return mesesContrato; 
    }
    public double getSalarioMes() { 
        return salarioMes; 
    }
    public String getModalidad() { 
        return modalidad; 
    }

    public void setMesesContrato(int mesesContrato) { 
        this.mesesContrato = mesesContrato; 
    }
    public void setSalarioMes(double salarioMes) { 
        this.salarioMes = salarioMes; 
    }
    public void setModalidad(String modalidad) { 
        this.modalidad = modalidad; 
    }

    public double calcularSalario() {
        return mesesContrato * salarioMes;
    }
}