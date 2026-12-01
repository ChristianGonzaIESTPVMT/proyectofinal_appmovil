package pe.edu.iestpvillamaria.villasalud.models;
import java.util.List;
public final class LearningUnit {
    public final String id, title, introduction, icon;
    public final int number;
    public final List<String> objectives, curriculumIds;
    public LearningUnit(String id, int number, String title, String introduction,
            List<String> objectives, List<String> curriculumIds, String icon) {
        this.id=id;
        this.number=number;
        this.title=title;
        this.introduction=introduction;
        this.objectives=java.util.Collections.unmodifiableList(new java.util.ArrayList<>(objectives));
        this.curriculumIds=java.util.Collections.unmodifiableList(new java.util.ArrayList<>(curriculumIds));
        this.icon=icon;
    }
}
