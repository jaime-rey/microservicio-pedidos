package com.curso.dao;

import com.curso.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidosDao extends JpaRepository<Pedido, Integer> {
}
