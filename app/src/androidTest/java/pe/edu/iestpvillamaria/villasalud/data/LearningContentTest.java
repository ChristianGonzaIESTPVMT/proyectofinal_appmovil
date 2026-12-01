package pe.edu.iestpvillamaria.villasalud.data;
import android.content.Context;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;
import org.json.*;
import org.junit.*;
import org.junit.runner.RunWith;
import pe.edu.iestpvillamaria.villasalud.models.*;
import static org.junit.Assert.*;
@RunWith(AndroidJUnit4.class)
public class LearningContentTest {
    private Context context;
    @Before public void setup() { context=InstrumentationRegistry.getInstrumentation().getTargetContext(); }
    @Test public void loadsAllRealAssetsAndValidReferencesWithoutNetwork() throws Exception {
        LearningRepository r=new LearningRepository(context); assertEquals(8,r.catalog.units.size()); assertEquals(24,r.catalog.lessons.size());
        for(LearningUnit u:r.catalog.units) {
            assertEquals(3,r.catalog.lessonsFor(u.id).size());
            for(String id:u.curriculumIds) assertNotNull(r.curriculum.findUnit(id));
        }
        for(LearningLesson l:r.catalog.lessons) {
            assertEquals(LearningLesson.PENDING_REVIEW,l.validationStatus); assertTrue(l.sections.size()>=2);
            assertFalse(l.summary.isEmpty()); for(String id:l.referenceIds) assertNotNull(r.catalog.findReference(id));
        }
        assertEquals(0,r.catalog.unitsForCurriculum("ud_muestras_biologicas").size());
    }
    @Test public void rejectsMalformedAssetsMissingFieldsAndFutureVersions() throws Exception {
        String units=CurriculumRepository.readAsset(context,"learning_units.json");
        String lessons=CurriculumRepository.readAsset(context,"learning_lessons.json");
        CurriculumCatalog curriculum=new CurriculumRepository(context).catalog;
        assertThrows(JSONException.class,()->new LearningRepository("{",lessons,curriculum));
        JSONObject missing=new JSONObject(lessons); missing.getJSONArray("lessons").getJSONObject(0).remove("objective");
        assertThrows(JSONException.class,()->new LearningRepository(units,missing.toString(),curriculum));
        JSONObject version=new JSONObject(units); version.put("content_version",2);
        assertThrows(JSONException.class,()->new LearningRepository(version.toString(),lessons,curriculum));
        JSONObject invalid=new JSONObject(units); invalid.getJSONArray("units").getJSONObject(0).getJSONArray("curriculum_ids").put(0,"unknown");
        assertThrows(IllegalArgumentException.class,()->new LearningRepository(invalid.toString(),lessons,curriculum));
    }
}
