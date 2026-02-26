package com.erndestdev.facturacion_prod.repository;

import com.erndestdev.facturacion_prod.Model.Product;
import com.erndestdev.facturacion_prod.dto.ProductDTO;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductRepository extends JpaRepository<Product, Integer> {

}
