package pe.edu.iestpvillamaria.villasalud.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Búsquedas, filtros y validaciones Java sin Android ni acceso a SQLite. */
public final class CurriculumCatalog {
    public final List<ProfessionalModule> modules;
    public final List<CurriculumUnit> units;

    public CurriculumCatalog(List<ProfessionalModule> modules, List<CurriculumUnit> units) {
        this.modules = Collections.unmodifiableList(new ArrayList<>(modules));
        this.units = Collections.unmodifiableList(new ArrayList<>(units));
        validate();
    }

    public ProfessionalModule findModule(String id) {
        for (ProfessionalModule module : modules) if (module.id.equals(id)) return module;
        return null;
    }

    public CurriculumUnit findUnit(String id) {
        for (CurriculumUnit unit : units) if (unit.id.equals(id)) return unit;
        return null;
    }

    public List<CurriculumUnit> unitsForModule(String moduleId) {
        List<CurriculumUnit> result = new ArrayList<>();
        for (CurriculumUnit unit : units) if (unit.moduleId.equals(moduleId)) result.add(unit);
        return result;
    }

    public List<CurriculumUnit> unitsForSemester(int semester) {
        List<CurriculumUnit> result = new ArrayList<>();
        for (CurriculumUnit unit : units) if (unit.semester == semester) result.add(unit);
        return result;
    }

    private void validate() {
        if (modules.isEmpty() || units.isEmpty()) fail();
        Set<String> ids = new HashSet<>();
        Set<Integer> semesters = new HashSet<>();
        for (ProfessionalModule module : modules) {
            if (module == null || module.id == null || !module.id.matches("mp_[0-9]{2}")
                    || !ids.add(module.id) || blank(module.title) || blank(module.summary)
                    || blank(module.source) || module.formativeActivities.isEmpty()
                    || module.firstSemester < 1 || module.lastSemester > 6
                    || module.firstSemester > module.lastSemester
                    || module.number < 1 || module.credits <= 0 || module.hours <= 0) fail();
            for (String activity : module.formativeActivities) if (blank(activity)) fail();
            for (int semester = module.firstSemester; semester <= module.lastSemester; semester++) {
                if (!semesters.add(semester)) fail();
            }
        }
        if (semesters.size() != 6) fail();
        ids.clear();
        for (CurriculumUnit unit : units) {
            if (unit == null || unit.id == null || !unit.id.matches("ud_[a-z0-9_]+")
                    || !ids.add(unit.id) || blank(unit.title) || blank(unit.introduction)
                    || blank(unit.importance) || blank(unit.source) || unit.topics.isEmpty()
                    || unit.credits <= 0 || unit.hours <= 0) fail();
            ProfessionalModule module = findModule(unit.moduleId);
            if (module == null || unit.semester < module.firstSemester
                    || unit.semester > module.lastSemester) fail();
            for (String topic : unit.topics) if (blank(topic)) fail();
        }
        for (ProfessionalModule module : modules) {
            int credits = 0;
            int hours = 0;
            for (CurriculumUnit unit : unitsForModule(module.id)) {
                credits += unit.credits;
                hours += unit.hours;
            }
            if (credits != module.credits || hours != module.hours) fail();
        }
        for (int semester = 1; semester <= 6; semester++) {
            if (unitsForSemester(semester).isEmpty()) fail();
        }
    }

    private static boolean blank(String value) { return value == null || value.trim().isEmpty(); }

    private static void fail() { throw new IllegalArgumentException("Contenido curricular inconsistente"); }
}
