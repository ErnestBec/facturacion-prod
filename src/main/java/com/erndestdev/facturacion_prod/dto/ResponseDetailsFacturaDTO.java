package com.erndestdev.facturacion_prod.dto;

import lombok.Data;

import java.math.BigDecimal;

//Nos da los getter y setter y el to string
@Data
public class ResponseDetailsFacturaDTO {
    private Integer idProduct;
    private Integer quantity;
    private BigDecimal price;
    private BigDecimal total;


}
