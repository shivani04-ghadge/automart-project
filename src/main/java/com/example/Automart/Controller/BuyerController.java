package com.example.Automart.Controller;

import com.example.Automart.model.BuyerInfo;
import com.example.Automart.model.Car;
import com.example.Automart.repository.BuyerInfoRepository;
import com.example.Automart.repository.CarRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
public class BuyerController {

    @Autowired
    private BuyerInfoRepository buyerInfoRepository;

    @Autowired
    private CarRepository carRepository;

    // 🚀 Save Buyer Info
    @PostMapping("/car/submit-buyer-info")
    public String submitBuyerInfo(
            @RequestParam Long carId,
            @RequestParam String fullName,
            @RequestParam String address,
            @RequestParam String mobile,
            Model model
    ) {
        // Save Buyer Info
        BuyerInfo buyer = new BuyerInfo();
        buyer.setCarId(carId);
        buyer.setFullName(fullName);
        buyer.setAddress(address);
        buyer.setMobile(mobile);

        // NEW FIELDS
        buyer.setRequestDate(LocalDateTime.now());
        buyer.setStatus("PENDING");

        buyerInfoRepository.save(buyer);

        // Load car details again + Show Payment Button
        Car car = carRepository.findById(carId).orElse(null);
        model.addAttribute("car", car);
        model.addAttribute("showPaymentButton", true);

        return "car-detail";
    }
}
