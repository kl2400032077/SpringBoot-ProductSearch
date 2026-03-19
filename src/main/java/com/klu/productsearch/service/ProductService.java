package com.klu.productsearch.service;

import com.klu.productsearch.entity.Product;
import com.klu.productsearch.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public List<Product> getByCategory(String category) {
        return repo.findByCategory(category);
    }

    public List<Product> getByPriceRange(double min, double max) {
        return repo.findByPriceBetween(min, max);
    }

    public List<Product> getSortedProducts() {
        return repo.getAllSortedByPrice();
    }

    public List<Product> getExpensiveProducts(double price) {
        return repo.getProductsAbovePrice(price);
    }
}