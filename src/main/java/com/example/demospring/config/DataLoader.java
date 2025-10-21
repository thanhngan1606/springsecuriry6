package com.example.demospring.config;

import com.example.demospring.entity.Product;
import com.example.demospring.entity.Role;
import com.example.demospring.entity.User;
import com.example.demospring.repository.ProductRepository;
import com.example.demospring.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

// @Component
@RequiredArgsConstructor
@Slf4j
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        log.info("========================================");
        log.info("   AUTO RESET & CREATE SAMPLE USERS");
        log.info("========================================");

        long existingCount = userRepository.count();
        if (existingCount > 0) {
            log.warn("Found {} existing users. Deleting all to create fresh data...", existingCount);
            userRepository.deleteAll();
            log.info("✓ Deleted all existing users");
        }

        User admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin123"))
                .email("admin@example.com")
                .role(Role.ADMIN)
                .build();
        userRepository.save(admin);
        log.info("✓ Created ADMIN user: admin / admin123");

        User staff = User.builder()
                .username("staff")
                .password(passwordEncoder.encode("staff123"))
                .email("staff@example.com")
                .role(Role.STAFF)
                .build();
        userRepository.save(staff);
        log.info("✓ Created STAFF user: staff / staff123");

        User user = User.builder()
                .username("user")
                .password(passwordEncoder.encode("user123"))
                .email("user@example.com")
                .role(Role.USER)
                .build();
        userRepository.save(user);
        log.info("✓ Created USER user: user / user123");

        log.info("========================================");
        log.info("   SAMPLE USERS CREATED SUCCESSFULLY!");
        log.info("========================================");
        
        long existingProductCount = productRepository.count();
        if (existingProductCount > 0) {
            log.info("Found {} existing products. Deleting all to create fresh data...", existingProductCount);
            productRepository.deleteAll();
            log.info("✓ Deleted all existing products");
        }
        
        log.info("Creating sample products...");
        
        Product product1 = Product.builder()
                .name("Laptop Dell XPS 13")
                .description("Laptop cao cấp với màn hình 13 inch, CPU Intel Core i7")
                .price(25000000.0)
                .quantity(10)
                .category("Điện tử")
                .imageUrl("https://images.unsplash.com/photo-1593642632823-8f785ba67e45?w=400")
                .build();
        productRepository.save(product1);
        
        Product product2 = Product.builder()
                .name("Sách lập trình Java")
                .description("Tự học Java từ cơ bản đến nâng cao")
                .price(150000.0)
                .quantity(30)
                .category("Sách")
                .imageUrl("https://images.unsplash.com/photo-1532012197267-da84d127e765?w=400")
                .build();
        productRepository.save(product2);
        
        Product product3 = Product.builder()
                .name("Cà phê hạt Arabica")
                .description("Cà phê nguyên chất 100%, rang mộc")
                .price(350000.0)
                .quantity(100)
                .category("Thực phẩm")
                .imageUrl("https://images.unsplash.com/photo-1559056199-641a0ac8b55e?w=400")
                .build();
        productRepository.save(product3);
        
        log.info("✓ Created {} sample products", productRepository.count());
        
        log.info("========================================");
        log.info("You can now login at: http://localhost:8088");
        log.info("Test accounts:");
        log.info("  - admin / admin123 (ADMIN)");
        log.info("  - staff / staff123 (STAFF)");
        log.info("  - user / user123 (USER)");
        log.info("========================================");
    }
}

