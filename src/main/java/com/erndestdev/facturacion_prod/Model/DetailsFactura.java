package com.erndestdev.facturacion_prod.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "details_facturas")
@Setter
@Getter
public class DetailsFactura {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer idProduct;
    private Integer quantity;
    private BigDecimal price;
    private BigDecimal total;

    @CreationTimestamp
    private LocalDateTime dateCreated;

    //La anotacion nos ayuda a establecer la relacion 1 a muchos
    //El nombre del atributo debe de ser el mismo que colquemos en @OneToMany
    @ManyToOne
    /*
    Esta propiedad nos ayuda a que no se haga un blucle infinito ya que con la relacion
    nos manda toda la lista por cada factura detalles y asi recursivamente
    */
    @JsonIgnore
    private Factura factura;


}
