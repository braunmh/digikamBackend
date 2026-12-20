package org.braun.digikam.backend.weather;

/**
 * <table>
 * <thead><tr><th >Variable</th><th >Unit</th><th
 * >Description</th></tr></thead><tbody><tr><th>temperature_2m_max<br><span class="additional">temperature_2m_mean</span><br>temperature_2m_min</th><td>°C
 * (°F)</td><td>Maximum and minimum daily air temperature at 2 meters above
 * ground</td></tr><tr><th>apparent_temperature_max<br>apparent_temperature_mean<br>apparent_temperature_min</th><td>°C
 * (°F)</td><td>Maximum and minimum daily apparent
 * temperature</td></tr><tr><th>precipitation_sum</th><td>mm</td><td>Sum of
 * daily precipitation (including rain, showers and
 * snowfall)</td></tr><tr><th>rain_sum</th><td>mm</td><td>Sum of daily
 * rain</td></tr><tr><th>showers_sum</th><td>mm</td><td>Sum of daily
 * showers</td></tr><tr><th>snowfall_sum</th><td>cm</td><td>Sum of daily
 * snowfall</td></tr><tr><th>precipitation_hours</th><td>hours</td><td>The
 * number of hours with
 * rain</td></tr><tr><th>precipitation_probability_max<br>precipitation_probability_mean<br>precipitation_probability_min</th><td>%</td><td>Probability
 * of precipitation</td></tr><tr><th>weather_code</th><td>WMO code</td><td>The
 * most severe weather condition on a given
 * day</td></tr><tr><th>sunrise<br>sunset</th><td>iso8601</td><td>Sun rise and
 * set times</td></tr><tr><th>sunshine_duration</th><td>seconds</td><td>The
 * number of seconds of sunshine per day is determined by calculating direct
 * normalized irradiance exceeding 120 W/m², following the WMO definition.
 * Sunshine duration will consistently be less than daylight duration due to
 * dawn and
 * dusk.</td></tr><tr><th>daylight_duration</th><td>seconds</td><td>Number of
 * seconds of daylight per
 * day</td></tr><tr><th>wind_speed_10m_max<br>wind_gusts_10m_max</th><td>km/h
 * (mph, m/s, knots)</td><td>Maximum wind speed and gusts on a
 * day</td></tr><tr><th>wind_direction_10m_dominant</th><td>°</td><td>Dominant
 * wind
 * direction</td></tr><tr><th>shortwave_radiation_sum</th><td>MJ/m²</td><td>The
 * sum of solar radiation on a given day in
 * Megajoules</td></tr><tr><th>et0_fao_evapotranspiration</th><td>mm</td><td>Daily
 * sum of ET₀ Reference Evapotranspiration of a well watered grass
 * field</td></tr><tr><th>uv_index_max<br>uv_index_clear_sky_max</th><td>Index</td><td>Daily
 * maximum in UV Index starting from 0. <mark>uv_index_clear_sky_max</mark>
 * assumes cloud free conditions. Please follow the
 * <a class="text-link underline" href="https://www.who.int/news-room/questions-and-answers/item/radiation-the-ultraviolet-(uv)-index">official
 * WMO guidelines</a> for ultraviolet index.</td></tr></tbody></table>
 *
 * @author mbraun
 */
