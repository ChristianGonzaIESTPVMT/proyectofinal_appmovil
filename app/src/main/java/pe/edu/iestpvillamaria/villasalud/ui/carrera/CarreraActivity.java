package pe.edu.iestpvillamaria.villasalud.ui.carrera;

import android.os.Bundle;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.ui.common.PendingActivity;

public class CarreraActivity extends PendingActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showPending(R.string.career_title, R.string.career_description,
                R.string.career_planned, R.string.hito_2,
                R.drawable.ic_career, R.color.brand_blue);
    }

    @Override
    protected int getNavigationId() {
        return R.id.nav_explore;
    }
}
