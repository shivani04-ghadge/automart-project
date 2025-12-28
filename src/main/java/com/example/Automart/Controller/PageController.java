package com.example.Automart.Controller;

import com.example.Automart.model.Car;
import com.example.Automart.model.Seller;
import com.example.Automart.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
public class PageController {

    @Autowired
    private CarRepository carRepository;

    private final SellController sellController;

    public PageController(SellController sellController) {
        this.sellController = sellController;
    }

    // 🏠 Home Page
    @GetMapping("/")
    public String homePage(Model model) {
        model.addAttribute("loggedSeller", sellController.getLoggedSeller());

        List<Car> allCars = carRepository.findAll();
        List<Car> homePageCars = allCars.stream()
                .filter(c -> "APPROVED".equals(c.getStatus()))
                .limit(6)
                .collect(Collectors.toList());

        model.addAttribute("cars", homePageCars);
        return "index";
    }

    // 🚗 Buy Car Page
    @GetMapping("/buycar")
    public String buyCarPage(Model model) {
        List<Car> allCars = carRepository.findAll();
        List<Car> approvedCars = allCars.stream()
                .filter(c -> "APPROVED".equals(c.getStatus()))
                .collect(Collectors.toList());

        model.addAttribute("cars", approvedCars);
        model.addAttribute("loggedSeller", sellController.getLoggedSeller());
        return "buycar";
    }

    // ℹ️ About & Contact Pages
    @GetMapping("/about")
    public String aboutPage() {
        return "about";
    }

    @GetMapping("/contact")
    public String contactPage() {
        return "contact";
    }

    // 🟢 Car Detail Page (View + Buyer Info)
    @GetMapping("/car/{id}")
    public String carDetailPage(@PathVariable Long id, Model model) {
        Optional<Car> carOptional = carRepository.findById(id);

        if (carOptional.isPresent()) {
            Car car = carOptional.get();
            if ("APPROVED".equals(car.getStatus())) {
                model.addAttribute("car", car);
                model.addAttribute("loggedSeller", sellController.getLoggedSeller());
                model.addAttribute("showPaymentButton", false);
                return "car-detail";
            }
        }
        return "redirect:/buycar?error=carNotFound";
    }



    @GetMapping("/payment/processing")
    public String paymentProcessing(@RequestParam Long carId, Model model) {
        model.addAttribute("carId", carId);
        return "payment-success";
    }
}
