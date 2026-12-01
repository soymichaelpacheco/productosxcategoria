package com.michaeldaniel.productosxcategoria.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "producto")
@Data
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String nombre;
    private Double precio;
    private Integer stock;

    @ManyToOne
    @JoinColumn(name="categoria_id")
    private Categoria categoria;
}
