package pe.edu.iestpvillamaria.villasalud.data;

import android.content.Context;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.json.JSONException;
import org.json.JSONObject;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import pe.edu.iestpvillamaria.villasalud.models.CurriculumUnit;
import pe.edu.iestpvillamaria.villasalud.models.ProfessionalModule;

import static org.junit.Assert.*;

@RunWith(AndroidJUnit4.class)
public class CurriculumContentTest {
    private Context context;
    private CurriculumRepository repository;

    @Before public void setUp() throws Exception {
        context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        repository = new CurriculumRepository(context);
    }

    @Test public void loadsExactInstitutionAndModuleTotals() {
        assertEquals("IESTP Villa María", repository.institution.institution);
        assertEquals("Profesional Técnico en Enfermería Técnica", repository.institution.qualification);
        assertEquals(3, repository.catalog.modules.size());
        assertEquals(24, repository.catalog.units.size());
        assertEquals(134, repository.institution.totalCredits);
        assertEquals(3240, repository.institution.totalHours);
        assertEquals(101, repository.institution.specificCredits);
        assertEquals(2430, repository.institution.specificHours);
        assertEquals(810, repository.institution.transversalHours);
        int[] credits = {31, 35, 35};
        int[] hours = {756, 828, 846};
        int[] counts = {7, 9, 8};
        Set<String> ids = new HashSet<>();
        for (int i = 0; i < 3; i++) {
            ProfessionalModule module = repository.catalog.modules.get(i);
            assertTrue(ids.add(module.id));
            assertEquals(credits[i], module.credits);
            assertEquals(hours[i], module.hours);
            assertEquals(counts[i], repository.catalog.unitsForModule(module.id).size());
        }
        for (CurriculumUnit unit : repository.catalog.units) assertTrue(ids.add(unit.id));
    }

    @Test public void semesterDistributionMatchesProvidedItinerary() {
        String[][] expected = {
            {"Anatomía Funcional", "Primeros Auxilios", "Asistencia en Inmunizaciones", "Actividades en Epidemiología"},
            {"Educación para la Salud", "Actividades en Salud Pública", "Actividades en Salud Comunitaria"},
            {"Documentación en Salud", "Bioseguridad", "Asistencia Básica Hospitalaria", "Nutrición y Dietas"},
            {"Procedimientos invasivos y no invasivos", "Asistencia en la Administración de Medicamentos", "Muestras Biológicas", "Asistencia al Usuario con Patologías", "Asistencia al Usuario Quirúrgico"},
            {"Atención en Salud Materna", "Salud del Niño y Adolescente", "Asistencia al Adulto Mayor", "Asistencia de Enfermería en Salud Mental"},
            {"Asistencia en Fisioterapia y Rehabilitación", "Asistencia en Salud Bucal", "Asistencia en Medicina Alternativa", "Asistencia al Usuario Oncológico"}
        };
        for (int semester = 1; semester <= 6; semester++) {
            List<CurriculumUnit> units = repository.catalog.unitsForSemester(semester);
            assertEquals(expected[semester - 1].length, units.size());
            for (int i = 0; i < units.size(); i++) {
                CurriculumUnit unit = units.get(i);
                assertEquals(expected[semester - 1][i], unit.title);
                assertEquals("mp_0" + ((semester + 1) / 2), unit.moduleId);
            }
        }
    }

    @Test public void referentialStatusAndEmptyGalleryAreExplicit() throws Exception {
        JSONObject info = new JSONObject(CurriculumRepository.readAsset(context, "institutional_info.json"));
        assertEquals("pending", info.getString("gallery_status"));
        assertEquals(0, info.getJSONArray("gallery_images").length());
        assertTrue(repository.institution.curriculumStatus.contains("pendiente"));
        JSONObject units = new JSONObject(CurriculumRepository.readAsset(context, "curriculum_units.json"));
        for (int i = 0; i < units.getJSONArray("units").length(); i++) {
            JSONObject unit = units.getJSONArray("units").getJSONObject(i);
            assertEquals("referential_pending_review", unit.getString("validation_status"));
            assertTrue(unit.getString("source").contains("referencial"));
            assertTrue(unit.isNull("visual_asset"));
            assertEquals(3, unit.getJSONArray("topics").length());
        }
    }

    @Test public void rejectsMalformedJsonBrokenRelationshipsAndUnsupportedVersions() throws Exception {
        String info = CurriculumRepository.readAsset(context, "institutional_info.json");
        String modules = CurriculumRepository.readAsset(context, "professional_modules.json");
        String units = CurriculumRepository.readAsset(context, "curriculum_units.json");
        assertThrows(JSONException.class, () -> new CurriculumRepository("{", modules, units));
        JSONObject broken = new JSONObject(units);
        broken.getJSONArray("units").getJSONObject(0).put("module_id", "mp_99");
        assertThrows(IllegalArgumentException.class, () -> new CurriculumRepository(info, modules, broken.toString()));
        JSONObject version = new JSONObject(info);
        version.put("content_version", 2);
        assertThrows(JSONException.class, () -> new CurriculumRepository(version.toString(), modules, units));
        JSONObject totals = new JSONObject(info);
        totals.put("specific_hours", 2431);
        assertThrows(JSONException.class, () -> new CurriculumRepository(totals.toString(), modules, units));
    }
}
