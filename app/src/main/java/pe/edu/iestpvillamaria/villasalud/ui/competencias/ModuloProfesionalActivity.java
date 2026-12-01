package pe.edu.iestpvillamaria.villasalud.ui.competencias;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.adapters.CurriculumUnitAdapter;
import pe.edu.iestpvillamaria.villasalud.models.CurriculumUnit;
import pe.edu.iestpvillamaria.villasalud.models.ProfessionalModule;
import pe.edu.iestpvillamaria.villasalud.ui.common.CurriculumActivity;
import pe.edu.iestpvillamaria.villasalud.ui.common.CurriculumUi;

public class ModuloProfesionalActivity extends CurriculumActivity {
    public static final String EXTRA_MODULE_ID = "professional_module_id";

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!loadContent()) return;
        ProfessionalModule module = content.catalog.findModule(getIntent().getStringExtra(EXTRA_MODULE_ID));
        if (module == null) { showContentError(true); return; }
        ListView list = showListScreen(R.layout.header_professional_module);
        setTitle(module.title);
        setText(R.id.screen_heading, module.title);
        setText(R.id.professional_module_code, getString(R.string.module_code, module.number));
        ((TextView) findViewById(R.id.professional_module_code)).setTextColor(getColor(CurriculumUi.moduleColor(module)));
        setText(R.id.professional_module_summary, module.summary);
        setText(R.id.professional_module_metrics, getString(R.string.module_metrics,
                CurriculumUi.semesterNumber(this, module.firstSemester),
                CurriculumUi.semesterNumber(this, module.lastSemester),
                CurriculumUi.count(this, R.plurals.credit_count, module.credits),
                CurriculumUi.count(this, R.plurals.hour_count, module.hours),
                CurriculumUi.count(this, R.plurals.unit_count, content.catalog.unitsForModule(module.id).size())));
        setText(R.id.professional_module_activities, CurriculumUi.bullets(this, module.formativeActivities));
        setText(R.id.professional_module_source, module.source);
        findViewById(R.id.module_route_button).setOnClickListener(view -> openRoute(module.firstSemester));
        list.setAdapter(new CurriculumUnitAdapter(this, content.catalog.unitsForModule(module.id)));
        list.setOnItemClickListener((parent, view, position, id) -> {
            Object item = parent.getItemAtPosition(position);
            if (item instanceof CurriculumUnit) openUnit(((CurriculumUnit) item).id);
        });
    }
}
