package in.ankit.mapper;


import org.mapstruct.Mapper;

import in.ankit.dto.ProductDTO;
import in.ankit.models.Product;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    Product toProduct(ProductDTO productDTO);
}
