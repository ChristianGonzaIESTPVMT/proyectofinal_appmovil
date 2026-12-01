package pe.edu.iestpvillamaria.villasalud.ui.common;

import android.content.Intent;
import android.view.View;
import android.widget.ListView;

import androidx.core.view.ViewCompat;

import org.json.JSONException;

import java.io.IOException;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.data.CurriculumRepository;
import pe.edu.iestpvillamaria.villasalud.ui.competencias.CompetenciasActivity;
import pe.edu.iestpvillamaria.villasalud.ui.competencias.FichaUnidadActivity;
import pe.edu.iestpvillamaria.villasalud.ui.competencias.ModuloProfesionalActivity;
import pe.edu.iestpvillamaria.villasalud.ui.competencias.RutaFormativaActivity;

/** Solo comparte carga, estados de error y apertura de pantallas informativas de H2. */
public abstract class CurriculumActivity extends BaseActivity {
    protected CurriculumRepository content;

    protected boolean loadContent() {
        try {
            content = new CurriculumRepository(this);
            return true;
        } catch (IOException | JSONException | IllegalArgumentException exception) {
            showContentError(false);
            return false;
        }
    }

    protected void showContentError(boolean invalidId) {
        showScreen(R.layout.activity_content_error);
        setTitle(R.string.content_unavailable);
        setText(R.id.content_error_message, invalidId
                ? R.string.content_invalid_id : R.string.content_load_error);
        View retry = findViewById(R.id.content_retry_button);
        retry.setVisibility(invalidId ? View.GONE : View.VISIBLE);
        retry.setOnClickListener(view -> recreate());
        View catalog = findViewById(R.id.content_catalog_button);
        catalog.setVisibility(this instanceof CompetenciasActivity ? View.GONE : View.VISIBLE);
        catalog.setOnClickListener(view -> {
            startActivity(new Intent(this, CompetenciasActivity.class)
                    .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP));
            finish();
        });
    }

    /** ListView tiene una cabecera desplazable, sin otra lista ni ScrollView alrededor. */
    protected ListView showListScreen(int headerLayout) {
        showScreen(R.layout.activity_curriculum_list);
        ListView list = findViewById(R.id.curriculum_list);
        View header = getLayoutInflater().inflate(headerLayout, list, false);
        list.addHeaderView(header, null, false);
        View back = header.findViewById(R.id.back_button);
        if (back != null) back.setOnClickListener(view -> finish());
        View heading = header.findViewById(R.id.screen_heading);
        if (heading != null) ViewCompat.setAccessibilityHeading(heading, true);
        return list;
    }

    protected void openProfessionalModule(String id) {
        startActivity(new Intent(this, ModuloProfesionalActivity.class)
                .putExtra(ModuloProfesionalActivity.EXTRA_MODULE_ID, id));
    }

    protected void openUnit(String id) {
        startActivity(new Intent(this, FichaUnidadActivity.class)
                .putExtra(FichaUnidadActivity.EXTRA_UNIT_ID, id));
    }

    protected void openRoute(int semester) {
        startActivity(new Intent(this, RutaFormativaActivity.class)
                .putExtra(RutaFormativaActivity.EXTRA_SEMESTER, semester));
    }

    @Override protected int getNavigationId() { return R.id.nav_explore; }
    @Override protected boolean isDetailScreen() { return true; }
}
