package pe.edu.iestpvillamaria.villasalud.ui.carrera;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.models.InstitutionalInfo;
import pe.edu.iestpvillamaria.villasalud.ui.common.CurriculumActivity;
import pe.edu.iestpvillamaria.villasalud.ui.common.CurriculumUi;
import pe.edu.iestpvillamaria.villasalud.ui.common.Navigation;
import pe.edu.iestpvillamaria.villasalud.ui.competencias.CompetenciasActivity;

public class CarreraActivity extends CurriculumActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!loadContent()) return;
        showScreen(R.layout.activity_career);
        setTitle(R.string.career_title);
        InstitutionalInfo info = content.institution;
        setText(R.id.career_program, info.program);
        setText(R.id.career_institution, info.institution);
        setText(R.id.career_description, info.description);
        setText(R.id.career_duration_value, getString(R.string.career_duration_value,
                CurriculumUi.count(this, R.plurals.year_count, info.durationYears),
                CurriculumUi.count(this, R.plurals.semester_count, info.semesterCount)));
        setText(R.id.career_qualification_value, info.qualification);
        setText(R.id.career_training_profile, CurriculumUi.bullets(this, info.trainingProfile));
        setText(R.id.career_fields, CurriculumUi.bullets(this, info.careerFields));
        setText(R.id.career_curriculum_summary, getString(R.string.curriculum_summary,
                CurriculumUi.count(this, R.plurals.credit_count, info.totalCredits),
                CurriculumUi.count(this, R.plurals.hour_count, info.totalHours),
                CurriculumUi.count(this, R.plurals.credit_count, info.specificCredits),
                CurriculumUi.count(this, R.plurals.hour_count, info.specificHours),
                CurriculumUi.count(this, R.plurals.hour_count, info.transversalHours)));
        setText(R.id.career_historical_references, CurriculumUi.bullets(this, info.historicalReferences));
        setText(R.id.career_address, getString(R.string.contact_address, info.address));
        setText(R.id.career_phone, getString(R.string.contact_phone, info.phone));
        setText(R.id.career_day, getString(R.string.contact_day, info.daySchedule));
        setText(R.id.career_night, getString(R.string.contact_night, info.nightSchedule));
        setText(R.id.career_sources, info.institutionalSource + "\n\n" + info.curriculumSource
                + "\n" + info.curriculumStatus);
        findViewById(R.id.career_catalog_button).setOnClickListener(view -> openModule(CompetenciasActivity.class));
        findViewById(R.id.career_route_button).setOnClickListener(view -> openRoute(1));
        findViewById(R.id.career_learn_button).setOnClickListener(view -> Navigation.openPrimary(this, R.id.nav_learn));
        findViewById(R.id.official_page_button).setOnClickListener(view -> openOfficialPage(info.officialUrl));
    }

    private void openOfficialPage(String url) {
        Uri address = Uri.parse(url);
        if (!"https".equals(address.getScheme()) || !"iestpvillamaria.edu.pe".equals(address.getHost())) {
            Toast.makeText(this, R.string.content_load_error, Toast.LENGTH_LONG).show();
            return;
        }
        try {
            // Se abre un navegador externo solo cuando el usuario pulsa el botón.
            startActivity(new Intent(Intent.ACTION_VIEW, address));
        } catch (ActivityNotFoundException exception) {
            Toast.makeText(this, R.string.no_browser, Toast.LENGTH_LONG).show();
        }
    }
}
