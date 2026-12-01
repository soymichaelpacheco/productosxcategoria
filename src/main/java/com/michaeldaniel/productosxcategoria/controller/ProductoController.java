package com.michaeldaniel.productosxcategoria.controller;

import com.michaeldaniel.productosxcategoria.model.Categoria;
import com.michaeldaniel.productosxcategoria.model.Producto;
import com.michaeldaniel.productosxcategoria.repository.CategoriaRepository;
import com.michaeldaniel.productosxcategoria.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ProductoController {
    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @GetMapping("/productos")
    public String listarProductos(@RequestParam(required = false) Long categoriaId, Model model) {
        List<Producto> productos;

        //Si se seleccionó una categoria, filtramos ; si no, mostramos todos
        if (categoriaId != null && categoriaId > 0) {
            productos = productoRepository.findByCategoriaId(categoriaId);
        }else {
            productos = productoRepository.findAll();
        }

        List<Categoria> categorias = categoriaRepository.findAll();
        model.addAttribute("productos", productos);
        model.addAttribute("categorias", categorias);
        model.addAttribute("categoriaSeleccionada", categoriaId);

        return "productos"; //Nombre de la vista HTML
    }
}
