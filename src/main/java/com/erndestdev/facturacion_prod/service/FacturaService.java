package com.erndestdev.facturacion_prod.service;

import com.erndestdev.facturacion_prod.Model.DetailsFactura;
import com.erndestdev.facturacion_prod.Model.Factura;
import com.erndestdev.facturacion_prod.Model.Product;
import com.erndestdev.facturacion_prod.dto.RequestDetailsFacturaDTO;
import com.erndestdev.facturacion_prod.dto.RequestFacturaDTO;
import com.erndestdev.facturacion_prod.dto.ResponseFacturaDTO;
import com.erndestdev.facturacion_prod.repository.FacturaRepository;
import com.erndestdev.facturacion_prod.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class FacturaService {

    private final FacturaRepository facturaRepository;
    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    public FacturaService(FacturaRepository facturaRepository, ProductRepository productRepository, ModelMapper modelMapper) {
        this.facturaRepository = facturaRepository;
        this.productRepository = productRepository;
        this.modelMapper = modelMapper;
    }

    //Get All facturas
    public List<ResponseFacturaDTO> findAll(){

        return facturaRepository.findAll().stream().map(
                factura -> modelMapper.map(factura, ResponseFacturaDTO.class)
        ).collect(Collectors.toList());
    }

    //Get facturas for id
    public Optional findById(Integer id){
        return facturaRepository.findById(id).map(
            factura -> modelMapper.map(factura, ResponseFacturaDTO.class)
        );
    }
    //Delete factura for id
    public void deleteByid(Integer id){
        facturaRepository.deleteById(id);
    }


    //saved factura
    //Indica que todo se tiene que ejecutar en una sola acción, si en dado caso llega a fallar una inserción se haga un rollback de todas las operaciones y no se inserte nada
    @Transactional
    public ResponseFacturaDTO saved(RequestFacturaDTO requestFacturaDTO){

        Factura factura = new Factura();
        BigDecimal subtotalFactura = BigDecimal.ZERO;
        Set<DetailsFactura> details = new HashSet<>();

        factura.setNumberFactura(requestFacturaDTO.getNumberFactura());
        for (RequestDetailsFacturaDTO detailsFacturaDTO : requestFacturaDTO.getDetailsFacturas() ){
            //Product product = productRepository.findById(detailsFacturaDTO.getIdProducto()).get();
            Product product = productRepository.findById(detailsFacturaDTO.getIdProduct()).orElseThrow(
                    ()->{
                        return  new RuntimeException("Producto no encontrado");
                    }
            );
            BigDecimal totalProducto = product.getPrice().multiply(BigDecimal.valueOf(detailsFacturaDTO.getQuantity()));

            subtotalFactura = subtotalFactura.add(totalProducto);
            DetailsFactura detailsFactura = new DetailsFactura();
            detailsFactura.setIdProduct(product.getId());
            detailsFactura.setPrice(product.getPrice());
            detailsFactura.setQuantity(detailsFacturaDTO.getQuantity());
            detailsFactura.setTotal(totalProducto);
            detailsFactura.setFactura(factura);
            details.add(detailsFactura);
        }
        factura.setDetailsFacturas(details);
        factura.setSubTotal(subtotalFactura);
        factura.setTotal(subtotalFactura.add(subtotalFactura.multiply(BigDecimal.valueOf(factura.getIVA()))));
        Factura savedFactura = facturaRepository.save(factura);

        return modelMapper.map(savedFactura, ResponseFacturaDTO.class);

    }
}
