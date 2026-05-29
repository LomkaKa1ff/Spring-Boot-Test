# Opravný test – REST API nad Gapminder CSV

CSV soubor `gapminderDataFiveYear.csv` obsahuje data o zemích světa v pětiletých intervalech. Každý řádek představuje jednu zemi v jednom konkrétním roce.

## Struktura CSV souboru

Soubor obsahuje tyto sloupce:

```text
country,year,pop,continent,lifeExp,gdpPercap
```

Význam sloupců:

| Sloupec | Význam |
|---|---|
| `country` | název země |
| `year` | rok záznamu |
| `pop` | počet obyvatel |
| `continent` | kontinent |
| `lifeExp` | očekávaná délka života |
| `gdpPercap` | HDP na obyvatele |

Data jsou dostupná pro roky od **1952** do **2007** vždy po pěti letech.

---

# Úkol 1 – Země s populací nad zadanou hranicí

## Zadání

Vytvořte REST API endpoint, který vrátí všechny záznamy z CSV souboru pro zadaný rok, kde je počet obyvatel větší nebo roven zadané minimální hodnotě.

## Endpoint

```http
GET /api/gapminder/population?year={year}&min={minPopulation}&continent={continent}
```

## Příklad volání

```http
GET /api/gapminder/population?year=2007&min=50000000&continent=Asia
```

API vrátí všechny země z roku `2007`, které mají populaci větší nebo rovnu hodnotě `50000000`.

Query parametr `continent` je volitelný. Pokud je zadán, výsledek se omezí pouze na daný kontinent.

## Příklad odpovědi

```json
[
  {
    "country": "Bangladesh",
    "year": 2007,
    "pop": 150448339,
    "continent": "Asia",
    "lifeExp": 64.062,
    "gdpPercap": 1391.253792
  },
  {
    "country": "China",
    "year": 2007,
    "pop": 1318683096,
    "continent": "Asia",
    "lifeExp": 72.961,
    "gdpPercap": 4959.114854
  }
]
```

## Požadavky

Aplikace musí:

- filtrovat data podle roku,
- filtrovat data podle minimální populace,
- volitelně filtrovat data podle kontinentu,
- vrátit seznam odpovídajících záznamů jako JSON.

---

# Úkol 2 – Porovnání kontinentů v určitém roce

## Zadání

Vytvořte endpoint, který pro zadaný rok vrátí souhrnné statistiky pro každý kontinent.

## Endpoint

```http
GET /api/gapminder/continents/stats?year={year}
```

## Příklad volání

```http
GET /api/gapminder/continents/stats?year=2007
```

API najde všechny záznamy pro daný rok, rozdělí je podle kontinentu a pro každý kontinent spočítá statistiky.

## Výstup musí pro každý kontinent obsahovat

- název kontinentu,
- rok,
- počet zemí,
- celkovou populaci,
- průměrnou délku života,
- průměrné HDP na obyvatele,
- zemi s nejvyšším HDP na obyvatele,
- zemi s nejnižším HDP na obyvatele.

## Příklad odpovědi

```json
[
  {
    "continent": "Europe",
    "year": 2007,
    "countryCount": 30,
    "totalPopulation": 586098529,
    "averageLifeExp": 77.6486,
    "averageGdpPercap": 25054.4816,
    "highestGdpCountry": "Norway",
    "lowestGdpCountry": "Bosnia and Herzegovina"
  },
  {
    "continent": "Asia",
    "year": 2007,
    "countryCount": 33,
    "totalPopulation": 3811953827,
    "averageLifeExp": 70.7285,
    "averageGdpPercap": 12473.0269,
    "highestGdpCountry": "Kuwait",
    "lowestGdpCountry": "Myanmar"
  }
]
```

## Požadavky

Aplikace musí:

- filtrovat data podle roku,
- seskupit data podle kontinentu,
- pro každý kontinent spočítat počet zemí,
- pro každý kontinent spočítat celkovou populaci,
- pro každý kontinent spočítat průměrnou délku života,
- pro každý kontinent spočítat průměrné HDP na obyvatele,
- pro každý kontinent najít zemi s nejvyšším `gdpPercap`,
- pro každý kontinent najít zemi s nejnižším `gdpPercap`,
- vrátit seznam souhrnných objektů jako JSON.

---

# Úkol 3 – Vývoj populace země mezi dvěma roky

## Zadání

Vytvořte endpoint, který pro vybranou zemi porovná populaci mezi dvěma roky.

## Endpoint

```http
GET /api/gapminder/countries/{country}/population-change?from={fromYear}&to={toYear}
```

## Příklad volání

```http
GET /api/gapminder/countries/India/population-change?from=1952&to=2007
```

API najde záznam vybrané země v počátečním i koncovém roce a spočítá změnu populace.

## Výstup musí obsahovat

- název země,
- kontinent,
- počáteční rok,
- koncový rok,
- populaci v počátečním roce,
- populaci v koncovém roce,
- absolutní změnu populace,
- procentuální změnu populace.

## Příklad odpovědi

```json
{
  "country": "India",
  "continent": "Asia",
  "fromYear": 1952,
  "toYear": 2007,
  "populationFrom": 372000000,
  "populationTo": 1110396331,
  "populationChange": 738396331,
  "populationChangePercent": 198.4936
}
```

## Výpočet procentuální změny

```text
procentuální změna = (populationTo - populationFrom) / populationFrom * 100
```

## Požadavky

Aplikace musí:

- najít záznam vybrané země v počátečním roce,
- najít záznam stejné země v koncovém roce,
- spočítat absolutní změnu populace,
- spočítat procentuální změnu populace,
- vrátit jeden souhrnný objekt jako JSON.
