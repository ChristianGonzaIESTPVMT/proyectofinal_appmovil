package pe.edu.iestpvillamaria.villasalud.ui.aprende;

import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.data.ProfileRepository;
import pe.edu.iestpvillamaria.villasalud.models.LocalProfile;
import pe.edu.iestpvillamaria.villasalud.ui.actividades.ActividadesActivity;
import pe.edu.iestpvillamaria.villasalud.ui.common.BaseActivity;
import pe.edu.iestpvillamaria.villasalud.ui.common.Navigation;
import pe.edu.iestpvillamaria.villasalud.ui.cuestionarios.CuestionariosActivity;
import pe.edu.iestpvillamaria.villasalud.ui.instrumental.InstrumentalActivity;
import pe.edu.iestpvillamaria.villasalud.ui.perfil.PerfilActivity;

public class AprendeActivity extends BaseActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showScreen(R.layout.activity_dashboard);
        setTitle(R.string.nav_learn);
        setText(R.id.dashboard_title, R.string.learn_title);
        setText(R.id.dashboard_intro, R.string.learn_intro);
        setText(R.id.dashboard_section, R.string.learn_section);
        findViewById(R.id.learning_welcome).setVisibility(View.VISIBLE);
        findViewById(R.id.initial_state).setVisibility(View.VISIBLE);
        findViewById(R.id.profile_button).setOnClickListener(view -> openModule(PerfilActivity.class));
        addCard(R.string.units_title, R.string.units_description,
                R.drawable.ic_book, R.color.module_learn, () -> openModule(UnidadesActivity.class));
        addCard(R.string.instruments_title, R.string.instruments_description,
                R.drawable.ic_instruments, R.color.module_instruments,
                () -> openModule(InstrumentalActivity.class));
        addCard(R.string.activities_title, R.string.activities_description,
                R.drawable.ic_activities, R.color.module_activities,
                () -> openModule(ActividadesActivity.class));
        addCard(R.string.quizzes_title, R.string.quizzes_description,
                R.drawable.ic_quiz, R.color.module_quizzes,
                () -> openModule(CuestionariosActivity.class));
        addCard(R.string.progress_title, R.string.progress_description,
                R.drawable.ic_progress, R.color.correct,
                () -> Navigation.openPrimary(this, R.id.nav_progress));
    }

    @Override
    protected void onResume() {
        super.onResume();
        LearningUi.refreshContinue(findViewById(R.id.screen_root));
        // Volver del formulario actualiza la bienvenida sin recrear la pantalla ni el perfil.
        try {
            LocalProfile profile = new ProfileRepository(this).getProfile();
            boolean hasName = profile != null && !profile.getName().isEmpty();
            TextView greeting = findViewById(R.id.profile_greeting);
            greeting.setText(hasName ? getString(R.string.learn_greeting, profile.getName())
                    : getString(R.string.guest_greeting));
            setText(R.id.profile_button, hasName ? R.string.edit_profile : R.string.profile_action);
            findViewById(R.id.guest_description).setVisibility(hasName ? View.GONE : View.VISIBLE);
        } catch (SQLiteException exception) {
            setText(R.id.profile_greeting, R.string.guest_greeting);
            Toast.makeText(this, R.string.storage_error, Toast.LENGTH_LONG).show();
        }
    }

    @Override
    protected int getNavigationId() { return R.id.nav_learn; }
}
