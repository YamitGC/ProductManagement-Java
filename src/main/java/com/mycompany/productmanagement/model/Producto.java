package com.mycompany.productmanagement.model;

public abstract class Producto {
    private String codigo;
    private String nombre;
    private double precioBase;
    private int cantidadDisponible;
    private boolean activo;
    
    public Producto(String codigo, String nombre, double precioBase, int cantidadDisponible, boolean activo){
        this.codigo = codigo;
        this.nombre = nombre;
        setPrecioBase(precioBase);
        setCantidadDisponible(cantidadDisponible);
        this.activo = activo;
    }
    
    
    public String getCodigo(){
        return codigo;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public double getPrecioBase(){
        return precioBase;
    }
    
    public int getCantidadDisponible(){
        return cantidadDisponible;
    }
    
    public boolean isActivo(){
        return activo;
    }
    
    public void setCodigo(String codigo){
        this.codigo = codigo;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public void setPrecioBase(double precioBase){
    if (precioBase <= 0){
            throw new IllegalArgumentException("El precio base debe ser mayor que cero.");
        }
        this.precioBase = precioBase;
    }
    
    public void setCantidadDisponible(int cantidadDisponible){
        if (cantidadDisponible < 0){
            throw new IllegalArgumentException("La cantidad disponible no puede ser negativa.");
        }
        this.cantidadDisponible = cantidadDisponible;
    }
    
    public void setActivo(boolean activo){
        this.activo = activo;
    }
    
    public abstract double calcularPrecioFinal();
    
    public String mostrarInformacion(){
    return "Código: " + codigo +
            "\nNombre: " + nombre +
            "\nPrecio Base: " + precioBase +
            "\nCantidad Disponible: " + cantidadDisponible +
            "\nActivo?: " + activo;
    }
    
    public double calcularValorEnInventario(double precioFinal){
    return calcularPrecioFinal() * cantidadDisponible;
    }
}
