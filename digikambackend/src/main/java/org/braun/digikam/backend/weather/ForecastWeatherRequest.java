package org.braun.digikam.backend.weather;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 *
 * @author mbraun
 */
public class ForecastWeatherRequest {

    /**
     * Url of forecastWeatherRequest. Default =
     * https://api.open-meteo.com/v1/forecast
     */
    private String urlBase;

    private String url;
    /**
     * required: Yes<br>Default: <br>Geographical WGS84 coordinates of the
     * location. Multiple coordinates can be comma separated. E.g.
     * &latitude=52.52,48.85&longitude=13.41,2.35. To return data for multiple
     * locations the JSON output changes to a list of structures. CSV and XLSX
     * formats add a column location_id. For North and South America locations
     * use negative longitudes, because they lie west of Greenwich.
     */
    private Float latitude, longitude;
    /**
     * required: No<br>Default: <br>The elevation used for statistical
     * downscaling. Per default, a 90 meter digital elevation model is used. You
     * can manually set the elevation to correctly match mountain peaks. If
     * &elevation=nan is specified, downscaling will be disabled and the API
     * uses the average grid-cell height. For multiple locations, elevation can
     * also be comma separated.
     */
    private Float elevation;
    /**
     * required: No<br>Default: <br>A list of weather variables which should be
     * returned. Values can be comma separated, or multiple &hourly= parameter
     * in the URL can be used.
     */
    private final Set<HourlyVariables> hourly;
    /**
     * required: No<br>Default: <br>A list of daily weather variable
     * aggregations which should be returned. Values can be comma separated, or
     * multiple &daily= parameter in the URL can be used. If daily weather
     * variables are specified, parameter timezone is required.
     */
    private final Set<DailyVariables> daily;
    /**
     * required: No<br>Default: <br>A list of weather variables to get current
     * conditions.
     */
    private final Set<HourlyVariables> current;
    /**
     * required: No<br>Default: celsius<br>If fahrenheit is set, all temperature
     * values are converted to Fahrenheit.
     */
    private String temperatureUnit;
    /**
     * required: No<br>Default: kmh<br>Other wind speed speed units: ms, mph and
     * kn
     */
    private String windSpeedUnit;
    /**
     * required: No<br>Default: mm<br>Other precipitation amount units: inch
     */
    private String precipitationUnit;
    /**
     * required: No<br>Default: iso8601<br>If format unixtime is selected, all
     * time values are returned in UNIX epoch time in seconds. Please note that
     * all timestamp are in GMT+0! For daily values with unix timestamps, please
     * apply utc_offset_seconds again to get the correct date.
     */
    private String timeformat;
    /**
     * required: No<br>Default: GMT<br>If timezone is set, all timestamps are
     * returned as local-time and data is returned starting at 00:00 local-time.
     * Any time zone name from the time zone database is supported. If auto is
     * set as a time zone, the coordinates will be automatically resolved to the
     * local time zone. For multiple coordinates, a comma separated list of
     * timezones can be specified.
     */
    private String timezone;
    /**
     * (0-92)<br>required: No<br>Default: 0<br>If past_days is set, yesterday or
     * the day before yesterday data are also returned.
     */
    private Integer pastDays;
    /**
     * (0-16)<br>required: No<br>Default: 7<br>Per default, only 7 days are
     * returned. Up to 16 days of forecast are possible.
     */
    private Integer forecastDays;
    /**
     * (>0)<br> required: No<br>Default: <br>Similar to forecast_days, the
     * number of timesteps of hourly and 15-minutely data can controlled.
     * Instead of using the current day as a reference, the current hour or the
     * current 15-minute time-step is used.
     */
    private Integer forecastHours, forecastMinutely15, pastHours, pastMinutely15;
    /**
     * (yyyy-mm-dd)<br> required: No<br>Default: <br>The time interval to get
     * weather data. A day must be specified as an ISO8601 date (e.g.
     * 2022-06-30).
     */
    private String startDate, endDate;
    /**
     * (yyyy-mm-ddThh:mm)<br>required: No<br>Default: <br>The time interval to
     * get weather data for hourly or 15 minutely data. Time must be specified
     * as an ISO8601 date (e.g. 2022-06-30T12:00).
     */
    private String startHour, endHour, startMinutely15, endMinutely15;
    /**
     * required: No<br>Default: auto<br>Manually select one or more weather
     * models. Per default, the best suitable weather models will be combined.
     */
    private final List<String> models;
    /**
     * required: No<br>Default: land<br>Set a preference how grid-cells are
     * selected. The default land finds a suitable grid-cell on land with
     * similar elevation to the requested coordinates using a 90-meter digital
     * elevation model. sea prefers grid-cells on sea. nearest selects the
     * nearest possible grid-cell.
     */
    private CellSelection cellSelection;
    /**
     * required: No<br>Default: <br>Only required to commercial use to access
     * reserved API resources for customers. The server URL requires the prefix
     * customer-. See pricing for more information.
     */
    private String apikey;

