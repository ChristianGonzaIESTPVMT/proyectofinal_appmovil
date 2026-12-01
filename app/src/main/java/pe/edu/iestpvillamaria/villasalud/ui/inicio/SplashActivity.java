package pe.edu.iestpvillamaria.villasalud.ui.inicio;

import android.content.Intent;
import android.annotation.SuppressLint;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.data.ProfileRepository;

/** Carga real del esquema, sin temporizadores ni retrasos artificiales. */
// H1 solicita nombre e institución durante la inicialización, también antes de Android 12.
// Se conserva esta vista mínima sin animación propia ni tiempo mínimo de permanencia.
@SuppressLint("CustomSplashScreen")
public class SplashActivity extends AppCompatActivity {
    private View root;
    private final Runnable initialize = this::openHome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);
        root = findViewById(R.id.splash_root);
        int spacing = getResources().getDimensionPixelSize(R.dimen.space_2xl);
        ViewCompat.setOnApplyWindowInsetsListener(root, (view, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout());
            view.setPadding(spacing + bars.left, spacing + bars.top,
                    spacing + bars.right, spacing + bars.bottom);
            return WindowInsetsCompat.CONSUMED;
        });
        new WindowInsetsControllerCompat(getWindow(), root).setAppearanceLightStatusBars(true);
        root.post(initialize);
    }

    private void openHome() {
        if (isFinishing() || isDestroyed()) return;
        try {
            // Abre/crea el esquema, pero no inserta perfiles ni avances.
            new ProfileRepository(this).getProfile();
            startActivity(new Intent(this, InicioActivity.class)
                    .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP));
            finish();
        } catch (SQLiteException exception) {
            new AlertDialog.Builder(this).setMessage(R.string.storage_error)
                    .setPositiveButton(R.string.retry, (dialog, which) -> openHome())
                    .setNegativeButton(R.string.close, (dialog, which) -> finish())
                    .setCancelable(false).show();
        }
    }

    @Override
    protected void onDestroy() {
        if (root != null) root.removeCallbacks(initialize);
        super.onDestroy();
    }
}
