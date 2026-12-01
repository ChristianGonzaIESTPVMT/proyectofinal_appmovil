package pe.edu.iestpvillamaria.villasalud.ui.common;

import android.widget.ImageView;

import pe.edu.iestpvillamaria.villasalud.R;

/** Pantalla honesta de contenido futuro, compartida sin Fragments ni navegación avanzada. */
public abstract class PendingActivity extends BaseActivity {
    protected void showPending(int title, int description, int planned, int milestone,
                               int icon, int color) {
        showScreen(R.layout.activity_pending);
        setTitle(title);
        setText(R.id.module_title, title);
        setText(R.id.module_description, description);
        setText(R.id.module_planned, planned);
        setText(R.id.module_milestone, milestone);
        ImageView image = findViewById(R.id.module_icon);
        image.setImageResource(icon);
        image.setColorFilter(getColor(color));
    }

    @Override
    protected boolean isDetailScreen() { return true; }
}
