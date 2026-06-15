package com.tharshihan.e_commerce_spring.controller;

import com.tharshihan.e_commerce_spring.model.Product;
import com.tharshihan.e_commerce_spring.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")

public class ProductController {
@Autowired
    private ProductService  productService;

    // add Product
    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile){

        try {
            Product addedProduct = productService.addProduct(product,imageFile);
            return new ResponseEntity<>(addedProduct,HttpStatus.CREATED);
        }
        catch (Exception e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
        
    }
    // get All Product
    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts(){
        List<Product> products = productService.getAllProduct();
        return ResponseEntity.ok(products);
    }

    // get single Product
    @GetMapping("/product/{id}")
    public ResponseEntity<Product>  getProductById(@PathVariable Long id) {

        Product product = productService.getProductById(id);

        if (product != null) {
            return new ResponseEntity<>(product, HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        }
    }

    // get image for Product

    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getImageByProductId(
            @PathVariable Long productId){

        Product product= productService.getProductById(productId);
        if (product == null || product.getImageDate() == null) {
            return ResponseEntity.notFound().build();
        }

        byte[] imageFile = product.getImageDate();

        return ResponseEntity.ok()
                .contentType(MediaType.valueOf(product.getImageType()))
                .body(imageFile);



    }


    // update Product

    @PutMapping("/product/{id}")
    public ResponseEntity<String>updateProduct(@PathVariable Long id,
                                               @RequestPart Product product ,
                                               @RequestPart MultipartFile imageFile){

        Product updatedProduct = null;
        try {
            updatedProduct = productService.updateProduct(id,product,imageFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        if(updatedProduct!= null){
            return new ResponseEntity<>("Updated", HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>("Failed to update", HttpStatus.BAD_REQUEST);
        }

    }



    // delete
    @DeleteMapping("/product/{id}")
    public ResponseEntity<String>deleteProduct(@PathVariable Long id){
        Product product = productService.getProductById(id);

        if(product != null){
            productService.deleteProduct(id);
            return new ResponseEntity<>("deleted",HttpStatus.OK);
        }
        else
            return new ResponseEntity<>("failed to delete", HttpStatus.BAD_REQUEST);

    }

    //search
    @GetMapping("/products/search")
    public ResponseEntity<List<Product>>searchProducts(@RequestParam String keyword){
        List<Product> products = productService.searchProducts(keyword);

        return new ResponseEntity<>(products,HttpStatus.OK);
    }

}
