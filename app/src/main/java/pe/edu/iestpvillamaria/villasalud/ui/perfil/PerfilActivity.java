package pe.edu.iestpvillamaria.villasalud.ui.perfil;

import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.Toast;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.data.ProfileRepository;
import pe.edu.iestpvillamaria.villasalud.models.LocalProfile;
import pe.edu.iestpvillamaria.villasalud.ui.common.BaseActivity;
import pe.edu.iestpvillamaria.villasalud.utils.ProfileValidator;

public class PerfilActivity extends BaseActivity {
    private EditText name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showScreen(R.layout.activity_profile);
        setTitle(R.string.profile_label);
        name = findViewById(R.id.profile_name);
        try {
            LocalProfile profile = new ProfileRepository(this).getProfile();
            if (profile != null) {
                if (savedInstanceState == null) name.setText(profile.getName());
                if (!profile.getName().isEmpty()) setText(R.id.guest_button, R.string.guest_keep_name);
            }
        } catch (SQLiteException exception) {
            Toast.makeText(this, R.string.storage_error, Toast.LENGTH_LONG).show();
        }
        findViewById(R.id.save_profile_button).setOnClickListener(view -> save());
        // Omitir el formulario no crea un registro ni modifica el nombre ya guardado.
        findViewById(R.id.guest_button).setOnClickListener(view -> finish());
        name.setOnEditorActionListener((view, action, event) -> {
            if (action == EditorInfo.IME_ACTION_DONE) {
                save();
                return true;
            }
            return false;
        });
    }

    private void save() {
        String input = name.getText().toString();
        ProfileValidator.Error error = ProfileValidator.validate(input);
        if (error != ProfileValidator.Error.NONE) {
            name.setError(getString(error == ProfileValidator.Error.TOO_LONG
                    ? R.string.profile_too_long : R.string.profile_invalid_characters));
            name.requestFocus();
            return;
        }
        try {
            new ProfileRepository(this).saveName(input);
            Toast.makeText(this, ProfileValidator.normalize(input).isEmpty()
                    ? R.string.guest_saved : R.string.profile_saved, Toast.LENGTH_SHORT).show();
            finish();
        } catch (SQLiteException exception) {
            Toast.makeText(this, R.string.storage_error, Toast.LENGTH_LONG).show();
        }
    }

    @Override
    protected int getNavigationId() { return R.id.nav_learn; }

    @Override
    protected boolean isDetailScreen() { return true; }
}