public enum DailyVariables implements Option {
    /**
     * unit °C (°F)<br>Maximum and minimum daily air temperature at 2 meters
     * above ground
     */
    temperature2mMax("temperature_2m_max"),
    /**
     * unit °C (°F)<br>Maximum and minimum daily air temperature at 2 meters
     * above ground
     */
    temperature2mMean("temperature_2m_mean"),
    /**
     * unit °C (°F)<br>Maximum and minimum daily air temperature at 2 meters
     * above ground
     */
    temperature2mMin("temperature_2m_min"),
    /**
     * unit °C (°F)<br>Maximum and minimum daily apparent temperature
     */
    apparentTemperatureMax("apparent_temperature_max"),
    /**
     * unit °C (°F)<br>Maximum and minimum daily apparent temperature
     */
    apparentTemperatureMean("apparent_temperature_mean"),
    /**
     * unit °C (°F)<br>Maximum and minimum daily apparent temperature
     */
    apparentTemperatureMin("apparent_temperature_min"),
    /**
     * unit mm<br>Sum of daily precipitation (including rain, showers and
     * snowfall)
     */
    precipitationSum("precipitation_sum"),
    /**
     * unit mm<br>Sum of daily rain
     */
    rainSum("rain_sum"),
    /**
     * unit mm<br>Sum of daily showers
     */
    showersSum("showers_sum"),
    /**
     * unit cm<br>Sum of daily snowfall
     */
    snowfallSum("snowfall_sum"),
    /**
     * unit hours<br>The number of hours with rain
     */
    precipitationHours("precipitation_hours"),
    /**
     * unit %<br>Probability of precipitation
     */
    precipitationProbabilityMax("precipitation_probability_max"),
    /**
     * unit %<br>Probability of precipitation
     */
    precipitationProbabilityMean("precipitation_probability_mean"),
    /**
     * unit %<br>Probability of precipitation
     */
    precipitationProbabilityMin("precipitation_probability_min"),
    /**
     * unit WMO code<br>The most severe weather condition on a given day
     */
    weatherCode("weather_code"),
    /**
     * unit iso8601<br>Sun rise and set times
     */
    sunrise("sunrise"),
    /**
     * unit iso8601<br>Sun rise and set times
     */
    sunset("sunset"),
    /**
     * unit iso8601<br>Sun rise and set times
     */
    moonrise("moonrise"),
    /**
     * unit iso8601<br>Sun rise and set times
     */
    moonset("moonset"),
    /**
     * unit seconds<br>The number of seconds of sunshine per day is determined
     * by calculating direct normalized irradiance exceeding 120 W/m², following
     * the WMO definition. Sunshine duration will consistently be less than
     * daylight duration due to dawn and dusk.
     */
    sunshineDuration("sunshine_duration"),
    /**
     * unit seconds<br>Number of seconds of daylight per day
     */
    daylightDuration("daylight_duration"),
    /**
     * unit km/h (mph, m/s, knots)<br>Maximum wind speed and gusts on a day
     */
    windSpeed10mMax("wind_speed_10m_max"),
    /**
     * unit km/h (mph, m/s, knots)<br>Maximum wind speed and gusts on a day
     */
    windGusts10mMax("wind_gusts_10m_max"),
    /**
     * unit °<br>Dominant wind direction
     */
    windDirection10mDominant("wind_direction_10m_dominant"),
    /**
     * unit MJ/m²<br>The sum of solar radiation on a given day in Megajoules
     */
    shortwaveRadiationSum("shortwave_radiation_sum"),
    /**
     * unit mm<br>Daily sum of ET₀ Reference Evapotranspiration of a well
     * watered grass field
     */
    et0FaoEvapotranspiration("et0_fao_evapotranspiration(et0_fao_evapotranspiration"),
    /**
     * unit Index<br>Daily maximum in UV Index starting from 0.
     * uv_index_clear_sky_max assumes cloud free conditions. Please follow the
     * official WMO guidelines for ultraviolet index.
     */
    uvIndexMax("uv_index_max"),
    /**
     * unit Index<br>Daily maximum in UV Index starting from 0.
     * uv_index_clear_sky_max assumes cloud free conditions. Please follow the
     * official WMO guidelines for ultraviolet index.
     */
    uvIndexClearSkyMax("uv_index_clear_sky_max");

    private final String parameterName;
    
    private DailyVariables(String parameterName) {
        this.parameterName = parameterName;
    }
    
    @Override
    public String getOptionName() {
        return parameterName;
    }
    
}
