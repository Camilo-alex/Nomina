public class Catedratico extends Profesores {
    
    private int horas;
    private double valorHora;

    public int getHoras() { 
        return horas; 
    }
    public double getValorHora() { 
        return valorHora; 
    }

    public void setHoras(int horas) { 
        this.horas = horas; 
    }
    public void setValorHora(double valorHora) { 
        this.valorHora = valorHora; 
    }

    public double calcularSalario() {
        return horas * valorHora;
    }
}