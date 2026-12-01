package pe.edu.iestpvillamaria.villasalud.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.core.view.ViewCompat;

import java.util.ArrayList;
import java.util.List;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.models.CurriculumUnit;
import pe.edu.iestpvillamaria.villasalud.ui.common.CurriculumUi;

/** Compartido por el detalle de módulo y la ruta de seis semestres. */
public final class CurriculumUnitAdapter extends ArrayAdapter<CurriculumUnit> {
    public CurriculumUnitAdapter(Context context, List<CurriculumUnit> units) {
        // Copia modificable: Spinner puede filtrar la lista sin cambiar el catálogo original.
        super(context, R.layout.item_curriculum_unit, new ArrayList<>(units));
    }

    @Override public View getView(int position, View convertView, ViewGroup parent) {
        View row = convertView;
        if (row == null) row = LayoutInflater.from(getContext())
                .inflate(R.layout.item_curriculum_unit, parent, false);
        CurriculumUnit unit = getItem(position);
        ((TextView) row.findViewById(R.id.row_unit_title)).setText(unit.title);
        ((TextView) row.findViewById(R.id.row_unit_metrics)).setText(getContext().getString(
                R.string.unit_metrics, CurriculumUi.semesterNumber(getContext(), unit.semester),
                CurriculumUi.count(getContext(), R.plurals.credit_count, unit.credits),
                CurriculumUi.count(getContext(), R.plurals.hour_count, unit.hours)));
        ViewCompat.setScreenReaderFocusable(row, true);
        return row;
    }
}
