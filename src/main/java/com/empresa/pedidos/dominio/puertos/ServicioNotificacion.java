package com.empresa.pedidos.dominio.puertos;

import com.empresa.pedidos.eventos.PedidoProcesadoEvent;

/**
 * Puerto para servicios de notificación.
 */
public interface ServicioNotificacion {

    void notificar(PedidoProcesadoEvent evento);

}