package pe.edu.iestpvillamaria.villasalud.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** El id estable servirá como referencia de futuras lecciones; H2 no crea lecciones. */
public final class CurriculumUnit {
    public final String id;
    public final String moduleId;
    public final int semester;
    public final String title;
    public final int credits;
    public final int hours;
    public final String introduction;
    public final List<String> topics;
    public final String importance;
    public final String source;

    public CurriculumUnit(String id, String moduleId, int semester, String title, int credits,
                          int hours, String introduction, List<String> topics,
                          String importance, String source) {
        this.id = id;
        this.moduleId = moduleId;
        this.semester = semester;
        this.title = title;
        this.credits = credits;
        this.hours = hours;
        this.introduction = introduction;
        this.topics = Collections.unmodifiableList(new ArrayList<>(topics));
        this.importance = importance;
        this.source = source;
    }
}
