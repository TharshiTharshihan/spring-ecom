package com.tharshihan.e_commerce_spring.service;

import com.tharshihan.e_commerce_spring.model.Product;
import com.tharshihan.e_commerce_spring.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepo productRepo;

    public List<Product>getAllProduct(){
        List<Product> products = productRepo.findAll();
        return products;
    }

    public Product getProductById(Long id){
        return productRepo.findById(id).orElseThrow(()->new RuntimeException("product not found with this id :"+id));

    }


    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageDate(imageFile.getBytes());
        return productRepo.save(product);
    }

    public Product updateProduct(Long id, Product product, MultipartFile imageFile) throws IOException {
        product.setImageDate(imageFile.getBytes());
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        return productRepo.save(product);
    }

    public void deleteProduct(Long id) {
         productRepo.deleteById(id);
    }

    public List<Product> searchProducts(String keyword) {
       return  productRepo.searchProducts(keyword);
    }
}
