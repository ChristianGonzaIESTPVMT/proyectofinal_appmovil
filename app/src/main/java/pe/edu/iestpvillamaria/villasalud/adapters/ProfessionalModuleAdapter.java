package pe.edu.iestpvillamaria.villasalud.adapters;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.core.view.ViewCompat;

import java.util.List;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.models.CurriculumCatalog;
import pe.edu.iestpvillamaria.villasalud.models.ProfessionalModule;
import pe.edu.iestpvillamaria.villasalud.ui.common.CurriculumUi;

/** ArrayAdapter del sílabo: convierte los tres modelos en tarjetas XML reutilizables. */
public final class ProfessionalModuleAdapter extends ArrayAdapter<ProfessionalModule> {
    private final CurriculumCatalog catalog;

    public ProfessionalModuleAdapter(Context context, CurriculumCatalog catalog) {
        super(context, R.layout.item_professional_module, catalog.modules);
        this.catalog = catalog;
    }

    @Override public View getView(int position, View convertView, ViewGroup parent) {
        View row = convertView;
        if (row == null) row = LayoutInflater.from(getContext())
                .inflate(R.layout.item_professional_module, parent, false);
        ProfessionalModule module = getItem(position);
        TextView code = row.findViewById(R.id.row_module_code);
        code.setText(getContext().getString(R.string.module_code, module.number));
        code.setTextColor(getContext().getColor(CurriculumUi.moduleColor(module)));
        ((TextView) row.findViewById(R.id.row_module_title)).setText(module.title);
        ((TextView) row.findViewById(R.id.row_module_summary)).setText(module.summary);
        ((TextView) row.findViewById(R.id.row_module_metrics)).setText(getContext().getString(
                R.string.module_metrics, CurriculumUi.semesterNumber(getContext(), module.firstSemester),
                CurriculumUi.semesterNumber(getContext(), module.lastSemester),
                CurriculumUi.count(getContext(), R.plurals.credit_count, module.credits),
                CurriculumUi.count(getContext(), R.plurals.hour_count, module.hours),
                CurriculumUi.count(getContext(), R.plurals.unit_count, catalog.unitsForModule(module.id).size())));
        row.findViewById(R.id.row_module_card).setBackgroundTintList(ColorStateList.valueOf(
                getContext().getColor(CurriculumUi.moduleBackground(module))));
        ViewCompat.setScreenReaderFocusable(row, true);
        return row;
    }
}
