package com.curso.controller;

import com.curso.model.Pedido;
import com.curso.service.PedidosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
public class PedidosController {

    PedidosService pedidosService;

    @Autowired
    public PedidosController(PedidosService pedidosService) {
        this.pedidosService = pedidosService;
    }

    @GetMapping(value = "pedidos", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Pedido> pedidos(){
        return pedidosService.pedidos();
    }

    @PostMapping(value = "pedidos", consumes = MediaType.APPLICATION_JSON_VALUE)
    public void altaPedido(@RequestBody Pedido pedido){
        pedidosService.altaPedido(pedido);
    }
}
