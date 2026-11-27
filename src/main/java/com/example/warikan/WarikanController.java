package com.example.warikan;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WarikanController {
    private final WarikanService service;

    public WarikanController(WarikanService service){
        this.service = service;
    }

    @GetMapping("/")
    public String index(Model model){
        model.addAttribute("members", service.getMembers());
        model.addAttribute("payments", service.getPayments());
        model.addAttribute("total", service.getTotal());
        model.addAttribute("share", service.getShare());
        model.addAttribute("transfer", service.settle());
        return "index";
    }

    @PostMapping("/members")
    public String addMember(@RequestParam String name){
        service.addMember(name);
        return "redirect:/";
    }

    @PostMapping("/payments")
    public String addPayment(@RequestParam String payer, @RequestParam String item, @RequestParam int amount){
        service.addPayment(payer, item, amount);
        return ("redirect:/");
    }

    @PostMapping("/reset")
    public String reset(){
        service.reset();
        return ("redirect:/");
    }
}
