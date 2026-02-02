package org.example.product_management_system.repository;

import org.example.product_management_system.model.productModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface productRepository extends MongoRepository < productModel, String> {
}
