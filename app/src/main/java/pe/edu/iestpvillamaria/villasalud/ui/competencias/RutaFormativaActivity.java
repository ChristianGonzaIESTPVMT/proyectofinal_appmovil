package pe.edu.iestpvillamaria.villasalud.ui.competencias;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Spinner;

import java.util.ArrayList;
import java.util.List;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.adapters.CurriculumUnitAdapter;
import pe.edu.iestpvillamaria.villasalud.models.CurriculumUnit;
import pe.edu.iestpvillamaria.villasalud.models.ProfessionalModule;
import pe.edu.iestpvillamaria.villasalud.ui.common.CurriculumActivity;
import pe.edu.iestpvillamaria.villasalud.ui.common.CurriculumUi;

public class RutaFormativaActivity extends CurriculumActivity {
    public static final String EXTRA_SEMESTER = "curriculum_semester";
    private static final String STATE_SEMESTER = "selected_semester";
    private CurriculumUnitAdapter adapter;
    private int selectedSemester = 1;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!loadContent()) return;
        ListView list = showListScreen(R.layout.header_curriculum_route);
        setTitle(R.string.route_title);
        selectedSemester = savedInstanceState == null ? getIntent().getIntExtra(EXTRA_SEMESTER, 1)
                : savedInstanceState.getInt(STATE_SEMESTER, 1);
        if (selectedSemester < 1 || selectedSemester > 6) selectedSemester = 1;
        adapter = new CurriculumUnitAdapter(this, content.catalog.unitsForSemester(selectedSemester));
        list.setAdapter(adapter);
        list.setOnItemClickListener((parent, view, position, id) -> {
            Object item = parent.getItemAtPosition(position);
            if (item instanceof CurriculumUnit) openUnit(((CurriculumUnit) item).id);
        });
        Spinner spinner = findViewById(R.id.semester_spinner);
        List<String> labels = new ArrayList<>();
        for (int semester = 1; semester <= 6; semester++) {
            labels.add(getString(R.string.semester_name, CurriculumUi.semesterNumber(this, semester)));
        }
        ArrayAdapter<String> semesters = new ArrayAdapter<>(this, R.layout.item_semester, labels);
        semesters.setDropDownViewResource(R.layout.item_semester);
        spinner.setAdapter(semesters);
        spinner.setSelection(selectedSemester - 1);
        showSemester(selectedSemester);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                showSemester(position + 1);
            }
            @Override public void onNothingSelected(AdapterView<?> parent) { }
        });
    }

    private void showSemester(int semester) {
        selectedSemester = semester;
        List<CurriculumUnit> units = content.catalog.unitsForSemester(semester);
        ProfessionalModule module = content.catalog.findModule(units.get(0).moduleId);
        setText(R.id.route_module_title, getString(R.string.semester_module, module.title));
        setText(R.id.route_unit_count, getString(R.string.route_count, CurriculumUi.count(this, R.plurals.unit_count, units.size())));
        adapter.clear();
        adapter.addAll(units);
        adapter.notifyDataSetChanged();
    }

    @Override protected void onSaveInstanceState(Bundle outState) {
        outState.putInt(STATE_SEMESTER, selectedSemester);
        super.onSaveInstanceState(outState);
    }
}
