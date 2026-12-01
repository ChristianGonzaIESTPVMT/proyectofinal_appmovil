package pe.edu.iestpvillamaria.villasalud.models;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Solo cuenta IDs que existen en el catálogo actual. Nunca cuenta filas obsoletas ni repeticiones. */
public final class LearningProgress {
    private final Set<String> completed;
    public final String lastLessonId;
    public LearningProgress(Set<String> completed,String lastLessonId) {
        this.completed=new HashSet<>(completed);
        this.lastLessonId=lastLessonId;
    }
    public boolean isCompleted(String id) { return completed.contains(id); }
    public int completedCount(List<LearningLesson> lessons) {
        Set<String> counted=new HashSet<>();
        for(LearningLesson l:lessons) if(completed.contains(l.id)) counted.add(l.id);
        return counted.size();
    }
    public int percent(List<LearningLesson> lessons) {
        return lessons.isEmpty()?0:completedCount(lessons)*100/lessons.size();
    }
    public LearningLesson firstPending(List<LearningLesson> lessons) {
        for(LearningLesson l:lessons) if(!isCompleted(l.id)) return l;
        return lessons.isEmpty()?null:lessons.get(0);
    }
}
