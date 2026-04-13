public class Profesores extends Empleado {
        
    protected String especialidad;
    protected String departamento;
    protected String categoria;

    public String getEspecialidad() { 
        return especialidad; 
    }
    public String getDepartamento() { 
        return departamento; 
    }
    public String getCategoria() { 
        return categoria; 
    }

    public void setEspecialidad(String especialidad) { 
        this.especialidad = especialidad; 
    }
    public void setDepartamento(String departamento) { 
        this.departamento = departamento; 
    }
    public void setCategoria(String categoria) { 
        this.categoria = categoria; 
    }
}