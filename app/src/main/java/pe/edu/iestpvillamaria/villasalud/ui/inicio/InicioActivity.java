package pe.edu.iestpvillamaria.villasalud.ui.inicio;
import pe.edu.iestpvillamaria.villasalud.ui.aprende.LearningUi;

import android.content.Intent;
import android.os.Bundle;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.ui.common.BaseActivity;
import pe.edu.iestpvillamaria.villasalud.ui.common.Navigation;

public class InicioActivity extends BaseActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showScreen(R.layout.activity_home);
        setTitle(R.string.nav_home);
        findViewById(R.id.discover_button).setOnClickListener(view ->
                Navigation.openPrimary(this, R.id.nav_explore));
        findViewById(R.id.learn_button).setOnClickListener(view ->
                Navigation.openPrimary(this, R.id.nav_learn));
        if (savedInstanceState == null) handleDestination(getIntent());
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        // Se procesa el nuevo destino sin sustituir el Intent de lanzamiento de la raíz.
        handleDestination(intent);
    }

    private void handleDestination(Intent intent) {
        int destination = intent.getIntExtra(Navigation.EXTRA_DESTINATION, R.id.nav_home);
        // Consumir el dato evita repetir la navegación después de rotar la pantalla.
        intent.removeExtra(Navigation.EXTRA_DESTINATION);
        Navigation.openFromHome(this, destination);
    }

    @Override protected void onResume() {
        super.onResume();
        LearningUi.refreshContinue(findViewById(R.id.screen_root));
    }

    @Override
    protected int getNavigationId() { return R.id.nav_home; }
}
