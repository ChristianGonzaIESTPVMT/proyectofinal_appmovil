package pe.edu.iestpvillamaria.villasalud.ui.competencias;

import android.os.Bundle;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.models.CurriculumUnit;
import pe.edu.iestpvillamaria.villasalud.models.ProfessionalModule;
import pe.edu.iestpvillamaria.villasalud.ui.common.CurriculumActivity;
import pe.edu.iestpvillamaria.villasalud.ui.common.CurriculumUi;

/** Una sola Activity abre las 24 fichas mediante un identificador, sin duplicar layouts. */
public class FichaUnidadActivity extends CurriculumActivity {
    public static final String EXTRA_UNIT_ID = "curriculum_unit_id";

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!loadContent()) return;
        CurriculumUnit unit = content.catalog.findUnit(getIntent().getStringExtra(EXTRA_UNIT_ID));
        if (unit == null) { showContentError(true); return; }
        ProfessionalModule module = content.catalog.findModule(unit.moduleId);
        showScreen(R.layout.activity_curriculum_unit);
        setTitle(unit.title);
        setText(R.id.screen_heading, unit.title);
        setText(R.id.unit_parent_module, getString(R.string.unit_module, module.title));
        setText(R.id.unit_metrics, getString(R.string.unit_metrics,
                CurriculumUi.semesterNumber(this, unit.semester),
                CurriculumUi.count(this, R.plurals.credit_count, unit.credits),
                CurriculumUi.count(this, R.plurals.hour_count, unit.hours)));
        setText(R.id.unit_introduction, unit.introduction);
        setText(R.id.unit_topics, CurriculumUi.bullets(this, unit.topics));
        setText(R.id.unit_importance, unit.importance);
        setText(R.id.unit_source, unit.source);
        findViewById(R.id.unit_route_button).setOnClickListener(view -> openRoute(unit.semester));
    }
}
