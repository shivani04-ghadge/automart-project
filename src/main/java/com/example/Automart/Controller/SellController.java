package com.example.Automart.Controller;

import com.example.Automart.model.Seller;
import com.example.Automart.repository.SellerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class SellController {

    @Autowired
    private SellerRepository sellerRepository;

    private Seller loggedSeller = null;
    private boolean isAdminLogged = false;

    private final String ADMIN_EMAIL = "admin@automart.com";
    private final String ADMIN_PASSWORD = "admin";

    // --- Getters for shared access ---
    public Seller getLoggedSeller() {
        return loggedSeller;
    }

    public boolean isAdminLoggedIn() {
        return isAdminLogged;
    }

    // --- SELL CAR ENTRY POINT ---
    @GetMapping("/sellcar")
    public String sellCarPage() {
        if (loggedSeller == null && !isAdminLogged) {
            return "redirect:/login";
        }
        if (loggedSeller != null) {
            return "redirect:/seller/dashboard";
        }
        return "redirect:/";
    }

    // --- Authentication ---
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String email, @RequestParam String password) {
        if (email.equals(ADMIN_EMAIL) && password.equals(ADMIN_PASSWORD)) {
            isAdminLogged = true;
            loggedSeller = null;
            return "redirect:/admin/dashboard";
        }

        Seller s = sellerRepository.findByEmail(email);
        if (s != null && s.getPassword().equals(password)) {
            loggedSeller = s;
            isAdminLogged = false;
            return "redirect:/seller/dashboard";
        }

        return "redirect:/login?error=true";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String doRegister(@RequestParam String name,
                             @RequestParam String email,
                             @RequestParam String password) {
        Seller newSeller = new Seller();
        newSeller.setName(name);
        newSeller.setEmail(email);
        newSeller.setPassword(password);

        sellerRepository.save(newSeller);
        return "redirect:/login?registered=true";
    }

    @GetMapping("/logout")
    public String logout() {
        loggedSeller = null;
        isAdminLogged = false;
        return "redirect:/";
    }
}
