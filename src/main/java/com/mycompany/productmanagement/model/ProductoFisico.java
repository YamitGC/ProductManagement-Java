package com.mycompany.productmanagement.model;

public class ProductoFisico extends Producto{
    private double peso;
    private double costoEnvio;
    
    public ProductoFisico(String codigo, String nombre, double precioBase, int cantidadDisponible, boolean activo, double peso, double costoEnvio){

    super(codigo, nombre, precioBase, cantidadDisponible, activo);
    setPeso(peso);
    setCostoEnvio(costoEnvio);
    }
    
    @Override
    public double calcularValorEnInventario(double precioFinal){
    return precioFinal + costoEnvio;
    }

    @Override
    public double calcularPrecioFinal() {
        double recargo = 0.0;

        double precioBasePadre = getPrecioBase(); 

        if (this.peso > 10) {
            recargo = precioBasePadre * 0.08; 
        }

        return precioBasePadre + this.costoEnvio + recargo;
    }
    
    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor que cero");
        }
        this.peso = peso;
    }

    public double getCostoEnvio() {
        return costoEnvio;
    }

    public void setCostoEnvio(double costoEnvio) {
        if (costoEnvio < 0) {
            throw new IllegalArgumentException("El costo de envío no puede ser negativo");
        }
        this.costoEnvio = costoEnvio;
    }
    
    


}
