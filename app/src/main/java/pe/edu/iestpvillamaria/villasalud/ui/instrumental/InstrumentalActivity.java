package pe.edu.iestpvillamaria.villasalud.ui.instrumental;

import android.os.Bundle;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.ui.common.PendingActivity;
import pe.edu.iestpvillamaria.villasalud.ui.common.Navigation;

public class InstrumentalActivity extends PendingActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showPending(R.string.instruments_title, R.string.instruments_description,
                R.string.instruments_planned, R.string.hito_4,
                R.drawable.ic_instruments, R.color.module_instruments);
    }

    @Override
    protected int getNavigationId() {
        // Instrumental comparte contenido entre ambas rutas; conserva el origen.
        int origin = getIntent().getIntExtra(Navigation.EXTRA_SECTION, R.id.nav_explore);
        return origin == R.id.nav_learn ? R.id.nav_learn : R.id.nav_explore;
    }
}
