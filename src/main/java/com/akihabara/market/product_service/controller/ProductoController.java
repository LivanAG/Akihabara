package com.akihabara.market.product_service.controller;

import com.akihabara.market.product_service.model.ProductoOtaku;
import com.akihabara.market.product_service.repository.ProductoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Tag(name = "Productos", description = "Operaciones CRUD para productos otaku")
@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoRepository productoRepository;

    public ProductoController(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Operation(summary = "Obtener todos los productos", description = "Devuelve una lista de todos los productos registrados.")
    @GetMapping
    public List<ProductoOtaku> getAllProductos() {
        return productoRepository.findAll();
    }

    @Operation(summary = "Obtener producto por ID", description = "Devuelve un producto especifico segun su ID.")
    @GetMapping("/{id}")
    public ProductoOtaku getProductoById(@PathVariable Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Producto no encontrado con ID: " + id));
    }

    @Operation(summary = "Crear nuevo producto", description = "Agrega un nuevo producto al inventario otaku.")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductoOtaku createProducto(@Valid @RequestBody ProductoOtaku producto) {
        return productoRepository.save(producto);
    }

    @Operation(summary = "Actualizar producto", description = "Actualiza un producto existente por ID.")
    @PutMapping("/{id}")
    public ProductoOtaku updateProducto(@PathVariable Long id, @Valid @RequestBody ProductoOtaku producto) {
        ProductoOtaku existente = productoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Producto no encontrado con ID: " + id));

        existente.setNombre(producto.getNombre());
        existente.setCategoria(producto.getCategoria());
        existente.setPrecio(producto.getPrecio());
        existente.setStock(producto.getStock());

        return productoRepository.save(existente);
    }

    @Operation(summary = "Eliminar producto", description = "Elimina un producto del inventario otaku por ID.")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProducto(@PathVariable Long id) {
        if (!productoRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Producto no encontrado con ID: " + id);
        }
        productoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
