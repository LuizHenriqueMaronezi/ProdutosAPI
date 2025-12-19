package io.github.LuizHenriqueMaronezi.produtosapi.controller;

import io.github.LuizHenriqueMaronezi.produtosapi.model.Product;
import io.github.LuizHenriqueMaronezi.produtosapi.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("produtos")
public class ProductController {

    private ProductRepository productRepository;

    public ProductController(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    @PostMapping
    public Product save(@RequestBody Product product){

        var id = UUID.randomUUID().toString(); //UUID = Universal Unique ID
        product.setId(id);

        productRepository.save(product);
        
        System.out.println("Produto recebido: " + product);
        return product;
    }

}
