package com.example.Automart.repository;

import com.example.Automart.model.Seller;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;

@Repository
public interface SellerRepository extends JpaRepository<Seller, Long> {

    Seller findByEmail(String email);

    @Query("SELECT COUNT(s) FROM Seller s")
    long countTotalSellers();
}
