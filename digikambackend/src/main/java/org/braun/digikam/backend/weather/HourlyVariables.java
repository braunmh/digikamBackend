package org.braun.digikam.backend.weather;

/**
 *
 * @author mbraun
 */
public enum HourlyVariables implements Option {

    /**
     * Air temperature at 2 meters above ground
     */
    temperature2m("temperature_2m", "°C (°F)", "Air temperature at 2 meters above ground"),
    /**
     * Relative humidity at 2 meters above ground
     */
    relativeHumidity2m("relative_humidity_2m", "%", "Relative humidity at 2 meters above ground"),
    /**
     * Dew point temperature at 2 meters above ground
     */
    dewPoint2m("dew_point_2m", "°C (°F)", "Dew point temperature at 2 meters above ground"),
    /**
     * Apparent temperature is the perceived feels-like temperature combining
     * wind chill factor, relative humidity and solar radiation
     */
    apparentTemperature("apparent_temperature", "°C (°F)", "Apparent temperature is the perceived feels-like temperature combining wind chill factor, relative humidity and solar radiation"),
    /**
     * Atmospheric air pressure reduced to mean sea level (msl) or pressure at
     * surface. Typically pressure on mean sea level is used in meteorology.
     * Surface pressure gets lower with increasing elevation.
     */
    pressureMsl("pressure_msl", "hPa", "Atmospheric air pressure reduced to mean sea level (msl) or pressure at surface. Typically pressure on mean sea level is used in meteorology. Surface pressure gets lower with increasing elevation."),
    /**
     * Atmospheric air pressure reduced to mean sea level (msl) or pressure at
     * surface. Typically pressure on mean sea level is used in meteorology.
     * Surface pressure gets lower with increasing elevation.
     */
    surfacePressure("surface_pressure", "hPa", "Atmospheric air pressure reduced to mean sea level (msl) or pressure at surface. Typically pressure on mean sea level is used in meteorology. Surface pressure gets lower with increasing elevation."),
    /**
     * Total cloud cover as an area fraction
     */
    cloudCover("cloud_cover", "%", "Total cloud cover as an area fraction"),
    /**
     * Low level clouds and fog up to 3 km altitude
     */
    cloudCoverLow("cloud_cover_low", "%", "Low level clouds and fog up to 3 km altitude"),
    /**
     * Mid level clouds from 3 to 8 km altitude
     */
    cloudCoverMid("cloud_cover_mid", "%", "Mid level clouds from 3 to 8 km altitude"),
    /**
     * High level clouds from 8 km altitude
     */
    cloudCoverHigh("cloud_cover_high", "%", "High level clouds from 8 km altitude"),
    /**
     * Gusts at 10 meters above ground as a maximum of the preceding hour
     */
    windGusts10m("wind_gusts_10m", "km/h (mph, m/s, knots)", "Gusts at 10 meters above ground as a maximum of the preceding hour"),
    /**
     * Shortwave solar radiation as average of the preceding hour. This is equal
     * to the total global horizontal irradiation
     */
    shortwaveRadiation("shortwave_radiation", "W/m²", "Shortwave solar radiation as average of the preceding hour. This is equal to the total global horizontal irradiation"),
    /**
     * Direct solar radiation as average of the preceding hour on the horizontal
     * plane and the normal plane (perpendicular to the sun)
     */
    directRadiation("direct_radiation", "W/m²", "Direct solar radiation as average of the preceding hour on the horizontal plane and the normal plane (perpendicular to the sun)"),
    /**
     * Direct solar radiation as average of the preceding hour on the horizontal
     * plane and the normal plane (perpendicular to the sun)
     */
    directNormalIrradiance("direct_normal_irradiance", "W/m²", "Direct solar radiation as average of the preceding hour on the horizontal plane and the normal plane (perpendicular to the sun)"),
    /**
     * Diffuse solar radiation as average of the preceding hour
     */
    diffuseRadiation("diffuse_radiation", "W/m²", "Diffuse solar radiation as average of the preceding hour"),
    /**
     * Total radiation received on a tilted pane as average of the preceding
     * hour. The calculation is assuming a fixed albedo of 20% and in isotropic
     * sky. Please specify tilt and azimuth parameter. Tilt ranges from 0° to
     * 90° and is typically around 45°. Azimuth should be close to 0° (0° south,
     * -90° east, 90° west, ±180 north). If azimuth is set to "nan", the
     * calculation assumes a vertical tracker (east-west). If tilt is set to
     * "nan", it is assumed that the panel has a horizontal tracker (up-down).
     * If both are set to "nan", a bi-axial tracker is assumed.
     */
    globalTiltedIrradiance("global_tilted_irradiance", "W/m²", "Total radiation received on a tilted pane as average of the preceding hour. The calculation is assuming a fixed albedo of 20% and in isotropic sky. Please specify tilt and azimuth parameter. Tilt ranges from 0° to 90° and is typically around 45°. Azimuth should be close to 0° (0° south, -90° east, 90° west, ±180 north). If azimuth is set to \"nan\", the calculation assumes a vertical tracker (east-west). If tilt is set to \"nan\", it is assumed that the panel has a horizontal tracker (up-down). If both are set to \"nan\", a bi-axial tracker is assumed."),
    /**
     * Vapour Pressure Deficit (VPD) in kilopascal (kPa). For high VPD (>1.6),
     * water transpiration of plants increases. For low VPD (<0.4),
     * transpiration decreases
     */
    vapourPressureDeficit("vapour_pressure_deficit", "kPa", "Vapour Pressure Deficit (VPD) in kilopascal (kPa). For high VPD (>1.6), water transpiration of plants increases. For low VPD (<0.4), transpiration decreases"),
    /**
     * Convective available potential energy. See Wikipedia.
     */
    cape("cape", "J/kg", "Convective available potential energy. See Wikipedia."),
    /**
     * Evapotranspiration from land surface and plants that weather models
     * assumes for this location. Available soil water is considered. 1 mm
     * evapotranspiration per hour equals 1 liter of water per square meter.
     */
    evapotranspiration("evapotranspiration", "mm (inch)", "Evapotranspiration from land surface and plants that weather models assumes for this location. Available soil water is considered. 1 mm evapotranspiration per hour equals 1 liter of water per square meter."),
    /**
     * ET₀ Reference Evapotranspiration of a well watered grass field. Based on
     * FAO-56 Penman-Monteith equations ET₀ is calculated from temperature, wind
     * speed, humidity and solar radiation. Unlimited soil water is assumed. ET₀
     * is commonly used to estimate the required irrigation for plants.
     */
    et0FaoEvapotranspiration("et0_fao_evapotranspiration", "mm (inch)", "ET₀ Reference Evapotranspiration of a well watered grass field. Based on FAO-56 Penman-Monteith equations ET₀ is calculated from temperature, wind speed, humidity and solar radiation. Unlimited soil water is assumed. ET₀ is commonly used to estimate the required irrigation for plants."),
    /**
     * Total precipitation (rain, showers, snow) sum of the preceding hour
     */
    precipitation("precipitation", "mm (inch)", "Total precipitation (rain, showers, snow) sum of the preceding hour"),
    /**
     * Snowfall amount of the preceding hour in centimeters. For the water
     * equivalent in millimeter, divide by 7. E.g. 7 cm snow = 10 mm
     * precipitation water equivalent
     */
    snowfall("snowfall", "cm (inch)", "Snowfall amount of the preceding hour in centimeters. For the water equivalent in millimeter, divide by 7. E.g. 7 cm snow = 10 mm precipitation water equivalent"),
    /**
     * Probability of precipitation with more than 0.1 mm of the preceding hour.
     * Probability is based on ensemble weather models with 0.25° (~27 km)
     * resolution. 30 different simulations are computed to better represent
     * future weather conditions.
     */
    precipitationProbability("precipitation_probability", "%", "Probability of precipitation with more than 0.1 mm of the preceding hour. Probability is based on ensemble weather models with 0.25° (~27 km) resolution. 30 different simulations are computed to better represent future weather conditions."),
    /**
     * Rain from large scale weather systems of the preceding hour in millimeter
     */
    rain("rain", "mm (inch)", "Rain from large scale weather systems of the preceding hour in millimeter"),
    /**
     * Showers from convective precipitation in millimeters from the preceding
     * hour
     */
    showers("showers", "mm (inch)", "Showers from convective precipitation in millimeters from the preceding hour"),
    /**
     * Weather condition as a numeric code. Follow WMO weather interpretation
     * codes. See table below for details.
     */
    weatherCode("weather_code", "WMO code", "Weather condition as a numeric code. Follow WMO weather interpretation codes. See table below for details."),
    /**
     * Snow depth on the ground
     */
    snowDepth("snow_depth", "meters", "Snow depth on the ground"),
    /**
     * Altitude above sea level of the 0°C level
     */
    freezingLevelHeight("freezing_level_height", "meters", "Altitude above sea level of the 0°C level"),
    /**
     * Viewing distance in meters. Influenced by low clouds, humidity and
     * aerosols.
     */
    visibility("visibility", "meters", "Viewing distance in meters. Influenced by low clouds, humidity and aerosols."),
    /**
     * 1 if the current time step has daylight, 0 at night.
     */
    isDay("is_day", "Dimensionless", "1 if the current time step has daylight, 0 at night.");

    private final String unit;
    private final String description;
    private final String parameterName;

    HourlyVariables(String parameterName, String unit, String description) {
        this.parameterName = parameterName;
        this.description = description;
        this.unit = unit;
    }

    public String description() {
        return description;
    }

    public String unit() {
        return unit;
    }
    
    @Override
    public String getOptionName() {
        return parameterName;
    }
}
