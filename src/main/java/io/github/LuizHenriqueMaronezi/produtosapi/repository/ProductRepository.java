package io.github.LuizHenriqueMaronezi.produtosapi.repository;

import io.github.LuizHenriqueMaronezi.produtosapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {

}
