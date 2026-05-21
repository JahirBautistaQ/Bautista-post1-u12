package com.empresa.pedidos.dominio.puertos;

import com.empresa.pedidos.dominio.Pedido;
import com.empresa.pedidos.dominio.TipoPedido;

/**
 * Contrato Strategy para procesar pedidos.
 */
public interface ProcesadorPedido {

    /**
     * Retorna el tipo de pedido soportado.
     */
    TipoPedido getTipo();

    /**
     * Procesa el pedido y calcula su costo.
     */
    void procesar(Pedido pedido);

}