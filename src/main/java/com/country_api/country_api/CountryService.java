package com.country_api.country_api;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.logging.Logger;

@Service
public class CountryService {

    private static final Logger LOGGER = Logger.getLogger(CountryService.class.getName());
    private final ObjectMapper mapper = new ObjectMapper();
    private final Random random = new Random();
    private List<Country> countries = Collections.emptyList();

    @PostConstruct
    public void init() {
        try {
            countries = mapper.readValue(
                    new ClassPathResource("country.json").getInputStream(),
                    new TypeReference<List<Country>>() {}
            );
            LOGGER.info("Successfully loaded countries from JSON file.");
        } catch (IOException e) {
            LOGGER.severe("Failed to load country.json: " + e.getMessage());
        }
    }
    public List<Country> getAllCountries() {
        if (countries.isEmpty()) {
            LOGGER.warning("Country list is empty, possibly due to earlier loading failure.");
        }
        return countries;
    }

    public Country getRandomCountry() {
        if (countries.isEmpty()) {
            LOGGER.warning("Country list is empty, returning null.");
            return null;
        }
        return countries.get(random.nextInt(countries.size()));
    }

    public Country getCountryByName(String name) {
        if (countries.isEmpty()) {
            LOGGER.warning("Country list is empty.");
            return null;
        }
        return countries.stream()
                .filter(c -> c.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }
}
