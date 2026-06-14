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

        CountryResponse usa = countryService.createCountry(new CountryRequest(
                "United States",
                "US",
                "Washington D.C.",
                Continent.NORTH_AMERICA,
                Currency.USD,
                Language.ENGLISH,
                "https://flagcdn.com/us.svg",
                333_000_000L)
        );

        CountryResponse australia = countryService.createCountry(new CountryRequest(
                "Australia",
                "AU",
                "Canberra",
                Continent.OCEANIA,
                Currency.AUD,
                Language.ENGLISH,
                "https://flagcdn.com/au.svg",
                26_000_000L)
        );

        CountryResponse egypt = countryService.createCountry(new CountryRequest(
                "Egypt",
                "EG",
                "Cairo",
                Continent.AFRICA,
                Currency.EGP,
                Language.ARABIC,
                "https://flagcdn.com/eg.svg",
                109_000_000L)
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

        UserResponse john = userService.createUser(new UserRequest(
                "john.doe@passify.com",
                "securePass789",
                "John",
                "Doe",
                Role.USER
        ));

        UserResponse elena = userService.createUser(new UserRequest(
                "elena.rostova@passify.com",
                "elena2026",
                "Elena",
                "Rostova",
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

        userProfileService.createProfile(new UserProfileRequest(
                john.getId(),
                "Digital Nomad and photography enthusiast.",
                "https://picsum.photos/id/1025/200",
                Currency.USD,
                true
        ));

        userProfileService.createProfile(new UserProfileRequest(
                elena.getId(),
                "Backpacker looking for hidden gems across continents.",
                "https://picsum.photos/id/64/200",
                Currency.EUR,
                false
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

        TripResponse johnTrip = tripService.createTrip(new TripRequest(
                john.getId(),
                "US West Coast Tour",
                "Exploring California and Nevada",
                LocalDate.of(2026, 8, 10),
                LocalDate.of(2026, 8, 25),
                Status.PLANNED,
                new BigDecimal("5000.00"),
                Currency.USD
        ));

        TripResponse elenaTrip = tripService.createTrip(new TripRequest(
                elena.getId(),
                "Historic Egypt",
                "Pyramids and Nile Cruise",
                LocalDate.of(2026, 11, 1),
                LocalDate.of(2026, 11, 12),
                Status.PLANNED,
                new BigDecimal("2200.00"),
                Currency.EUR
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

        tripEntryService.createEntry(new TripEntryRequest(
                johnTrip.getId(),
                usa.getId(),
                LocalDate.of(2026, 8, 11),
                LocalDate.of(2026, 8, 18),
                Purpose.BUSINESS,
                new BigDecimal("1200.00"),
                List.of("Attend Tech Conference", "Meet local clients")
        ));

        tripEntryService.createEntry(new TripEntryRequest(
                elenaTrip.getId(),
                egypt.getId(),
                LocalDate.of(2026, 11, 2),
                LocalDate.of(2026, 11, 7),
                Purpose.TOURISM,
                new BigDecimal("850.00"),
                List.of("Giza Pyramids Visit", "Luxor Temple Tour")
        ));

        System.out.println("\nDatabase seeded with initial trip entries!\n");

        val passportM = passportService.createPassport(
                max.getId(),
                new PassportRequest(
                        max.getId(),
                        austria.getId(),
                        "P12345678",
                        LocalDate.of(2030, 5, 15),
                        true
                )
        );

        val passportAnna = passportService.createPassport(
                anna.getId(),
                new PassportRequest(
                        anna.getId(),
                        japan.getId(),
                        "TK9876543",
                        LocalDate.of(2028, 3, 20),
                        true
                )
        );

        val passportJohn = passportService.createPassport(
                john.getId(),
                new PassportRequest(
                        john.getId(),
                        usa.getId(),
                        "US7766554",
                        LocalDate.of(2032, 11, 12),
                        true
                )
        );

        val passportElena = passportService.createPassport(
                elena.getId(),
                new PassportRequest(
                        elena.getId(),
                        austria.getId(),
                        "P87654321",
                        LocalDate.of(2031, 8, 24),
                        true
                )
        );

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

        visaRequirementService.createRequirement(new VisaRequirementRequest(
                usa.getId(),
                australia.getId(),
                VisaType.ELECTRONIC_AUTHORIZATION,
                90,
                new BigDecimal("20.00"),
                2,
                List.of("ETA required before boarding your flight")
        ));

        visaRequirementService.createRequirement(new VisaRequirementRequest(
                austria.getId(),
                egypt.getId(),
                VisaType.VISA_ON_ARRIVAL,
                30,
                new BigDecimal("25.00"),
                5,
                List.of("Visa on arrival available at major airports")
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

        travelAlertService.createAlert(new TravelAlertRequest(
                usa.getId(),
                Severity.HIGH,
                AlertType.WEATHER,
                "Hurricane Season Warning",
                "Severe weather and potential storm surges along the East Coast.",
                true,
                LocalDate.of(2026, 8, 1),
                LocalDate.of(2026, 10, 31)
        ));

        travelAlertService.createAlert(new TravelAlertRequest(
                egypt.getId(),
                Severity.MEDIUM,
                AlertType.HEALTH,
                "Extreme Heat Wave",
                "Temperatures exceeding 45°C in Upper Egypt. Stay hydrated and limit outdoor activity.",
                true,
                LocalDate.of(2026, 6, 1),
                LocalDate.of(2026, 9, 1)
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

        reviewService.createReview(new ReviewRequest(
                john.getId(),
                australia.getId(),
                5,
                "Great Barrier Reef Experience",
                "Scuba diving in Cairns was spectacular. Wildlife is unmatched, highly recommend a coastal road trip.",
                LocalDate.of(2026, 2, 10)
        ));

        reviewService.createReview(new ReviewRequest(
                elena.getId(),
                austria.getId(),
                5,
                "Stunning landscapes and culture",
                "The Alps are breathtaking and Vienna feels like a living museum. Very clean and safe environment.",
                LocalDate.of(2026, 4, 5)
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

        wishlistService.addToWishlist(new WishlistRequest(
                john.getId(),
                japan.getId(),
                Priority.HIGH,
                2027,
                "Photograph cherry blossoms in Kyoto."
        ));

        wishlistService.addToWishlist(new WishlistRequest(
                elena.getId(),
                australia.getId(),
                Priority.LOW,
                2028,
                "Explore the Outback and Uluru."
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

        visaRequirementService.createRequirement(new VisaRequirementRequest(
                austria.getId(),
                usa.getId(),
                VisaType.ELECTRONIC_AUTHORIZATION,
                90,
                new BigDecimal("21.00"),
                3,
                List.of("ESTA authorization needed online")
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

        visaApplicationService.createApplication(new VisaApplicationRequest(
                elena.getId(),
                passportElena.getId(),
                usa.getId(),
                ApplicationStatus.APPROVED,
                LocalDate.of(2026, 6, 1),
                LocalDate.of(2026, 6, 4),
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

        airlineService.createAirline(new AirlineRequest(
                usa.getId(),
                "Delta Air Lines",
                "DL",
                true
        ));

        airlineService.createAirline(new AirlineRequest(
                australia.getId(),
                "Qantas",
                "QF",
                true
        ));

        System.out.println("\nDatabase seeded with initial airlines!\n");

        val beach = tagService.createTag(new TagRequest("beach", TagCategory.ACTIVITY));
        val mountains = tagService.createTag(new TagRequest("mountains", TagCategory.ACTIVITY));
        val tropical = tagService.createTag(new TagRequest("tropical", TagCategory.CLIMATE));
        val safe = tagService.createTag(new TagRequest("safe", TagCategory.SAFETY));
        val historical = tagService.createTag(new TagRequest("historical", TagCategory.CULTURE));
        val wildlife = tagService.createTag(new TagRequest("wildlife", TagCategory.NATURE));

        tagService.addTagToCountry(austria.getId(), mountains.getId());
        tagService.addTagToCountry(austria.getId(), safe.getId());
        tagService.addTagToCountry(japan.getId(), safe.getId());
        tagService.addTagToCountry(brasil.getId(), beach.getId());
        tagService.addTagToCountry(tropical.getId(), safe.getId());
        tagService.addTagToCountry(egypt.getId(), historical.getId());
        tagService.addTagToCountry(australia.getId(), wildlife.getId());
        tagService.addTagToCountry(australia.getId(), beach.getId());
        tagService.addTagToCountry(usa.getId(), historical.getId());

        System.out.println("\nDatabase seeded with initial tags!\n");
    }
}