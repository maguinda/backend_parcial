package com.example.ecommerce.service;

import com.example.ecommerce.entity.Product;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // Crear producto
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    // Listar todos
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Buscar por id
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // Actualizar
    public Product updateProduct(Long id, Product updatedProduct) {
        return productRepository.findById(id)
                .map(product -> {
                    product.setNombre(updatedProduct.getNombre());
                    product.setPrecio(updatedProduct.getPrecio());
                    product.setCantidad(updatedProduct.getCantidad());
                    product.setCategoria(updatedProduct.getCategoria());
                    return productRepository.save(product);
                })
                .orElseThrow(() -> new RuntimeException("Product not found with id " + id));
    }

    // Eliminar
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found with id " + id);
        }
        productRepository.deleteById(id);
    }
}

