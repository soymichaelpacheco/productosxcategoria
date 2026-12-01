package com.michaeldaniel.productosxcategoria.repository;

import com.michaeldaniel.productosxcategoria.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    //Método personalizado para buscar productos por ID de categoria
    List<Producto> findByCategoriaId(Long categoriaId);
}
