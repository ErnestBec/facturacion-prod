package com.erndestdev.facturacion_prod.controller;

import com.erndestdev.facturacion_prod.dto.ProductDTO;
import com.erndestdev.facturacion_prod.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//Anotación para indicar que es un controlador
@RestController
//Anotación para definir la ruta principal de nuestro endpoint
@RequestMapping("/api/v1/products")
//Nos ayuda a crear logs de errores o información
@Slf4j
public class ProductController {

    public final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    //Usamos la anotación de PostMapping para indicar que nuestro endPoint es de tipo POST
    @PostMapping
    public ResponseEntity<ProductDTO> save(@RequestBody ProductDTO productDTO){
        log.info("El objeto a crear es este: {}", productDTO);
        return  new ResponseEntity<>(productService.save(productDTO), HttpStatus.CREATED);
    }

    //Indicamos que sera un endpoint de tipo GET
    @GetMapping
    public ResponseEntity<List<ProductDTO>> findAll(){
        //Obtenemos de productServoce la lita de todos los productos
        List<ProductDTO> productDTOS = productService.findAll();

        //Validamos si la lista contiene productos
        if (productDTOS.isEmpty()){
            //En caso de no contener retornamos nada
            return ResponseEntity.noContent().build();
        }
        //Retornamos la lista de productos
        return ResponseEntity.ok(productDTOS);
    }

    //Usamos la anotación GetMapping, con nuestra variable uri
    @GetMapping("/{id}")
    //Usamos la Anotación @PathVaribale para obtener id que envie el usaurio
    public ResponseEntity<ProductDTO> findById(@PathVariable Integer id){
        //Desde productService hacemos la busqueda id, en caso de sí encontrarlo lo retornamos
        return  productService.findById(id).map(
                // Método de Referencia -->esto es lo mismo que ** return ResponseEntity.ok(productDTO) **
                ResponseEntity::ok
                //En caso de no encontrarlo retornamos un not Found
        ).orElseGet(()-> ResponseEntity.notFound().build());
    }

    //Usamos la anotación GetMapping, con nuestra variable uri
    @DeleteMapping("/{id}")
    //Usamos la Anotación @PathVaribale para obtener id que envie el usaurio
    public ResponseEntity<Void> deleteById(@PathVariable Integer id){
        //Verificamos si se pudo eliminar el recurso
        if(productService.delete(id)) {
            //En caso de que si se puedo eliminar, se retorna success
            return ResponseEntity.noContent().build();
        }
        //EN caso de que no, se retorna un notFound()
        return ResponseEntity.notFound().build();
    }

    //Usamos la Anotación de @PutMapping para indicar que es de tipo put
    @PutMapping
    //Usamos la anotacion @RequestBody para indicar que recibimos un producto del cliente
    public ResponseEntity<ProductDTO> uodate(@RequestBody ProductDTO productDTO){
        //usando productService para actualizarlo
        return productService.update(productDTO).map(
                //En caso que todo se actualice correctamente, se retorna in Ok
                ResponseEntity::ok
        ).orElseGet(
                //En caso de que no se manda que no se encotro el recurso
                ()->ResponseEntity.notFound().build()
        );

    }
}
