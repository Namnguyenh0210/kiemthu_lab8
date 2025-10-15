package com.poly.lab8_kiemthu;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculatorController {
    @GetMapping("/calculator")
    public String showCalculator() {
        return "calculator";
    }

    @PostMapping("/calculator")
    public String calculate(@RequestParam int a,
                            @RequestParam int b,
                            @RequestParam String operation,
                            Model model) {
        Calculator calculator = new Calculator();
        int result = 0;
        String error = null;
        try {
            switch (operation) {
                case "add": result = calculator.add(a, b); break;
                case "subtract": result = calculator.subtract(a, b); break;
                case "multiply": result = calculator.multiply(a, b); break;
                case "divide": result = calculator.divide(a, b); break;
            }
        } catch (Exception e) {
            error = e.getMessage();
        }
        model.addAttribute("a", a);
        model.addAttribute("b", b);
        model.addAttribute("operation", operation);
        model.addAttribute("result", result);
        model.addAttribute("error", error);
        return "calculator";
    }
}

