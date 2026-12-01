package pe.edu.iestpvillamaria.villasalud.models;
import java.util.List;
public final class LearningLesson {
    public static final String PENDING_REVIEW = "sources_consulted_pending_review";
    public final String id, unitId, title, objective, introduction, example, summary, validationStatus;
    public final int order;
    public final List<String> fundamentals, keyConcepts, referenceIds;
    public final List<Section> sections;
    public LearningLesson(String id, String unitId, int order, String title, String objective,
            String introduction, List<String> fundamentals, List<Section> sections, String example,
            List<String> keyConcepts, String summary, List<String> referenceIds, String validationStatus) {
        this.id=id;
        this.unitId=unitId;
        this.order=order;
        this.title=title;
        this.objective=objective;
        this.introduction=introduction;
        this.fundamentals=java.util.Collections.unmodifiableList(new java.util.ArrayList<>(fundamentals));
        this.sections=java.util.Collections.unmodifiableList(new java.util.ArrayList<>(sections));
        this.example=example;
        this.keyConcepts=java.util.Collections.unmodifiableList(new java.util.ArrayList<>(keyConcepts));
        this.summary=summary;
        this.referenceIds=java.util.Collections.unmodifiableList(new java.util.ArrayList<>(referenceIds));
        this.validationStatus=validationStatus;
    }
    public static final class Section {
        public final String title, text;
        public Section(String title, String text) { this.title=title;
        this.text=text; }
    }
}
