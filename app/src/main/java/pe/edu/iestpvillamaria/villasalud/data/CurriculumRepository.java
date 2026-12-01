package pe.edu.iestpvillamaria.villasalud.data;

import android.content.Context;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import pe.edu.iestpvillamaria.villasalud.models.CurriculumCatalog;
import pe.edu.iestpvillamaria.villasalud.models.CurriculumUnit;
import pe.edu.iestpvillamaria.villasalud.models.InstitutionalInfo;
import pe.edu.iestpvillamaria.villasalud.models.ProfessionalModule;

/** Carga tres JSON locales con org.json del SDK. No usa red, SQLite ni perfiles. */
public final class CurriculumRepository {
    public final InstitutionalInfo institution;
    public final CurriculumCatalog catalog;

    public CurriculumRepository(Context context) throws IOException, JSONException {
        this(readAsset(context, "institutional_info.json"),
                readAsset(context, "professional_modules.json"),
                readAsset(context, "curriculum_units.json"));
    }

    /** Separar lectura y análisis permite comprobar archivos inválidos en instrumentación. */
    public CurriculumRepository(String institutionJson, String modulesJson, String unitsJson)
            throws JSONException {
        JSONObject info = new JSONObject(institutionJson);
        JSONObject moduleFile = new JSONObject(modulesJson);
        JSONObject unitFile = new JSONObject(unitsJson);
        if (info.getInt("content_version") != 1 || moduleFile.getInt("content_version") != 1
                || unitFile.getInt("content_version") != 1) throw new JSONException("Versión no compatible");
        institution = new InstitutionalInfo(info.getString("institution"), info.getString("program"),
                info.getString("qualification"), info.getString("description"), info.getString("address"),
                info.getString("phone"), info.getString("day_schedule"), info.getString("night_schedule"),
                info.getString("official_url"), info.getString("institutional_source"),
                info.getString("curriculum_source"), info.getString("curriculum_status"),
                strings(info.getJSONArray("training_profile")), strings(info.getJSONArray("career_fields")),
                strings(info.getJSONArray("historical_references")), info.getInt("duration_years"),
                info.getInt("semester_count"), info.getInt("total_credits"), info.getInt("total_hours"),
                info.getInt("specific_credits"), info.getInt("specific_hours"), info.getInt("transversal_hours"));
        // La galería aún no tiene recursos autorizados. No aceptar imágenes silenciosamente.
        if (!info.getString("gallery_status").equals("pending")
                || info.getJSONArray("gallery_images").length() != 0) {
            throw new JSONException("Recursos de galería pendientes de integración");
        }
        List<ProfessionalModule> modules = new ArrayList<>();
        JSONArray moduleArray = moduleFile.getJSONArray("modules");
        for (int i = 0; i < moduleArray.length(); i++) {
            JSONObject row = moduleArray.getJSONObject(i);
            modules.add(new ProfessionalModule(row.getString("id"), row.getInt("number"),
                    row.getString("title"), row.getInt("first_semester"), row.getInt("last_semester"),
                    row.getInt("credits"), row.getInt("hours"), row.getString("summary"),
                    strings(row.getJSONArray("formative_activities")), row.getString("source")));
        }
        List<CurriculumUnit> units = new ArrayList<>();
        JSONArray unitArray = unitFile.getJSONArray("units");
        for (int i = 0; i < unitArray.length(); i++) {
            JSONObject row = unitArray.getJSONObject(i);
            if (!row.getString("validation_status").equals("referential_pending_review")
                    || !row.isNull("visual_asset")) throw new JSONException("Revisar validación y recursos de la ficha");
            units.add(new CurriculumUnit(row.getString("id"), row.getString("module_id"),
                    row.getInt("semester"), row.getString("title"), row.getInt("credits"),
                    row.getInt("hours"), row.getString("introduction"), strings(row.getJSONArray("topics")),
                    row.getString("importance"), row.getString("source")));
        }
        catalog = new CurriculumCatalog(modules, units);
        int credits = 0;
        int hours = 0;
        for (ProfessionalModule module : modules) {
            credits += module.credits;
            hours += module.hours;
        }
        if (modules.size() != 3 || units.size() != 24 || institution.semesterCount != 6
                || institution.durationYears != 3 || credits != institution.specificCredits
                || hours != institution.specificHours
                || institution.totalHours != hours + institution.transversalHours
                || institution.totalCredits < credits) throw new JSONException("Totales inconsistentes");
    }

    public static String readAsset(Context context, String filename) throws IOException {
        StringBuilder text = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                context.getAssets().open("content/" + filename), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) text.append(line).append('\n');
        }
        return text.toString();
    }

    private static List<String> strings(JSONArray array) throws JSONException {
        List<String> values = new ArrayList<>();
        for (int i = 0; i < array.length(); i++) {
            String value = array.getString(i).trim();
            if (value.isEmpty()) throw new JSONException("Texto vacío");
            values.add(value);
        }
        return values;
    }
}
