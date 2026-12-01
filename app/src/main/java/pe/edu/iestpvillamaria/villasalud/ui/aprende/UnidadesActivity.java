package pe.edu.iestpvillamaria.villasalud.ui.aprende;

import android.os.Bundle;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.ui.common.PendingActivity;

public class UnidadesActivity extends PendingActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showPending(R.string.units_title, R.string.units_description,
                R.string.units_planned, R.string.hito_3,
                R.drawable.ic_book, R.color.module_learn);
    }

    @Override
    protected int getNavigationId() {
        return R.id.nav_learn;
    }
}
