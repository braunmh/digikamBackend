package org.braun.digikam.backend.weather;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 *
 * @author mbraun
 */
public class Generator {
    
    @Test
    public void hourlyVariables() {
        for (HourlyVariables hv : HourlyVariables.values()) {
            String[] vs = hv.name().split("_");
            StringBuilder name = new StringBuilder(vs[0]);
            for (int i = 1; i < vs.length; i++) {
                name.append(Character.toUpperCase(vs[i].charAt(0)));
                name.append(vs[i].substring(1));
            }
            System.out.println("/**\n * " + hv.description() + "\n*/");
            System.out.println(String.format("%s(\"%s\", \"%s\", \"%s\"),", name.toString(), hv.name(), hv.unit(),hv.description()));
        }
    }
    
    @Test
    public void genBuilder() {
        String out = """
                     public Builder %s(%s value) {
                        request.%s = value;
                        return this;
                     }
                     """;
        List<Field> fields = Arrays.asList(ForecastWeatherRequest.class.getDeclaredFields());
        for (Field f : fields) {
            System.out.println(String.format(out, f.getName(), f.getType().getSimpleName(), f.getName()));
        }
    }
}
