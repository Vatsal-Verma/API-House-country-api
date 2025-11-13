package com.country_api.country_api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("api")
@CrossOrigin("*")
public class CountryController {
    
    @Autowired
    private CountryService cs; 

    @GetMapping("/getAllCountry")
    public List<Country> getAllCountries() {
        return cs.getAllCountries();
    }

    @GetMapping("/getRandomCountry")
    public Country getRandomCountry() {
        return cs.getRandomCountry();
    }
    
    @GetMapping("/getCountryByName/{country}")
    public Country getCountryByName(@PathVariable String country) {
        return cs.getCountryByName(country);
    }

}
