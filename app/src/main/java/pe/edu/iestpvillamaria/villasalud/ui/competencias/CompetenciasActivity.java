package pe.edu.iestpvillamaria.villasalud.ui.competencias;

import android.os.Bundle;
import android.widget.ListView;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.adapters.ProfessionalModuleAdapter;
import pe.edu.iestpvillamaria.villasalud.models.ProfessionalModule;
import pe.edu.iestpvillamaria.villasalud.ui.common.CurriculumActivity;
import pe.edu.iestpvillamaria.villasalud.ui.common.CurriculumUi;

public class CompetenciasActivity extends CurriculumActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!loadContent()) return;
        ListView list = showListScreen(R.layout.header_catalog);
        setTitle(R.string.competencies_title);
        setText(R.id.catalog_totals, getString(R.string.catalog_totals,
                CurriculumUi.count(this, R.plurals.module_count, content.catalog.modules.size()),
                CurriculumUi.count(this, R.plurals.semester_count, content.institution.semesterCount),
                CurriculumUi.count(this, R.plurals.unit_count, content.catalog.units.size())));
        findViewById(R.id.catalog_route_button).setOnClickListener(view -> openRoute(1));
        list.setAdapter(new ProfessionalModuleAdapter(this, content.catalog));
        list.setOnItemClickListener((parent, view, position, id) -> {
            Object item = parent.getItemAtPosition(position);
            if (item instanceof ProfessionalModule) openProfessionalModule(((ProfessionalModule) item).id);
        });
    }
}
