package pe.edu.iestpvillamaria.villasalud.ui.cuestionarios;

import android.os.Bundle;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.ui.common.PendingActivity;

public class CuestionariosActivity extends PendingActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showPending(R.string.quizzes_title, R.string.quizzes_description,
                R.string.quizzes_planned, R.string.hito_6,
                R.drawable.ic_quiz, R.color.module_quizzes);
    }

    @Override
    protected int getNavigationId() {
        return R.id.nav_learn;
    }
}
