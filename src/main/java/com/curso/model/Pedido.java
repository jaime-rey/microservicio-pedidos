package com.curso.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // for MySQL AUTO_INCREMENT
    private Integer idPedido;
    private int codigoProducto;
    private int unidades;
    private double total;
    private Date fechaPedido;
}
