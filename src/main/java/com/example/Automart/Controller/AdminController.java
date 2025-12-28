package com.example.Automart.Controller;

import com.example.Automart.model.BuyerInfo;
import com.example.Automart.model.Car;
import com.example.Automart.model.Seller;
import com.example.Automart.repository.BuyerInfoRepository;
import com.example.Automart.repository.CarRepository;
import com.example.Automart.repository.SellerRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private CarRepository carRepository;

    @Autowired
    private SellerRepository sellerRepository;

    @Autowired
    private BuyerInfoRepository buyerInfoRepository;

    @Autowired
    private SellController sellController;

    // ============================================
    // 🔵 Admin Dashboard (your existing code)
    // ============================================
    @GetMapping("/dashboard")
    public String adminDashboard(Model model) {
        if (!sellController.isAdminLoggedIn()) return "redirect:/login";

        List<Car> pendingCars = carRepository.findAll().stream()
                .filter(c -> "PENDING".equalsIgnoreCase(c.getStatus()))
                .collect(Collectors.toList());

        model.addAttribute("pendingCars", pendingCars);
        return "admin";
    }

    @PostMapping("/approve/{id}")
    public String approveCar(@PathVariable Long id) {
        if (!sellController.isAdminLoggedIn()) return "redirect:/login";

        Optional<Car> car = carRepository.findById(id);
        car.ifPresent(c -> {
            c.setStatus("APPROVED");
            carRepository.save(c);
        });

        return "redirect:/admin/dashboard?approved=true";
    }

    @PostMapping("/reject/{id}")
    public String rejectCar(@PathVariable Long id) {
        if (!sellController.isAdminLoggedIn()) return "redirect:/login";

        Optional<Car> car = carRepository.findById(id);
        car.ifPresent(c -> {
            c.setStatus("REJECTED");
            carRepository.save(c);
        });

        return "redirect:/admin/dashboard?rejected=true";
    }

    // ============================================
    // 🔵 NEW → Admin Report Page
    // ============================================
    @GetMapping("/report")
    public String adminReport(Model model) {
        if (!sellController.isAdminLoggedIn()) return "redirect:/login";

        // Summary Counts
        long totalCars = carRepository.count();
        long approvedCars = carRepository.findAll().stream()
                .filter(c -> "APPROVED".equalsIgnoreCase(c.getStatus()))
                .count();
        long pendingCars = carRepository.findAll().stream()
                .filter(c -> "PENDING".equalsIgnoreCase(c.getStatus()))
                .count();
        long totalSellers = sellerRepository.count();
        long totalBuyRequests = buyerInfoRepository.count();

        // Full Data Tables
        List<Car> allCars = carRepository.findAll();
        List<Seller> allSellers = sellerRepository.findAll();
        List<BuyerInfo> allBuyRequests = buyerInfoRepository.findAll();

        // Add to Model
        model.addAttribute("totalCars", totalCars);
        model.addAttribute("approvedCars", approvedCars);
        model.addAttribute("pendingCars", pendingCars);
        model.addAttribute("totalSellers", totalSellers);
        model.addAttribute("totalBuyRequests", totalBuyRequests);

        model.addAttribute("cars", allCars);
        model.addAttribute("sellers", allSellers);
        model.addAttribute("requests", allBuyRequests);

        return "admin-report";
    }
}
