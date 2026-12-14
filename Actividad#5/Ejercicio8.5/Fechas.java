package ejercicio8_5;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

final class Fechas {

    private Fechas() {
    }

    static LocalDate aLocalDate(Date fecha) {
        return fecha.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    static Date aDate(LocalDate fecha) {
        return Date.from(fecha.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }
}
