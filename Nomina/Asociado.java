public class Asociado extends Profesores {
    private double salarioBase;

    public double getSalarioBase() { 
        return salarioBase; 
    }
    public void setSalarioBase(double salarioBase) { 
        this.salarioBase = salarioBase; 
    }

    public int calcularAntiguedad() {
        System.out.println("Calculando antigüedad...");
        return 0;
    }
}