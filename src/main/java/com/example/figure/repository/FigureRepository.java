package com.example.figure.repository;

import com.example.figure.entity.Figure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FigureRepository extends JpaRepository<Figure, Long> {
    
    List<Figure> findByNameContainingIgnoreCase(String name);
    
    List<Figure> findBySeriesContainingIgnoreCase(String series);
    
    List<Figure> findByManufacturerContainingIgnoreCase(String manufacturer);
    
    List<Figure> findByTypeContainingIgnoreCase(String type);
    
    List<Figure> findByPriceBetween(double minPrice, double maxPrice);
    
    @Query("SELECT DISTINCT f.series FROM Figure f WHERE f.series IS NOT NULL")
    List<String> findAllSeries();
    
    @Query("SELECT DISTINCT f.manufacturer FROM Figure f WHERE f.manufacturer IS NOT NULL")
    List<String> findAllManufacturers();
    
    @Query("SELECT DISTINCT f.type FROM Figure f WHERE f.type IS NOT NULL")
    List<String> findAllTypes();
    
    List<Figure> findByOrderByCreatedAtDesc();
    
    List<Figure> findByOrderByPriceAsc();
    
    List<Figure> findByOrderByPriceDesc();
}