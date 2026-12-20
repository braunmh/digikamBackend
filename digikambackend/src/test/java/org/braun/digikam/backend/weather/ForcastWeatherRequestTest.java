package org.braun.digikam.backend.weather;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Test;

/**
 *
 * @author mbraun
 */
public class ForcastWeatherRequestTest {

    @Test
    public void testBuilder() {
        // https://api.open-meteo.com/v1/forecast?latitude=50.2496&longitude=8.6428
        // &daily=weather_code,sunrise,sunset,moonrise,moonset,rain_sum&hourly=temperature_2m,rain,weather_code
    
        try {
            ForecastWeatherRequest req = ForecastWeatherRequest.newBuilder(50.2496f, 8.6428f)
                    .daily(DailyVariables.weatherCode, DailyVariables.sunrise, DailyVariables.sunset, DailyVariables.moonrise, DailyVariables.moonset, DailyVariables.rainSum)
                    .hourly(HourlyVariables.temperature2m, HourlyVariables.rain, HourlyVariables.weatherCode)
                .build();
            System.out.println(req.getUrl());
        } catch (BuilderException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace(System.out);
        }
        
    }
//com.fasterxml.jackson.datatype:jackson-datatype-jsr310    
    private static final String DIRECTORY = "org/braun/digikam/backend/weather/";
    @Test
    public void testForecastWeatherResponse() {
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(DIRECTORY + "ForecastWeatherResponse.json")) {
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());
            ForecastWeatherResponse response = mapper.readValue(inputStream, ForecastWeatherResponse.class);
            System.out.println(response.getLatitude());
        } catch (IOException e) {
            e.printStackTrace(System.out);
        } catch (Exception e) {
            e.printStackTrace(System.out);
        }
    }
}
