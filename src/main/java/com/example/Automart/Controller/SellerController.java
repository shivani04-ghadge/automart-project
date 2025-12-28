package com.example.Automart.Controller;

import com.example.Automart.model.Car;
import com.example.Automart.model.Seller;
import com.example.Automart.repository.CarRepository;
import com.example.Automart.repository.SellerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/seller")
public class SellerController {

    @Autowired
    private CarRepository carRepository;

    @Autowired
    private SellerRepository sellerRepository;

    @Autowired
    private SellController sellController;

    // Dashboard
    @GetMapping("/dashboard")
    public String sellerDashboard(Model model) {
        Seller loggedSeller = sellController.getLoggedSeller();
        if (loggedSeller == null) return "redirect:/login";

        List<Car> sellerCars = carRepository.findAll().stream()
                .filter(c -> loggedSeller.getEmail().equals(c.getSellerEmail()))
                .collect(Collectors.toList());

        model.addAttribute("seller", loggedSeller);
        model.addAttribute("sellerCars", sellerCars);
        return "dashboard";
    }

    // Add Car Page
    @GetMapping("/add-car")
    public String addCarPage() {
        if (sellController.getLoggedSeller() == null) return "redirect:/login";
        return "add-car";
    }

    @PostMapping("/addcar")
    public String addCar(@RequestParam String brand,
                         @RequestParam String name,
                         @RequestParam String model,
                         @RequestParam String fuel,
                         @RequestParam double price) {

        Seller loggedSeller = sellController.getLoggedSeller();
        if (loggedSeller == null) return "redirect:/login";

        Car car = new Car();
        car.setBrand(brand);
        car.setName(name);
        car.setYear(Integer.parseInt(model));
        car.setFuel(fuel);
        car.setPrice(price);
        car.setKilometers(0);
        car.setCity("N/A");

        car.setStatus("PENDING");
        car.setListingDate(LocalDate.now());
        car.setSellerEmail(loggedSeller.getEmail());

        carRepository.save(car);
        return "redirect:/seller/dashboard?carAdded=true";
    }
}
