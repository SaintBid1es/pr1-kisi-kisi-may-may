package com.example.demo;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@org.springframework.stereotype.Service
public class Service {


    private final Map<String, Double> exchangeRates = Map.of(
            "USD", 1.0,
            "EUR", 0.85,
            "RUB", 75.0,
            "JPY", 110.0,
            "GBP", 0.75,
            "CNY", 6.5
    );

    public List<String> getAvailableCurrencies() {
        return Arrays.asList("USD", "EUR", "RUB", "JPY", "GBP", "CNY");
    }

    public double convert(double amount, String fromCurrency, String toCurrency) {
        if (fromCurrency.equals(toCurrency)) {
            return amount;
        }


        double amountInUSD = amount / exchangeRates.get(fromCurrency);
        return amountInUSD * exchangeRates.get(toCurrency);
    }

    public Map<String, Double> getExchangeRates() {
        return exchangeRates;
    }
}