public class Empleado {
    
    protected String nip;
    protected String codigo;
    protected String nombre;
    protected String direccion;
    protected String email;
    protected Fecha fechaVinculacion;
    protected Deduccion deduccion;

    public String getNip() { 
        return nip; 
    }
    public String getCodigo() { 
        return codigo; 
    }
    public String getNombre() { 
        return nombre; 
    }
    public String getDireccion() { 
        return direccion; 
    }
    public String getEmail() { 
        return email; 
    }
    public Fecha getFechaVinculacion() { 
        return fechaVinculacion; 
    }

    public void setNip(String nip) { 
        this.nip = nip; 
    }
    public void setCodigo(String codigo) { 
        this.codigo = codigo; 
    }
    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }
    public void setDireccion(String direccion) { 
        this.direccion = direccion; 
    }
    public void setEmail(String email) { 
        this.email = email; 
    }
    public void setFechaVinculacion(Fecha fechaVinculacion) { 
        this.fechaVinculacion = fechaVinculacion; 
    }
}