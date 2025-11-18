package com.curso.service;

import com.curso.model.Pedido;

import java.util.List;

public interface PedidosService {
    List<Pedido> pedidos();
    void altaPedido(Pedido pedido);
}
