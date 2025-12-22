package io.github.LuizHenriqueMaronezi.produtosapi.controller;

import io.github.LuizHenriqueMaronezi.produtosapi.model.Product;
import io.github.LuizHenriqueMaronezi.produtosapi.repository.ProductRepository;
import lombok.val;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("produtos")
public class ProductController {

    private ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @PostMapping
    public Product save(@RequestBody Product product) {

        var id = UUID.randomUUID().toString(); //UUID = Universal Unique ID
        product.setId(id);

        productRepository.save(product);

        System.out.println("Novo produto recebido: " + product);
        return product;
    }

    @GetMapping("/{id}")
    public Product getPerId(@PathVariable("id") String id) {

        System.out.println("Produto buscado: " + productRepository.findById(id));
        return productRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        productRepository.deleteById(id);
        System.out.println("Produto deletado!");
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable String id,
                          @RequestBody Product product) {
        product.setId(id);
        productRepository.save(product);

        System.out.println("Produto Atualizado: " + product);
        return product;
    }

    @GetMapping
    public List<Product> search(@RequestParam("name") String name) {

        System.out.println("Produto Buscado por nome: " + name);
        return productRepository.findByName(name);
    }
}
