package pe.edu.iestpvillamaria.villasalud.ui.common;

import android.app.Activity;
import android.content.Intent;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.ui.inicio.InicioActivity;
import pe.edu.iestpvillamaria.villasalud.ui.inicio.ExploraActivity;
import pe.edu.iestpvillamaria.villasalud.ui.aprende.AprendeActivity;
import pe.edu.iestpvillamaria.villasalud.ui.progreso.ProgresoActivity;

/** Inicio es la raíz: cambiar una pestaña limpia su recorrido anterior con CLEAR_TOP. */
public final class Navigation {
    public static final String EXTRA_DESTINATION = "primary_destination";
    public static final String EXTRA_SECTION = "navigation_section";

    private Navigation() { }

    public static void openPrimary(Activity source, int destination) {
        if (source instanceof InicioActivity) {
            openFromHome(source, destination);
            return;
        }
        Intent intent = new Intent(source, InicioActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        intent.putExtra(EXTRA_DESTINATION, destination);
        source.startActivity(intent);
        source.finish();
    }

    /** Solo Inicio llama a este método; deja una sola Activity principal encima de la raíz. */
    public static void openFromHome(Activity home, int destination) {
        Class<?> target;
        if (destination == R.id.nav_explore) target = ExploraActivity.class;
        else if (destination == R.id.nav_learn) target = AprendeActivity.class;
        else if (destination == R.id.nav_progress) target = ProgresoActivity.class;
        else return;
        home.startActivity(new Intent(home, target)
                .addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP));
    }
}
