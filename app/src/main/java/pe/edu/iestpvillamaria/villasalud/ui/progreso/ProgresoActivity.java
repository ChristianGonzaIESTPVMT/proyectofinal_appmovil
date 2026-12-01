package pe.edu.iestpvillamaria.villasalud.ui.progreso;

import android.os.Bundle;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.ui.common.BaseActivity;
import pe.edu.iestpvillamaria.villasalud.ui.common.Navigation;

public class ProgresoActivity extends BaseActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showScreen(R.layout.activity_progress);
        setTitle(R.string.progress_title);
        // H1 no crea registros de avance: se muestra un estado inicial sin porcentajes inventados.
        findViewById(R.id.progress_learn_button).setOnClickListener(view ->
                Navigation.openPrimary(this, R.id.nav_learn));
    }

    @Override
    protected int getNavigationId() { return R.id.nav_progress; }
}
