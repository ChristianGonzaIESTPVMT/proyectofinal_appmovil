package pe.edu.iestpvillamaria.villasalud.ui.common;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import pe.edu.iestpvillamaria.villasalud.R;

/** Reutiliza únicamente la estructura XML, los márgenes y las acciones de navegación. */
public abstract class BaseActivity extends AppCompatActivity {
    private BottomNavigationView navigation;

    protected abstract int getNavigationId();

    protected void showScreen(int layout) {
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_shell);
        View root = findViewById(R.id.screen_root);
        ViewCompat.setOnApplyWindowInsetsListener(root, (view, windowInsets) -> {
            Insets safeArea = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout() | WindowInsetsCompat.Type.ime());
            view.setPadding(safeArea.left, safeArea.top, safeArea.right, safeArea.bottom);
            // El contenedor ya aplicó los márgenes: evita que la barra inferior los duplique.
            return WindowInsetsCompat.CONSUMED;
        });
        WindowInsetsControllerCompat controller = new WindowInsetsControllerCompat(getWindow(), root);
        controller.setAppearanceLightStatusBars(true);
        controller.setAppearanceLightNavigationBars(true);
        FrameLayout content = findViewById(R.id.screen_content);
        View screen = getLayoutInflater().inflate(layout, content, false);
        content.addView(screen);
        for (int id : new int[]{R.id.screen_heading, R.id.dashboard_title, R.id.module_title}) {
            View heading = screen.findViewById(id);
            if (heading != null) ViewCompat.setAccessibilityHeading(heading, true);
        }
        navigation = findViewById(R.id.bottom_navigation);
        navigation.getMenu().findItem(getNavigationId()).setChecked(true);
        navigation.setOnItemSelectedListener(item -> {
            // Repetir un destino ya activo en su pantalla principal no crea otra instancia.
            if (item.getItemId() != getNavigationId() || isDetailScreen()) {
                Navigation.openPrimary(this, item.getItemId());
            }
            return true;
        });
        View back = screen.findViewById(R.id.back_button);
        if (back != null) back.setOnClickListener(view -> finish());
        ViewCompat.requestApplyInsets(root);
    }

    protected boolean isDetailScreen() { return false; }

    protected void openModule(Class<?> target) {
        Intent intent = new Intent(this, target);
        intent.putExtra(Navigation.EXTRA_SECTION, getNavigationId());
        intent.addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
    }

    protected void setText(int viewId, int stringId) {
        ((TextView) findViewById(viewId)).setText(stringId);
    }

    /** Textos procedentes del contenido local, separados de los textos fijos de la interfaz. */
    protected void setText(int viewId, CharSequence value) {
        ((TextView) findViewById(viewId)).setText(value);
    }

    /** La tarjeta es XML; Java solo asigna sus recursos y su evento OnClick. */
    protected void addCard(int title, int description, int icon, int color, Runnable action) {
        LinearLayout cards = findViewById(R.id.dashboard_cards);
        View card = getLayoutInflater().inflate(R.layout.item_navigation_card, cards, false);
        ((TextView) card.findViewById(R.id.card_title)).setText(title);
        ((TextView) card.findViewById(R.id.card_description)).setText(description);
        ImageView image = card.findViewById(R.id.card_icon);
        image.setImageResource(icon);
        image.setColorFilter(getColor(color));
        int background = R.color.blue_light;
        if (color == R.color.module_activities) background = R.color.purple_light;
        else if (color == R.color.module_quizzes) background = R.color.warning_light;
        else if (color == R.color.correct) background = R.color.green_light;
        else if (color == R.color.module_learn) background = R.color.teal_light;
        image.setBackgroundTintList(ColorStateList.valueOf(getColor(background)));
        ViewCompat.setScreenReaderFocusable(card, true);
        card.setOnClickListener(view -> action.run());
        cards.addView(card);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (navigation != null) navigation.getMenu().findItem(getNavigationId()).setChecked(true);
    }
}
