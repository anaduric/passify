package com.example.passify;

import com.example.passify.country.model.dto.CountryResponse;
import com.example.passify.passport.model.dto.PassportRequest;
import com.example.passify.passport.service.PassportService;
import com.example.passify.trip.model.dto.TripRequest;
import com.example.passify.trip.model.dto.TripResponse;
import com.example.passify.trip.model.entity.Status;
import com.example.passify.trip.service.TripService;
import com.example.passify.trip_entry.model.dto.TripEntryRequest;
import com.example.passify.trip_entry.model.entity.Purpose;
import com.example.passify.trip_entry.service.TripEntryService;
import com.example.passify.user_profile.model.dto.UserProfileRequest;
import com.example.passify.user_profile.service.UserProfileService;
import com.example.passify.country.model.dto.CountryRequest;
import com.example.passify.country.model.entity.Continent;
import com.example.passify.country.model.entity.Currency;
import com.example.passify.country.model.entity.Language;
import com.example.passify.country.service.CountryService;
import com.example.passify.user.model.dto.UserRequest;
import com.example.passify.user.model.dto.UserResponse;
import com.example.passify.user.model.entity.Role;
import com.example.passify.user.service.UserService;
import com.example.passify.visa_requirement.model.dto.VisaRequirementRequest;
import com.example.passify.visa_requirement.model.entity.VisaType;
import com.example.passify.visa_requirement.service.VisaRequirementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
public class PassifyApplication implements CommandLineRunner {
    @Autowired
    private CountryService countryService;
    @Autowired
    private UserService userService;
    @Autowired
    private UserProfileService userProfileService;
    @Autowired
    private TripService tripService;
    @Autowired
    private TripEntryService tripEntryService;
    @Autowired
    private PassportService passportService;
    @Autowired
    private VisaRequirementService visaRequirementService;

    public static void main(String[] args) {
        SpringApplication.run(PassifyApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        CountryResponse austria = countryService.createCountry(new CountryRequest(
                "Austria",
                "AT",
                "Vienna",
                Continent.EUROPE,
                Currency.EUR,
                Language.GERMAN,
                "https://flagcdn.com/at.svg",
                9_219_113L)
        );

        CountryResponse japan = countryService.createCountry(new CountryRequest(
                "Japan",
                "JP",
                "Tokyo",
                Continent.ASIA,
                Currency.JPY,
                Language.JAPANESE,
                "https://flagcdn.com/jp.svg",
                125_700_000L)
        );

        CountryResponse brasil = countryService.createCountry(new CountryRequest(
                "Brazil",
                "BR",
                "Brasília",
                Continent.SOUTH_AMERICA,
                Currency.BRL,
                Language.PORTUGUESE,
                "https://flagcdn.com/br.svg",
                214_300_000L)
        );

        System.out.println("\nDatabase seeded with initial countries!\n");

        UserResponse max = userService.createUser(new UserRequest(
                "admin@passify.com",
                "admin123",
                "Max",
                "Mustermann",
                Role.ADMIN
        ));

        UserResponse anna = userService.createUser(new UserRequest(
                "user@passify.com",
                "user123",
                "Anna",
                "Reisender",
                Role.USER
        ));

        System.out.println("\nDatabase seeded with initial users!\n");

        userProfileService.createProfile(new UserProfileRequest(
                max.getId(),
                "Ich reise sehr gerne!",
                "https://picsum.photos/id/237/200",
                Currency.EUR,
                true
        ));

        userProfileService.createProfile(new UserProfileRequest(
                anna.getId(),
                "Hallo! Ich bin Anna!",
                "https://picsum.photos/id/222/200",
                Currency.GBP,
                true
        ));

        System.out.println("\nDatabase seeded with initial user profiles!\n");

        TripResponse trip = tripService.createTrip(new TripRequest(
                max.getId(),
                "Südostasien 2026",
                "Thailand, Vietnam und Kambodscha",
                LocalDate.of(2026, 7, 1),
                LocalDate.of(2026, 7, 30),
                Status.PLANNED,
                new BigDecimal("3000.00"),
                Currency.EUR
        ));

        tripService.createTrip(new TripRequest(
                anna.getId(),
                "Japan Herbst",
                "Tokyo und Kyoto im Herbst",
                LocalDate.of(2026, 10, 5),
                LocalDate.of(2026, 10, 20),
                Status.PLANNED,
                new BigDecimal("4500.00"),
                Currency.JPY
        ));

        System.out.println("\nDatabase seeded with initial trips!\n");

        tripEntryService.createEntry(new TripEntryRequest(
                trip.getId(),
                austria.getId(),
                LocalDate.of(2026, 7, 1),
                LocalDate.of(2026, 7, 5),
                Purpose.TOURISM,
                new BigDecimal("500.00"),
                List.of("Sehr schöne Stadt", "Wieder kommen!")
        ));

        System.out.println("\nDatabase seeded with initial trip entries!\n");

        passportService.createPassport(new PassportRequest(
                max.getId(),
                austria.getId(),
                "P12345678",
                LocalDate.of(2030, 5, 15),
                true
        ));

        passportService.createPassport(new PassportRequest(
                anna.getId(),
                japan.getId(),
                "TK9876543",
                LocalDate.of(2028, 3, 20),
                true
        ));

        System.out.println("\nDatabase seeded with initial passports!\n");

        visaRequirementService.createRequirement(new VisaRequirementRequest(
                austria.getId(),
                japan.getId(),
                VisaType.VISA_FREE,
                90,
                new BigDecimal("0.00"),
                0,
                List.of("Kein Visum nötig für bis zu 90 Tage")
        ));

        visaRequirementService.createRequirement(new VisaRequirementRequest(
                japan.getId(),
                brasil.getId(),
                VisaType.VISA_FREE,
                90,
                new BigDecimal("0.00"),
                0,
                List.of("Visafrei für japanische Staatsbürger")
        ));

        System.out.println("\nDatabase seeded with initial visa requirements!\n");
    }
}