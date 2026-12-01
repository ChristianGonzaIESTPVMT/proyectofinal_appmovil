package pe.edu.iestpvillamaria.villasalud.data;
import android.content.Context;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import pe.edu.iestpvillamaria.villasalud.models.*;

/** JSON local con org.json del SDK; referencias se resuelven por ID sin duplicarlas en cada lección. */
public final class LearningRepository {
    public final LearningCatalog catalog;
    public final CurriculumCatalog curriculum;
    public LearningRepository(Context context) throws IOException,JSONException {
        this(CurriculumRepository.readAsset(context,"learning_units.json"),
                CurriculumRepository.readAsset(context,"learning_lessons.json"),new CurriculumRepository(context).catalog);
    }
    public LearningRepository(String unitsJson,String lessonsJson,CurriculumCatalog curriculum) throws JSONException {
        this.curriculum=curriculum;
        JSONObject uf=new JSONObject(unitsJson), lf=new JSONObject(lessonsJson);
        if(uf.getInt("content_version")!=1 || lf.getInt("content_version")!=1) throw new JSONException("Versión no compatible");
        List<LearningUnit> units=new ArrayList<>(); List<LearningLesson> lessons=new ArrayList<>();
        List<LearningReference> references=new ArrayList<>();
        JSONArray rows=uf.getJSONArray("units");
        for(int i=0;i<rows.length();i++) {
            JSONObject r=rows.getJSONObject(i); checkVisual(r);
            units.add(new LearningUnit(r.getString("id"),r.getInt("number"),r.getString("title"),
                    r.getString("introduction"),strings(r,"objectives"),strings(r,"curriculum_ids"),r.getString("icon")));
        }
        rows=lf.getJSONArray("references");
        for(int i=0;i<rows.length();i++) {
            JSONObject r=rows.getJSONObject(i);
            references.add(new LearningReference(r.getString("id"),r.getString("title"),r.getString("organization"),r.getString("url"),r.getString("consulted_on")));
        }
        rows=lf.getJSONArray("lessons");
        for(int i=0;i<rows.length();i++) {
            JSONObject r=rows.getJSONObject(i); checkVisual(r);
            JSONArray sections=r.getJSONArray("sections"); List<LearningLesson.Section> body=new ArrayList<>();
            for(int j=0;j<sections.length();j++) {
                JSONObject s=sections.getJSONObject(j); body.add(new LearningLesson.Section(s.getString("title"),s.getString("text")));
            }
            lessons.add(new LearningLesson(r.getString("id"),r.getString("unit_id"),r.getInt("order"),r.getString("title"),
                    r.getString("objective"),r.getString("introduction"),strings(r,"fundamentals"),body,r.getString("example"),
                    strings(r,"key_concepts"),r.getString("summary"),strings(r,"reference_ids"),r.getString("validation_status")));
        }
        Set<String> curriculumIds=new HashSet<>(); for(CurriculumUnit u:curriculum.units) curriculumIds.add(u.id);
        catalog=new LearningCatalog(units,lessons,references,curriculumIds);
    }
    private static void checkVisual(JSONObject row) throws JSONException {
        if(!row.has("visual_asset") || !row.isNull("visual_asset")) throw new JSONException("Recurso visual pendiente de revisión");
    }
    private static List<String> strings(JSONObject row,String key) throws JSONException {
        JSONArray values=row.getJSONArray(key); List<String> result=new ArrayList<>();
        for(int i=0;i<values.length();i++) result.add(values.getString(i)); return result;
    }
}
