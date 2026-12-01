package pe.edu.iestpvillamaria.villasalud.ui.actividades;

import android.os.Bundle;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.ui.common.PendingActivity;

public class ActividadesActivity extends PendingActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showPending(R.string.activities_title, R.string.activities_description,
                R.string.activities_planned, R.string.hito_5,
                R.drawable.ic_activities, R.color.module_activities);
    }

    @Override
    protected int getNavigationId() {
        return R.id.nav_learn;
    }
}
