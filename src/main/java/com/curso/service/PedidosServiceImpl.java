package com.curso.service;

import com.curso.dao.PedidosDao;
import com.curso.model.Pedido;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Date;
import java.util.List;
import java.util.Objects;

@Service
public class PedidosServiceImpl implements PedidosService {

    private final PedidosDao pedidosDao;
    RestTemplate restTemplate = new RestTemplate();

    @Value("${app.url}")
    private String URL;

    @Autowired
    public PedidosServiceImpl(PedidosDao pedidosDao, RestTemplate restTemplate) {
        this.pedidosDao = pedidosDao;
        this.restTemplate = restTemplate;
    }

    @Override
    public List<Pedido> pedidos() {
        return pedidosDao.findAll();
    }

    @Override
    public void altaPedido(Pedido pedido) {
        pedido.setFechaPedido(new Date());
        pedido.setTotal(pedido.getUnidades()*obtenerPrecio(pedido.getCodigoProducto()));
        pedidosDao.save(pedido);
        actualizarStock(pedido.getCodigoProducto(), pedido.getUnidades());
    }

    private double obtenerPrecio(int codigoProducto) {
        return Double.parseDouble(Objects.requireNonNull(restTemplate.getForObject(URL + "/precio/{codigo}", String.class, codigoProducto)));
    }

    private void actualizarStock(int codigoProducto, int unidades) {
        restTemplate.put(URL+"/producto/{codigoProducto}/{unidades}", null,  codigoProducto, unidades);
    }
}
