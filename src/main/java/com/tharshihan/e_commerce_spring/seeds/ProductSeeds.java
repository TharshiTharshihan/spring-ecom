//package com.tharshihan.e_commerce_spring.seeds;
//
//import com.tharshihan.e_commerce_spring.model.Product;
//import com.tharshihan.e_commerce_spring.repo.ProductRepo;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//import java.util.List;
//
//@Component
//public class ProductSeeds  implements CommandLineRunner {
//    @Autowired
//    private ProductRepo productRepository;
//
//    @Override
//    public void run(String... args) throws Exception {
//        if (productRepository.count() == 0) {
//            List<Product> demoProducts = List.of(
//                    new Product(null, "Apple iPhone 15", 799.0, "SmartPhone with A16 Chip", "Phones", 4.8, "Amazon", 5),
//                    new Product(null, "Samsung Galaxy S23", 749.0, "Flagship Android with Snapdragon 8 Gen 2", "Phones", 4.7, "Flipkart", 8),
//                    new Product(null, "Google Pixel 7", 649.0, "Clean Android experience with Tensor chip", "Phones", 4.5, "Flipkart", 7)
//            );
//            productRepository.saveAll(demoProducts);
//            System.out.println("✅ Seeded demo products.");
//        } else {
//            System.out.println("✔️ Products already exist. Skipping seed.");
//        }
//
//    }
//
//}
