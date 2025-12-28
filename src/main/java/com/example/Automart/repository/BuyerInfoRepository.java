package com.example.Automart.repository;

import com.example.Automart.model.BuyerInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface BuyerInfoRepository extends JpaRepository<BuyerInfo, Long> {

    @Query("SELECT COUNT(b) FROM BuyerInfo b")
    long countTotalBuyRequests();
}
