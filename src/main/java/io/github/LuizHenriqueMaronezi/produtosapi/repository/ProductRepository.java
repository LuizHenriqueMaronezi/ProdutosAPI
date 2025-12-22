package io.github.LuizHenriqueMaronezi.produtosapi.repository;

import io.github.LuizHenriqueMaronezi.produtosapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, String> {

    List<Product> findByName(String name);
}
