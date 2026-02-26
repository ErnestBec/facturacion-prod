package com.erndestdev.facturacion_prod.dto;

import lombok.Data;

import java.math.BigDecimal;

//Crea metodos getter y setter en lombook, implicitamente
@Data
public class ProductDTO {
    private Integer id;
    private String name;
    private String details;
    private BigDecimal price;



}
