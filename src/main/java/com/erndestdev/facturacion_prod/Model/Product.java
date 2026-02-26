package com.erndestdev.facturacion_prod.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.cglib.core.Local;

import java.math.BigDecimal;
import java.time.LocalDateTime;

//Indica que es un a entidad
@Entity
//Indica el nombre de la tabla
@Table(name = "products" )
//Inserta getters y setter mediante lombook
@Getter
@Setter
public class Product {
    //Idica que es un id o PK
    @Id
    //Indica que nuestro valor ID sera Autoincrementeable, ademas que no es necesario apsarselo al crear un registro
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String details;
    private BigDecimal price;

    //Esta anotación nos permite decir que el campo no se actualice cuando ocurra un update
    @Column(updatable = false)
    //Será un tipo de tiempo y hora al crearse
    @CreationTimestamp
    private LocalDateTime dateCreated;
    //Será un tipo de tiempo y hora al actualizarse
    @UpdateTimestamp
    private LocalDateTime dateUpdated;
}
