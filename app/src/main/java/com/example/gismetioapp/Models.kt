package com.example.gismetioapp

data class City(
    val title: String,
    val baseUrl: String
)

enum class ForecastPeriod(
    val title: String,
    val suffix: String
) {
    TODAY("Сегодня", ""),
    TOMORROW("Завтра", "tomorrow/"),
    THREE_DAYS("На 3 дня", "3-days/"),
    TEN_DAYS("На 10 дней", "10-days/")
}

val cities = listOf(
    City("Москва", "https://www.gismeteo.ru/weather-moscow-4368/"),
    City("Санкт-Петербург", "https://www.gismeteo.ru/weather-sankt-peterburg-4079/"),
    City("Новосибирск", "https://www.gismeteo.ru/weather-novosibirsk-4690/"),
    City("Екатеринбург", "https://www.gismeteo.ru/weather-yekaterinburg-4517/"),
    City("Казань", "https://www.gismeteo.ru/weather-kazan-4364/"),
    City("Нижний Новгород", "https://www.gismeteo.ru/weather-nizhny-novgorod-4355/"),
    City("Челябинск", "https://www.gismeteo.ru/weather-chelyabinsk-4565/"),
    City("Самара", "https://www.gismeteo.ru/weather-samara-4618/"),
    City("Омск", "https://www.gismeteo.ru/weather-omsk-4578/"),
    City("Ростов-на-Дону", "https://www.gismeteo.ru/weather-rostov-na-donu-5110/")
)
