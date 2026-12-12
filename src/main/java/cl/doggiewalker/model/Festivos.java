package cl.doggiewalker.model;

import java.time.LocalDate;

public class Festivos {

    public static boolean esFestivo(LocalDate fecha) {
        if (fecha.equals(LocalDate.of(2026, 12, 8))) return true;
        if (fecha.equals(LocalDate.of(2026, 12, 25))) return true;
        if (fecha.equals(LocalDate.of(2027, 1, 1))) return true;
        return false;
    }
}
