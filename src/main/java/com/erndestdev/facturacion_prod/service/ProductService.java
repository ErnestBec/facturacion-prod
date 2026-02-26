package com.erndestdev.facturacion_prod.service;

import com.erndestdev.facturacion_prod.Model.Product;
import com.erndestdev.facturacion_prod.dto.ProductDTO;
import com.erndestdev.facturacion_prod.repository.ProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    public ProductService(ModelMapper modelMapper, ProductRepository productRepository) {
        this.modelMapper = modelMapper;
        this.productRepository = productRepository;
    }

    //save --> recibe como parámetro un productoDTO
    public ProductDTO save(ProductDTO productDTO){

        //Convertimos a un producto, ya que para almacenarlo no podemos con productDTO
        Product product = modelMapper.map(productDTO, Product.class);
        //Retornamos un productoDTO, para ello mapeamos el producto que nos devuelve el save()
        return modelMapper.map(productRepository.save(product), ProductDTO.class);

    }

    //findAll
    public List<ProductDTO> findAll (){
        //Desde product repository obtengo la lista de productos con .findAll()
        //Uso stream para convertir la lista en una secuencia de elementos
        return productRepository.findAll().stream().map(
                product ->{
                    //Para cada producto recibido lo mapeo a un productDTO
                    return modelMapper.map(product , ProductDTO.class);
                }
                //Finalmente regreso los datos un tipo list parapoder devolverlos
        ).collect(Collectors.toList());
    }

    //findById, se utiliza Optional ya que es probalble que nos devuelva null en caso de no existir el recurso
    //Optional si no encuentra el valor buscado nos devuelve null
    public Optional<ProductDTO> findById(Integer id){
        //Mediante productRepository realizamos la busqueda del producto con el id pasado
        return productRepository.findById(id).map(
          product -> {
              //Converitimos el valor devuelto a productDTO
              return modelMapper.map(product, ProductDTO.class);
          }
        );
    }

    //delete
    public Boolean delete(Integer id){
        //Usando product Repository buscamos el producto mediante Id
        return productRepository.findById(id).map(
                //EN caso de si encontrar el producto procedemos a eliminarlo
                product -> {
                    //usando productRepository para eliminar el producto, si todo sale bien retornamos true
                    productRepository.delete(product);
                    return true;
                }
                //Si llega a fallar o no se encuentra el producto, retornamos false
        ).orElse(false);
    }

    //update
    //Usamos el Optional ya que nos ayuda a retornar null en caso de no encontrar el producto
    public Optional<ProductDTO> update(ProductDTO productDTO){
        //Convertimos a Product para poder realizar el update
        Product product = modelMapper.map(productDTO, Product.class);
        //Realizamos la busqueda primero de nuestro producto
        return productRepository.findById(product.getId()).map(
                productDB->{
                    //Si se encuentra el producto, procesdemos a actualizar su informacion
                    //Retornamos un ProductDTO
                    return  modelMapper.map(productRepository.save(product), ProductDTO.class);
                }
        );
    }
}
