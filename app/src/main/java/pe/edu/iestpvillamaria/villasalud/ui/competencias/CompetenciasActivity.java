package pe.edu.iestpvillamaria.villasalud.ui.competencias;

import android.os.Bundle;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.ui.common.PendingActivity;

public class CompetenciasActivity extends PendingActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showPending(R.string.competencies_title, R.string.competencies_description,
                R.string.competencies_planned, R.string.hito_2,
                R.drawable.ic_competencies, R.color.module_competencies);
    }

    @Override
    protected int getNavigationId() {
        return R.id.nav_explore;
    }
}
