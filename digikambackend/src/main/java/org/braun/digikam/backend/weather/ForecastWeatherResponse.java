package org.braun.digikam.backend.weather;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 *
 * @author mbraun
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ForecastWeatherResponse {

    @JsonProperty("latitude")
    private float latitude;
    
    @JsonProperty("longitude")
    private float longitude;
    
    @JsonProperty("utc_offset_seconds")
    private Integer utcOffsetSeconds;
    
    @JsonProperty("timezone")
    private String timezone;
    
    @JsonProperty("hourly_units") 
    private HourlyUnits hourlyunits;

    @JsonProperty("hourly")
    private Hourly hourly;
    
    @JsonProperty("daily")
    private Daily daily;
    
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class HourlyUnits {

        public HourlyUnits() { }
        
        @JsonProperty("time")
        private String time;

        @JsonProperty("rain")
        private String rain;

        @JsonProperty("weather_code")
        private String weatherCode;

        @JsonProperty("temperature_2m")
        private String temperature2m;

        public String getTime() {
            return time;
        }

        public void setTime(String time) {
            this.time = time;
        }

        public String getRain() {
            return rain;
        }

        public void setRain(String rain) {
            this.rain = rain;
        }

        public String getWeatherCode() {
            return weatherCode;
        }

        public void setWeatherCode(String weatherCode) {
            this.weatherCode = weatherCode;
        }

        public String getTemperature2m() {
            return temperature2m;
        }

        public void setTemperature2m(String temperature2m) {
            this.temperature2m = temperature2m;
        }

    }
    
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Hourly {
        
        @JsonProperty("rain")
        private List<Float> rain;

        @JsonProperty("weather_code")
        private List<Integer> weatherCode;

        @JsonProperty("temperature_2m")
        private List<Float> temperature2m;

        @JsonProperty("time")
        private List<LocalDateTime> time;

        public List<LocalDateTime> getTime() {
            return time;
        }

        public void setTime(List<LocalDateTime> time) {
            this.time = time;
        }

        public List<Float> getRain() {
            return rain;
        }

        public void setRain(List<Float> rain) {
            this.rain = rain;
        }

        public List<Integer> getWeatherCode() {
            return weatherCode;
        }

        public void setWeatherCode(List<Integer> weatherCode) {
            this.weatherCode = weatherCode;
        }

        public List<Float> getTemperature2m() {
            return temperature2m;
        }

        public void setTemperature2m(List<Float> temperature2m) {
            this.temperature2m = temperature2m;
        }

    }

    public float getLatitude() {
        return latitude;
    }

    public void setLatitude(float latitude) {
        this.latitude = latitude;
    }

    public float getLongitude() {
        return longitude;
    }

    public void setLongitude(float longitude) {
        this.longitude = longitude;
    }

    public Integer getUtcOffsetSeconds() {
        return utcOffsetSeconds;
    }

    public void setUtcOffsetSeconds(Integer utcOffsetSeconds) {
        this.utcOffsetSeconds = utcOffsetSeconds;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public HourlyUnits getHourlyunits() {
        return hourlyunits;
    }

    public void setHourlyunits(HourlyUnits hourlyunits) {
        this.hourlyunits = hourlyunits;
    }

    public Hourly getHourly() {
        return hourly;
    }

    public void setHourly(Hourly hourly) {
        this.hourly = hourly;
    }

    public Daily getDaily() {
        return daily;
    }

    public void setDaily(Daily daily) {
        this.daily = daily;
    }
    
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Daily {
        
        @JsonProperty("sunrise")
        private List<LocalDateTime> sunrise;
        
        @JsonProperty("sunset")
        private List<LocalDateTime> sunset;
        
        @JsonProperty("moonrise")
        private List<LocalDateTime> moonrise;
        
        @JsonProperty("moonset")
        private List<LocalDateTime> moonset;
        
        @JsonProperty("rain_sum")
        private List<Float> rainSum;
        
        @JsonProperty("weather_code")
        private List<Integer> weatherCode;

        @JsonProperty("time")
        private List<LocalDate> time;

        public List<LocalDateTime> getSunrise() {
            return sunrise;
        }

        public void setSunrise(List<LocalDateTime> sunrise) {
            this.sunrise = sunrise;
        }

        public List<LocalDateTime> getSunset() {
            return sunset;
        }

        public void setSunset(List<LocalDateTime> sunset) {
            this.sunset = sunset;
        }

        public List<LocalDateTime> getMoonrise() {
            return moonrise;
        }

        public void setMoonrise(List<LocalDateTime> moonrise) {
            this.moonrise = moonrise;
        }

        public List<LocalDateTime> getMoonset() {
            return moonset;
        }

        public void setMoonset(List<LocalDateTime> moonset) {
            this.moonset = moonset;
        }

        public List<Float> getRainSum() {
            return rainSum;
        }

        public void setRainSum(List<Float> rainSum) {
            this.rainSum = rainSum;
        }

        public List<Integer> getWeatherCode() {
            return weatherCode;
        }

        public void setWeatherCode(List<Integer> weatherCode) {
            this.weatherCode = weatherCode;
        }

        public List<LocalDate> getTime() {
            return time;
        }

        public void setTime(List<LocalDate> time) {
            this.time = time;
        }
        
    }
}
