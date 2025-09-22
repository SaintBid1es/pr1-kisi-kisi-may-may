package com.example.demo.Controller;


import com.example.demo.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private Service currencyService;

    public HomeController() {
        this.currencyService = new Service(); // плохо!
    }


    @GetMapping("/")
    public String index() {
        return "index";
    }


    @GetMapping("/calculator")
    public String calculator() {
        return "calculator";
    }


    @PostMapping("/calculate")
    public String calculate(
            @RequestParam double num1,
            @RequestParam double num2,
            @RequestParam String operation,
            Model model) {

        double result = 0;
        String operationSymbol = "";

        switch (operation) {
            case "add":
                result = num1 + num2;
                operationSymbol = "+";
                break;
            case "subtract":
                result = num1 - num2;
                operationSymbol = "-";
                break;
            case "multiply":
                result = num1 * num2;
                operationSymbol = "*";
                break;
            case "divide":
                if (num2 != 0) {
                    result = num1 / num2;
                    operationSymbol = "/";
                } else {
                    model.addAttribute("error", "Деление на ноль невозможно");
                    return "calculator";
                }
                break;
        }

        model.addAttribute("num1", num1);
        model.addAttribute("num2", num2);
        model.addAttribute("operation", operationSymbol);
        model.addAttribute("result", result);

        return "result";
    }


    @GetMapping("/converter")
    public String converter(org.springframework.ui.Model model) {
        model.addAttribute("currencies", currencyService.getAvailableCurrencies());
        return "converter";
    }


    @PostMapping("/convert")
    public String convert(
            @RequestParam String fromCurrency,
            @RequestParam String toCurrency,
            @RequestParam double amount,
            Model model) {

        double result = currencyService.convert(amount, fromCurrency, toCurrency);

        model.addAttribute("fromCurrency", fromCurrency);
        model.addAttribute("toCurrency", toCurrency);
        model.addAttribute("amount", amount);
        model.addAttribute("result", result);
        model.addAttribute("currencies", currencyService.getAvailableCurrencies());

        return "converter";
    }

}
