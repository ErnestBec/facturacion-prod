package com.erndestdev.facturacion_prod.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "facturas")
@Setter
@Getter
public class Factura {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String numberFactura;
    private BigDecimal subTotal;
    private  BigDecimal total;

    //Nos indica que no se creara un campo de este tipo en BD
    @Transient
    private final double IVA = 0.15; // 15% IVA

    //Nos ayuda a establecer la relación uno amuchos, con las siguientes propiedades:
    //- cascade, ayuda a que los cambios realizados en la tabla Factura, se propagan en las entidades hijas
    //- mappedBy, le asigna un identificador a la tabla para las tablas en donde se colocara como llave foranea
    //- orphanRemoval, indica  que su hijo deja de estar asociado al padre
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "factura", orphanRemoval = true)
    //La relacion de uno a muchos se establece mediante una lista, en este caso un set por que todos tienen que ser unicos
    private Set<DetailsFactura> detailsFacturas;
    @CreationTimestamp
    private LocalDateTime dateCreated;
}
