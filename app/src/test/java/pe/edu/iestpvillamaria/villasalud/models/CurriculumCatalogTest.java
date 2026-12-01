package pe.edu.iestpvillamaria.villasalud.models;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

/** Casos pequeños para reglas de relación y búsqueda; los JSON reales se prueban en Android. */
public class CurriculumCatalogTest {
    private List<ProfessionalModule> modules;
    private List<CurriculumUnit> units;

    @Before public void setUp() {
        modules = new ArrayList<>();
        units = new ArrayList<>();
        for (int number = 1; number <= 3; number++) {
            String id = "mp_0" + number;
            modules.add(module(id, number, number * 2 - 1, number * 2, 2, 36));
            for (int semester = number * 2 - 1; semester <= number * 2; semester++) {
                units.add(unit("ud_test_" + semester, id, semester, 1, 18, "Tema"));
            }
        }
    }

    @Test public void acceptsConsistentSixSemesterCatalog() {
        CurriculumCatalog catalog = new CurriculumCatalog(modules, units);
        assertEquals(3, catalog.modules.size());
        assertEquals(6, catalog.units.size());
    }

    @Test public void findsStableIds() {
        CurriculumCatalog catalog = new CurriculumCatalog(modules, units);
        assertSame(modules.get(0), catalog.findModule("mp_01"));
        assertSame(units.get(5), catalog.findUnit("ud_test_6"));
    }

    @Test public void unknownOrMissingIdReturnsNull() {
        CurriculumCatalog catalog = new CurriculumCatalog(modules, units);
        assertNull(catalog.findUnit(null));
        assertNull(catalog.findUnit("UD_TEST_1"));
        assertNull(catalog.findModule("mp_99"));
    }

    @Test public void filtersWithoutChangingCatalog() {
        CurriculumCatalog catalog = new CurriculumCatalog(modules, units);
        assertEquals(2, catalog.unitsForModule("mp_02").size());
        assertEquals("ud_test_3", catalog.unitsForSemester(3).get(0).id);
        catalog.unitsForSemester(3).clear();
        assertEquals(6, catalog.units.size());
        assertTrue(catalog.unitsForSemester(7).isEmpty());
    }

    @Test public void exposesUnmodifiableMasterLists() {
        CurriculumCatalog catalog = new CurriculumCatalog(modules, units);
        assertThrows(UnsupportedOperationException.class, () -> catalog.modules.clear());
        assertThrows(UnsupportedOperationException.class, () -> catalog.units.clear());
    }

    @Test public void rejectsDuplicateModuleIds() {
        modules.set(1, modules.get(0));
        assertInvalid();
    }

    @Test public void rejectsDuplicateUnitIds() {
        units.set(1, units.get(0));
        assertInvalid();
    }

    @Test public void rejectsUnknownModuleRelationship() {
        units.set(0, unit("ud_test_1", "mp_99", 1, 1, 18, "Tema"));
        assertInvalid();
    }

    @Test public void rejectsUnitInWrongSemester() {
        units.set(0, unit("ud_test_1", "mp_01", 3, 1, 18, "Tema"));
        assertInvalid();
    }

    @Test public void rejectsHoursThatDoNotMatchModule() {
        modules.set(0, module("mp_01", 1, 1, 2, 2, 37));
        assertInvalid();
    }

    @Test public void rejectsOverlappingModuleSemesters() {
        modules.set(1, module("mp_02", 2, 2, 4, 2, 36));
        assertInvalid();
    }

    @Test public void rejectsBlankTopics() {
        units.set(0, unit("ud_test_1", "mp_01", 1, 1, 18, "   "));
        assertInvalid();
    }

    @Test public void rejectsUnstableIdAndInvalidCredits() {
        units.set(0, unit("Unidad con espacios", "mp_01", 1, 1, 18, "Tema"));
        assertInvalid();
        units.set(0, unit("ud_test_1", "mp_01", 1, 0, 18, "Tema"));
        assertInvalid();
    }

    @Test public void rejectsEmptyContent() {
        units.clear();
        assertInvalid();
    }

    private void assertInvalid() {
        assertThrows(IllegalArgumentException.class, () -> new CurriculumCatalog(modules, units));
    }

    private ProfessionalModule module(String id, int number, int first, int last, int credits, int hours) {
        return new ProfessionalModule(id, number, "Módulo", first, last, credits, hours,
                "Resumen referencial", Arrays.asList("Actividad referencial"), "Fuente");
    }

    private CurriculumUnit unit(String id, String module, int semester, int credits, int hours, String topic) {
        return new CurriculumUnit(id, module, semester, "Unidad", credits, hours,
                "Introducción referencial", Arrays.asList(topic), "Importancia referencial", "Fuente");
    }
}
