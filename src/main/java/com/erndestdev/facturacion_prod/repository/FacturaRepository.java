package com.erndestdev.facturacion_prod.repository;

import com.erndestdev.facturacion_prod.Model.Factura;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FacturaRepository extends JpaRepository<Factura, Integer> {
}
