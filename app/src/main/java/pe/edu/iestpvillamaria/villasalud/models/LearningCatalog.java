package pe.edu.iestpvillamaria.villasalud.models;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Reglas de contenido sin Android: identificadores, orden, referencias y relaciones reales de H2. */
public final class LearningCatalog {
    public final List<LearningUnit> units;
    public final List<LearningLesson> lessons;
    public final List<LearningReference> references;
    public LearningCatalog(List<LearningUnit> units, List<LearningLesson> lessons,
            List<LearningReference> references, Set<String> curriculumIds) {
        this.units=java.util.Collections.unmodifiableList(new java.util.ArrayList<>(units));
        this.lessons=java.util.Collections.unmodifiableList(new java.util.ArrayList<>(lessons));
        this.references=java.util.Collections.unmodifiableList(new java.util.ArrayList<>(references));
        if (units.size()!=8 || lessons.size()!=24 || references.isEmpty()) fail();
        Set<String> ids=new HashSet<>();
        for (LearningReference r : references) {
            unique(ids,r.id); required(r.title); required(r.organization);
            if (!r.url.startsWith("https://") || !r.consultedOn.matches("\\d{4}-\\d{2}-\\d{2}")) fail();
        }
        Set<String> referenceIds=new HashSet<>(ids); ids.clear();
        int number=1;
        for (LearningUnit u : units) {
            unique(ids,u.id); required(u.title); required(u.introduction); texts(u.objectives); texts(u.curriculumIds);
            if (u.number!=number++ || !java.util.Arrays.asList("body","aid","education","community","shield","care","vitals","nutrition").contains(u.icon)
                    || !curriculumIds.containsAll(u.curriculumIds) || new HashSet<>(u.curriculumIds).size()!=u.curriculumIds.size()) fail();
        }
        Set<String> unitIds=new HashSet<>(ids); ids.clear();
        for (LearningLesson l : lessons) {
            unique(ids,l.id); required(l.title); required(l.objective); required(l.introduction);
            required(l.example); required(l.summary); texts(l.fundamentals); texts(l.keyConcepts); texts(l.referenceIds);
            if (!unitIds.contains(l.unitId) || l.order<1 || l.order>3 || l.sections.isEmpty()
                    || !LearningLesson.PENDING_REVIEW.equals(l.validationStatus)
                    || !referenceIds.containsAll(l.referenceIds)
                    || new HashSet<>(l.referenceIds).size()!=l.referenceIds.size()) fail();
            for (LearningLesson.Section s : l.sections) { required(s.title); required(s.text); }
        }
        for (LearningUnit u : units) {
            List<LearningLesson> children=lessonsFor(u.id);
            if (children.size()!=3) fail();
            for (int i=0;i<3;i++) if (children.get(i).order!=i+1) fail();
        }
    }
    private static void required(String s) { if (s==null || s.trim().isEmpty()) fail(); }
    private static void texts(List<String> list) { if (list.isEmpty()) fail(); for(String s:list) required(s); }
    private static void unique(Set<String> ids, String id) {
        required(id); if (!id.matches("[a-z][a-z0-9_]*") || !ids.add(id)) fail();
    }
    private static void fail() { throw new IllegalArgumentException("Contenido Aprende inconsistente"); }
    public LearningUnit findUnit(String id) { for (LearningUnit u:units) if(u.id.equals(id)) return u; return null; }
    public LearningLesson findLesson(String id) { for (LearningLesson l:lessons) if(l.id.equals(id)) return l; return null; }
    public LearningReference findReference(String id) { for(LearningReference r:references) if(r.id.equals(id)) return r; return null; }
    public List<LearningLesson> lessonsFor(String id) {
        List<LearningLesson> result=new ArrayList<>();
        for(LearningLesson l:lessons) if(l.unitId.equals(id)) result.add(l);
        result.sort((a,b)->Integer.compare(a.order,b.order)); return result;
    }
    public List<LearningUnit> unitsForCurriculum(String id) {
        List<LearningUnit> result=new ArrayList<>();
        for(LearningUnit u:units) if(u.curriculumIds.contains(id)) result.add(u); return result;
    }
    public LearningLesson adjacent(LearningLesson lesson,int direction) {
        List<LearningLesson> siblings=lessonsFor(lesson.unitId);
        int index=siblings.indexOf(lesson)+direction;
        return index>=0 && index<siblings.size()?siblings.get(index):null;
    }
}
