package org.example;

import java.util.ArrayList;
import java.util.List;

public class Pedidos {
    private String idPedido;
    private List<Producto> producto = new ArrayList<>();

    public Pedidos() {
    }

    public Pedidos(String idPedido, List<Producto> producto) {
        this.idPedido = idPedido;
        this.producto = producto;
    }

    public String getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(String idPedido) {
        this.idPedido = idPedido;
    }

    public List<Producto> getProducto() {
        return producto;
    }

    public void setPedidos(List<Producto> producto) {
        this.producto = producto;
    }

    public void agregar(Producto producto){
        this.producto.add(producto);
    }

    public List<Producto> mostrarDetalles(){
        return producto;
    }

    @Override
    public String toString() {
        return "Pedidos{" +
                "idPedido='" + idPedido + '\'' +
                ", pedidos=" + producto +
                '}';
    }
}
