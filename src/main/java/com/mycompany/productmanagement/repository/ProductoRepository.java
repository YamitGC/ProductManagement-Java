/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.productmanagement.repository;

import java.util.ArrayList;

import com.mycompany.productmanagement.model.Producto;

public class ProductoRepository {
    private ArrayList<Producto> listaProducto = new ArrayList<>();
    
    public void guardar(Producto producto){
        listaProducto.add(producto);
    }
    
    public ArrayList<Producto> listarTodos(){
        return new ArrayList<>(listaProducto);
    }
    
    public Producto buscarPorCodigo(String codigo){
    
        for (Producto producto : listaProducto){
        
            if(producto.getCodigo().equals(codigo)){
            
                return producto;
            }
        
        }
    return null;
    }
    
    public boolean eliminarPorCodigo(String codigo){
        return listaProducto.remove(buscarPorCodigo(codigo));
    }
    
    public boolean existeCodigo(String codigo){
        return buscarPorCodigo(codigo) != null;
    }
    

}
