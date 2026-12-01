package pe.edu.iestpvillamaria.villasalud.ui.common;

import android.content.Context;

import java.util.List;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.models.ProfessionalModule;

/** Formatos visuales pequeños; el contenido permanece en JSON. */
public final class CurriculumUi {
    private CurriculumUi() { }

    public static String count(Context context, int plural, int quantity) {
        return context.getResources().getQuantityString(plural, quantity, quantity);
    }

    public static String semesterNumber(Context context, int semester) {
        return context.getResources().getStringArray(R.array.semester_numbers)[semester - 1];
    }

    public static String bullets(Context context, List<String> values) {
        StringBuilder result = new StringBuilder();
        for (String value : values) {
            if (result.length() > 0) result.append("\n\n");
            result.append(context.getString(R.string.content_bullet, value));
        }
        return result.toString();
    }

    public static int moduleColor(ProfessionalModule module) {
        switch (module.number) {
            case 1: return R.color.brand_blue;
            case 2: return R.color.brand_deep_teal;
            default: return R.color.module_activities;
        }
    }

    public static int moduleBackground(ProfessionalModule module) {
        switch (module.number) {
            case 1: return R.color.blue_light;
            case 2: return R.color.teal_light;
            default: return R.color.purple_light;
        }
    }
}
