package com.example.passify;

import com.example.passify.COUNTRY.model.dto.CountryRequest;
import com.example.passify.COUNTRY.model.entity.Continent;
import com.example.passify.COUNTRY.model.entity.Currency;
import com.example.passify.COUNTRY.model.entity.Language;
import com.example.passify.COUNTRY.service.CountryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PassifyApplication implements CommandLineRunner {
    @Autowired
    private CountryService countryService;

    public static void main(String[] args) {
        SpringApplication.run(PassifyApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        countryService.createCountry(new CountryRequest(
                "Austria",
                "AT",
                "Vienna",
                Continent.EUROPE,
                Currency.EUR,
                Language.GERMAN,
                "https://flagcdn.com/at.svg",
                9_219_113L)
        );

        countryService.createCountry(new CountryRequest(
                "Japan",
                "JP",
                "Tokyo",
                Continent.ASIA,
                Currency.JPY,
                Language.JAPANESE,
                "https://flagcdn.com/jp.svg",
                125_700_000L)
        );

        countryService.createCountry(new CountryRequest(
                "Brazil",
                "BR",
                "Brasília",
                Continent.SOUTH_AMERICA,
                Currency.BRL,
                Language.PORTUGUESE,
                "https://flagcdn.com/br.svg",
                214_300_000L)
        );

        System.out.println("Database seeded with initial countries!");
    }
}