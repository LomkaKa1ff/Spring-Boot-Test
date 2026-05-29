package org.example.test29052026;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/")
public class Controller {

    Data data = new Data();

    // 1. Vytvořte REST API endpoint, který vrátí všechny záznamy z CSV souboru pro zadaný rok,
    // kde je počet obyvatel větší nebo roven zadané minimální hodnotě.

    // GET /api/gapminder/population?year=2007&min=50000000&continent=Asia
    @GetMapping("/api/gapminder/population")
    public ArrayList<Country> getCountriesByYear(
            @RequestParam int year,
            @RequestParam long min,
            @RequestParam(required = false) String continent
    ) {

        ArrayList<Country> countries = data.getCountries();

        ArrayList<Country> result = countries.stream()
                .filter(country -> country.getYear() == year)
                .filter(country -> country.getPopulation() >= min)
                .collect(Collectors.toCollection(ArrayList::new));

        if (continent != null) {
            result = result.stream()
                    .filter(country -> country.getContinent().equalsIgnoreCase(continent))
                    .collect(Collectors.toCollection(ArrayList::new));
        }

        return result;
    }

    // 2. Vytvořte endpoint, který pro zadaný rok vrátí souhrnné statistiky pro každý kontinent.

    // GET /api/gapminder/continents/stats?year=2007
    @GetMapping("/api/gapminder/continents/stats?year={year}")
    public Statistics getStatistics(@PathVariable String continent, @RequestParam int year){
        ArrayList<Country> countries = data.getCountries();

        ArrayList<Country> result =
                countries.stream()
                        .filter(country -> country.getYear() == year)
                        .collect(Collectors.toCollection(ArrayList::new));

        double totalPopulation = result.stream()
                .mapToDouble(Country::getPopulation)
                .sum();

        double averageLifeExp = result.stream()
                .mapToDouble(Country::getLifeExp)
                .sum() / result.size();

        double averageGpdPerCap = result.stream()
                .mapToDouble(Country::getGpdPerCap)
                .sum() / result.size();

        String highestLifeExpCount = "";
        String lowestLifeExpCount = "";
        double highest = 0.0;
        double lowest = Double.MAX_VALUE;
        for(Country country : result){
            if(country.getLifeExp() > highest){
                highestLifeExpCount = country.getCountry();
                highest = country.getLifeExp();
            }

            if(country.getLifeExp() < lowest){
                lowestLifeExpCount = country.getCountry();
                lowest = country.getLifeExp();
            }
        }

        return new Statistics(
                continent,
                year,
                result.size(),
                totalPopulation,
                averageLifeExp,
                averageGpdPerCap,
                highestLifeExpCount,
                lowestLifeExpCount
        );
    }
}