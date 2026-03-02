package com.erndestdev.facturacion_prod.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

@Data
public class ResponseFacturaDTO {
    private Integer id;
    private String numberFactura;
    private BigDecimal total;
    private BigDecimal subTotal;
    private LocalDateTime dateCreated;
    private Set<ResponseDetailsFacturaDTO> detailsFacturas;
}