    public String getUrlBase() {
        return urlBase;
    }

    public Float getLatitude() {
        return latitude;
    }

    public Float getLongitude() {
        return longitude;
    }

    public Float getElevation() {
        return elevation;
    }

    public Set<HourlyVariables> getHourly() {
        return hourly;
    }

    public Set<DailyVariables> getDaily() {
        return daily;
    }

    public Set<HourlyVariables> getCurrent() {
        return current;
    }

    public String getTemperatureUnit() {
        return temperatureUnit;
    }

    public String getWindSpeedUnit() {
        return windSpeedUnit;
    }

    public String getPrecipitationUnit() {
        return precipitationUnit;
    }

    public String getTimeformat() {
        return timeformat;
    }

    public String getTimezone() {
        return timezone;
    }

    public Integer getPastDays() {
        return pastDays;
    }

    public Integer getForecastDays() {
        return forecastDays;
    }

    public Integer getForecastHours() {
        return forecastHours;
    }

    public Integer getForecastMinutely15() {
        return forecastMinutely15;
    }

    public Integer getPastHours() {
        return pastHours;
    }

    public Integer getPastMinutely15() {
        return pastMinutely15;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public String getStartHour() {
        return startHour;
    }

    public String getEndHour() {
        return endHour;
    }

    public String getStartMinutely15() {
        return startMinutely15;
    }

    public String getEndMinutely15() {
        return endMinutely15;
    }

    public List<String> getModels() {
        return models;
    }

    public CellSelection getCellSelection() {
        return cellSelection;
    }

    public String getApikey() {
        return apikey;
    }

    public String getUrl() {
        return url;
    }
    
    private ForecastWeatherRequest() {
        hourly = new HashSet<>();
        daily = new HashSet<>();
        current = new HashSet<>();
        models = new ArrayList<>();
    }

    public static Builder newBuilder(float latitude, float longitude) {
        return newBuilder("https://api.open-meteo.com/v1/forecast", latitude, longitude);
    }
    
    public static Builder newBuilder(String url, float latitude, float longitude) {
        return new Builder(url, latitude, longitude);
    }
    
    public static class Builder {

        private final ForecastWeatherRequest request;

        private Builder(float latitude, float longitude) {
            this("https://api.open-meteo.com/v1/forecast", latitude, longitude);
        }
        
        private Builder(String urlBase, float latitude, float longitude) {
            request = new ForecastWeatherRequest();
            request.urlBase = urlBase;
            request.latitude = latitude;
            request.longitude = longitude;
        }

        public Builder urlBase(String value) {
            request.urlBase = value;
            return this;
        }

        public Builder latitude(Float value) {
            request.latitude = value;
            return this;
        }

        public Builder longitude(Float value) {
            request.longitude = value;
            return this;
        }

        public Builder elevation(Float value) {
            request.elevation = value;
            return this;
        }

        public Builder hourly(Set<HourlyVariables> value) {
            request.hourly.addAll(value);
            return this;
        }

        public Builder hourly(HourlyVariables... values) {
            if (values != null) {
                request.hourly.addAll(Arrays.asList(values));
            }
            return this;
        }

        public Builder daily(Set<DailyVariables> value) {
            request.daily.addAll(value);
            return this;
        }

        public Builder daily(DailyVariables... values) {
            if (values != null) {
                request.daily.addAll(Arrays.asList(values));
            }
            return this;
        }

        public Builder current(Set<HourlyVariables> value) {
            request.current.addAll(value);
            return this;
        }

        public Builder current(HourlyVariables... values) {
            if (values != null) {
                request.current.addAll(Arrays.asList(values));
            }
            return this;
        }

        public Builder temperatureUnit(String value) {
            request.temperatureUnit = value;
            return this;
        }

        public Builder windSpeedUnit(String value) {
            request.windSpeedUnit = value;
            return this;
        }

        public Builder precipitationUnit(String value) {
            request.precipitationUnit = value;
            return this;
        }

        public Builder timeformat(String value) {
            request.timeformat = value;
            return this;
        }

        public Builder timezone(String value) {
            request.timezone = value;
            return this;
        }

        public Builder pastDays(Integer value) {
            request.pastDays = value;
            return this;
        }

        public Builder forecastDays(Integer value) {
            request.forecastDays = value;
            return this;
        }

        public Builder forecastHours(Integer value) {
            request.forecastHours = value;
            return this;
        }

        public Builder forecastMinutely15(Integer value) {
            request.forecastMinutely15 = value;
            return this;
        }

        public Builder pastHours(Integer value) {
            request.pastHours = value;
            return this;
        }

        public Builder pastMinutely15(Integer value) {
            request.pastMinutely15 = value;
            return this;
        }

        public Builder startDate(String value) {
            request.startDate = value;
            return this;
        }

        public Builder endDate(String value) {
            request.endDate = value;
            return this;
        }

        public Builder startHour(String value) {
            request.startHour = value;
            return this;
        }

        public Builder endHour(String value) {
            request.endHour = value;
            return this;
        }

        public Builder startMinutely15(String value) {
            request.startMinutely15 = value;
            return this;
        }

        public Builder endMinutely15(String value) {
            request.endMinutely15 = value;
            return this;
        }

        public Builder models(Set<String> value) {
            request.models.addAll(value);
            return this;
        }

        public Builder models(String value) {
            request.models.add(value);
            return this;
        }

        public Builder cellSelection(CellSelection value) {
            request.cellSelection = value;
            return this;
        }

        public Builder apikey(String value) {
            request.apikey = value;
            return this;
        }

        public ForecastWeatherRequest build() throws BuilderException {
            if (request.urlBase == null || request.urlBase.isBlank()) {
                throw new BuilderException("Url can not be null or blank");
            }
            if (request.latitude == null || request.longitude == null) {
                throw new BuilderException("latitude or longitude can not be null");
            }
            StringBuilder url = new StringBuilder(request.urlBase);
            url.append("?latitude=").append(request.latitude).append("&longitude=").append(request.longitude);
            appendConditional(url, "apikey", request.apikey);
            appendConditional(url, "elevation", request.elevation);
            appendConditional(url, "hourly", request.hourly);
            appendConditional(url, "daily", request.daily);
            appendConditional(url, "current", request.current);
            appendConditional(url, "temperature_unit", request.temperatureUnit);
            appendConditional(url, "wind_speed_unit", request.windSpeedUnit);
            appendConditional(url, "precipitation_unit", request.precipitationUnit);
            appendConditional(url, "timeformat", request.timeformat);
            appendConditional(url, "timezone", request.timezone);
            appendConditional(url, "past_days", request.pastDays);
            appendConditional(url, "forecast_days", request.forecastDays);
            appendConditional(url, "forecast_minutely_15", request.forecastMinutely15);
            appendConditional(url, "forecast_hours", request.forecastHours);
            appendConditional(url, "past_hours", request.pastHours);
            appendConditional(url, "past_minutely_15", request.pastMinutely15);
            appendConditional(url, "start_date", request.startDate);
            appendConditional(url, "end_date", request.endDate);
            appendConditional(url, "start_minutely_15", request.startMinutely15);
            appendConditional(url, "end_minutely_15", request.endMinutely15);
            appendConditional(url, "models", request.models);
            appendConditional(url, "cell_selection", request.cellSelection);
            request.url = url.toString();
            return request;
        }
        
        private void appendConditional(StringBuilder parameter, String parameterName, String parameterValue) {
            if (parameterValue != null) {
                parameter.append("&").append(parameterName).append("=").append(parameterValue);
            }
        }

        private void appendConditional(StringBuilder parameter, String parameterName, Enum parameterValue) {
            if (parameterValue != null) {
                parameter.append("&").append(parameterName).append("=").append(parameterValue.name());
            }
        }

        private void appendConditional(StringBuilder parameter, String parameterName, Float parameterValue) {
            if (parameterValue != null) {
                parameter.append("&").append(parameterName).append("=").append(parameterValue);
            }
        }

        private void appendConditional(StringBuilder parameter, String parameterName, Integer parameterValue) {
            if (parameterValue != null) {
                parameter.append("&").append(parameterName).append("=").append(parameterValue);
            }
        }

        private void appendConditional(StringBuilder parameter, String parameterName, Set<? extends Option> parameterValue) {
            if (parameterValue == null || parameterValue.isEmpty()) {
                return;
            }
            List<String> values = parameterValue.stream().map(p -> p.getOptionName()).toList();
            parameter.append("&").append(parameterName).append("=").append(String.join(",", values));
        }

        private void appendConditional(StringBuilder parameter, String parameterName, List<String> parameterValue) {
            if (parameterValue == null || parameterValue.isEmpty()) {
                return;
            }
            parameter.append("&").append(parameterName).append("=").append(String.join(",", parameterValue));
        }
    }
}
