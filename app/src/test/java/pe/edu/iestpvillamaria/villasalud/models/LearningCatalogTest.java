package pe.edu.iestpvillamaria.villasalud.models;
import org.junit.Before;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

/** Reglas puras: org.json del SDK se comprueba con los assets reales en instrumentación. */
public class LearningCatalogTest {
    private List<LearningUnit> units;
    private List<LearningLesson> lessons;
    private List<LearningReference> refs;
    @Before public void data() {
        units=new ArrayList<>(); lessons=new ArrayList<>();
        refs=Collections.singletonList(new LearningReference("ref","Fuente","OMS","https://www.who.int/","2026-12-01"));
        for(int i=1;i<=8;i++) {
            String id="learn_"+i;
            units.add(new LearningUnit(id,i,"Unidad","Introducción",List.of("Objetivo"),List.of("ud_real"),"body"));
            for(int j=1;j<=3;j++) lessons.add(lesson(id+"_"+j,id,j,"ref",LearningLesson.PENDING_REVIEW));
        }
    }
    private LearningLesson lesson(String id,String parent,int order,String ref,String state) {
        return new LearningLesson(id,parent,order,"Título","Objetivo","Introducción",List.of("Concepto"),
                List.of(new LearningLesson.Section("Sección","Explicación")),"Ejemplo",List.of("Clave"),"Resumen",List.of(ref),state);
    }
    private LearningCatalog catalog() { return new LearningCatalog(units,lessons,refs,Set.of("ud_real")); }
    @Test public void validatesEightUnitsAndThreeOrderedLessonsEach() {
        LearningCatalog c=catalog(); assertEquals(24,c.lessons.size());
        for(LearningUnit u:c.units) assertEquals(3,c.lessonsFor(u.id).size());
        assertNull(c.findLesson("desconocida")); assertNull(c.findUnit(null));
    }
    @Test public void rejectsDuplicateIdentifiers() {
        lessons.set(1,lessons.get(0)); assertThrows(IllegalArgumentException.class,this::catalog);
    }
    @Test public void rejectsMissingParentAndOrderGaps() {
        lessons.set(0,lesson("lesson","inexistente",1,"ref",LearningLesson.PENDING_REVIEW));
        assertThrows(IllegalArgumentException.class,this::catalog);
        data(); lessons.set(0,lesson("lesson","learn_1",2,"ref",LearningLesson.PENDING_REVIEW));
        assertThrows(IllegalArgumentException.class,this::catalog);
    }
    @Test public void rejectsUnverifiedClaimsAndMissingReferences() {
        lessons.set(0,lesson("lesson","learn_1",1,"ref","specialist_approved"));
        assertThrows(IllegalArgumentException.class,this::catalog);
        data(); lessons.set(0,lesson("lesson","learn_1",1,"missing",LearningLesson.PENDING_REVIEW));
        assertThrows(IllegalArgumentException.class,this::catalog);
    }
    @Test public void rejectsArtificialCurriculumRelations() {
        units.set(0,new LearningUnit("learn_1",1,"Título","Texto",List.of("Objetivo"),List.of("ud_inventada"),"body"));
        assertThrows(IllegalArgumentException.class,this::catalog);
    }
    @Test public void rejectsEmptyRequiredText() {
        refs=List.of(new LearningReference("ref"," ","OMS","https://www.who.int/","2026-12-01"));
        assertThrows(IllegalArgumentException.class,this::catalog);
    }
    @Test public void adjacentLessonsStayInTheirUnit() {
        LearningCatalog c=catalog(); LearningLesson first=c.lessons.get(0);
        assertNull(c.adjacent(first,-1)); assertEquals(c.lessons.get(1),c.adjacent(first,1));
        assertNull(c.adjacent(c.lessons.get(2),1));
    }
    @Test public void calculatesRealRoundedDownProgressAndIgnoresStaleIds() {
        LearningCatalog c=catalog(); LearningProgress p=new LearningProgress(Set.of(c.lessons.get(0).id,"obsolete"),c.lessons.get(0).id);
        assertEquals(1,p.completedCount(c.lessons)); assertEquals(4,p.percent(c.lessons));
        assertEquals(33,p.percent(c.lessonsFor("learn_1"))); assertEquals(0,p.percent(c.lessonsFor("learn_2")));
        assertEquals(c.lessons.get(1),p.firstPending(c.lessonsFor("learn_1")));
    }
    @Test public void completedUnitReturnsFirstLessonForReviewAndNeverExceedsHundred() {
        LearningCatalog c=catalog(); Set<String> ids=new HashSet<>(); for(LearningLesson l:c.lessons) ids.add(l.id);
        LearningProgress p=new LearningProgress(ids,null); assertEquals(100,p.percent(c.lessons));
        assertEquals(24,p.completedCount(c.lessons)); assertEquals(c.lessons.get(0),p.firstPending(c.lessonsFor("learn_1")));
        assertEquals(0,p.percent(Collections.emptyList()));
    }
}
