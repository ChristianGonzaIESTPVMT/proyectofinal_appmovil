package pe.edu.iestpvillamaria.villasalud.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Datos del módulo profesional; no es un módulo funcional adicional de la app. */
public final class ProfessionalModule {
    public final String id;
    public final int number;
    public final String title;
    public final int firstSemester;
    public final int lastSemester;
    public final int credits;
    public final int hours;
    public final String summary;
    public final List<String> formativeActivities;
    public final String source;

    public ProfessionalModule(String id, int number, String title, int firstSemester,
                              int lastSemester, int credits, int hours, String summary,
                              List<String> formativeActivities, String source) {
        this.id = id;
        this.number = number;
        this.title = title;
        this.firstSemester = firstSemester;
        this.lastSemester = lastSemester;
        this.credits = credits;
        this.hours = hours;
        this.summary = summary;
        this.formativeActivities = Collections.unmodifiableList(new ArrayList<>(formativeActivities));
        this.source = source;
    }
}
