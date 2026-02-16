package com.akihabara.market.product_service;

import com.akihabara.market.product_service.model.ProductoOtaku;
import com.akihabara.market.product_service.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class CargarDatosDePrueba {

    @Bean
    CommandLineRunner init(ProductoRepository repo) {
        return args -> repo.saveAll(List.of(
                new ProductoOtaku(null, "Figura de Luffy", "Figura", new BigDecimal("18.00"), 8),
                new ProductoOtaku(null, "Manga de Naruto", "Manga", new BigDecimal("11.00"), 14),
                new ProductoOtaku(null, "Poster de One Piece", "Poster", new BigDecimal("5.00"), 27)
        ));
    }
}
