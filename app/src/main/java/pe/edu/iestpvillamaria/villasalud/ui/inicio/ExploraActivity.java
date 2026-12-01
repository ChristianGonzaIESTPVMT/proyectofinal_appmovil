package pe.edu.iestpvillamaria.villasalud.ui.inicio;

import android.os.Bundle;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.ui.carrera.CarreraActivity;
import pe.edu.iestpvillamaria.villasalud.ui.common.BaseActivity;
import pe.edu.iestpvillamaria.villasalud.ui.common.Navigation;
import pe.edu.iestpvillamaria.villasalud.ui.competencias.CompetenciasActivity;
import pe.edu.iestpvillamaria.villasalud.ui.instrumental.InstrumentalActivity;

public class ExploraActivity extends BaseActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showScreen(R.layout.activity_dashboard);
        setTitle(R.string.nav_explore);
        setText(R.id.dashboard_title, R.string.explore_title);
        setText(R.id.dashboard_intro, R.string.explore_intro);
        setText(R.id.dashboard_section, R.string.discover_section);
        addCard(R.string.career_title, R.string.career_description,
                R.drawable.ic_career, R.color.brand_blue, () -> openModule(CarreraActivity.class));
        addCard(R.string.competencies_card_title, R.string.competencies_description,
                R.drawable.ic_competencies, R.color.module_competencies,
                () -> openModule(CompetenciasActivity.class));
        addCard(R.string.instruments_title, R.string.instruments_description,
                R.drawable.ic_instruments, R.color.module_instruments,
                () -> openModule(InstrumentalActivity.class));
        addCard(R.string.start_learning, R.string.start_learning_description,
                R.drawable.ic_book, R.color.module_learn,
                () -> Navigation.openPrimary(this, R.id.nav_learn));
    }

    @Override
    protected int getNavigationId() { return R.id.nav_explore; }
}
