package com.example.passify;

import com.example.passify.airline.model.dto.AirlineRequest;
import com.example.passify.airline.service.AirlineService;
import com.example.passify.country.model.dto.CountryResponse;
import com.example.passify.passport.model.dto.PassportRequest;
import com.example.passify.passport.service.PassportService;
import com.example.passify.review.model.dto.ReviewRequest;
import com.example.passify.review.service.ReviewService;
import com.example.passify.tag.model.dto.TagRequest;
import com.example.passify.tag.model.entity.TagCategory;
import com.example.passify.tag.service.TagService;
import com.example.passify.travel_alert.model.dto.TravelAlertRequest;
import com.example.passify.travel_alert.model.entity.AlertType;
import com.example.passify.travel_alert.model.entity.Severity;
import com.example.passify.travel_alert.service.TravelAlertService;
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
import com.example.passify.visa_application.model.dto.VisaApplicationRequest;
import com.example.passify.visa_application.model.entity.ApplicationStatus;
import com.example.passify.visa_application.service.VisaApplicationService;
import com.example.passify.visa_requirement.model.dto.VisaRequirementRequest;
import com.example.passify.visa_requirement.model.entity.VisaType;
import com.example.passify.visa_requirement.service.VisaRequirementService;
import com.example.passify.wishlist.model.dto.WishlistRequest;
import com.example.passify.wishlist.model.entity.Priority;
import com.example.passify.wishlist.service.WishlistService;
import lombok.val;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
@EnableScheduling
@EnableMethodSecurity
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
    @Autowired
    private TravelAlertService travelAlertService;
    @Autowired
    private ReviewService reviewService;
    @Autowired
    private WishlistService wishlistService;
    @Autowired
    private VisaApplicationService visaApplicationService;
    @Autowired
    private AirlineService airlineService;
    @Autowired
    private TagService tagService;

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

        val passportM = passportService.createPassport(new PassportRequest(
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

        travelAlertService.createAlert(new TravelAlertRequest(
                japan.getId(),
                Severity.LOW,
                AlertType.NATURAL_DISASTER,
                "Erdbebengefahr in Tokio",
                "Leichte seismische Aktivität im Großraum Tokio. Bitte Notfallplan beachten.",
                true,
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 12, 31)
        ));

        travelAlertService.createAlert(new TravelAlertRequest(
                brasil.getId(),
                Severity.MEDIUM,
                AlertType.SAFETY,
                "Erhöhte Taschendiebstahl-Gefahr",
                "In touristischen Gebieten von Rio de Janeiro auf Wertsachen achten.",
                true,
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 6, 30)
        ));

        System.out.println("\nDatabase seeded with initial travel alerts!\n");

        reviewService.createReview(new ReviewRequest(
                max.getId(),
                japan.getId(),
                5,
                "Absolut beeindruckend!",
                "Japan ist eines der schönsten Länder die ich je besucht habe. Kultur, Essen und Menschen sind einzigartig.",
                LocalDate.of(2025, 10, 15)
        ));

        reviewService.createReview(new ReviewRequest(
                anna.getId(),
                brasil.getId(),
                4,
                "Wunderschön aber Vorsicht",
                "Brasilien hat atemberaubende Natur und tolle Menschen. In Großstädten sollte man aber auf seine Sachen aufpassen.",
                LocalDate.of(2025, 8, 20)
        ));

        System.out.println("\nDatabase seeded with initial reviews!\n");

        wishlistService.addToWishlist(new WishlistRequest(
                anna.getId(),
                brasil.getId(),
                Priority.HIGH,
                2027,
                "Karneval in Rio erleben!"
        ));

        wishlistService.addToWishlist(new WishlistRequest(
                anna.getId(),
                austria.getId(),
                Priority.MEDIUM,
                2026,
                "Wien im Winter besuchen."
        ));

        System.out.println("\nDatabase seeded with initial wishlists!\n");

        visaRequirementService.createRequirement(new VisaRequirementRequest(
                austria.getId(),
                brasil.getId(),
                VisaType.VISA_REQUIRED,
                30,
                new BigDecimal("50.00"),
                10,
                List.of("Visum muss vor Reiseantritt beantragt werden")
        ));

        visaApplicationService.createApplication(new VisaApplicationRequest(
                max.getId(),
                passportM.getId(),
                brasil.getId(),
                ApplicationStatus.PENDING,
                LocalDate.of(2026, 5, 1),
                null,
                null
        ));

        System.out.println("\nDatabase seeded with initial visa application!\n");

        airlineService.createAirline(new AirlineRequest(
                austria.getId(),
                "Austrian Airlines",
                "OS",
                true
        ));

        airlineService.createAirline(new AirlineRequest(
                japan.getId(),
                "Japan Airlines",
                "JL",
                true
        ));

        airlineService.createAirline(new AirlineRequest(
                brasil.getId(),
                "LATAM Brasil",
                "LA",
                true
        ));

        System.out.println("\nDatabase seeded with initial airlines!\n");

        val beach = tagService.createTag(new TagRequest("beach", TagCategory.ACTIVITY));
        val mountains = tagService.createTag(new TagRequest("mountains", TagCategory.ACTIVITY));
        val tropical = tagService.createTag(new TagRequest("tropical", TagCategory.CLIMATE));
        val safe = tagService.createTag(new TagRequest("safe", TagCategory.SAFETY));

        tagService.addTagToCountry(austria.getId(), mountains.getId());
        tagService.addTagToCountry(austria.getId(), safe.getId());
        tagService.addTagToCountry(japan.getId(), safe.getId());
        tagService.addTagToCountry(brasil.getId(), beach.getId());
        tagService.addTagToCountry(tropical.getId(), safe.getId());

        System.out.println("\nDatabase seeded with initial tags!\n");
    }
}