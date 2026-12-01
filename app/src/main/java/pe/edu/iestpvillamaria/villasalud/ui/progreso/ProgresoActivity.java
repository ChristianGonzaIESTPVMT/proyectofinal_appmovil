package pe.edu.iestpvillamaria.villasalud.ui.progreso;
import pe.edu.iestpvillamaria.villasalud.data.LearningRepository;
import pe.edu.iestpvillamaria.villasalud.data.LearningProgressRepository;
import pe.edu.iestpvillamaria.villasalud.models.LearningProgress;
import pe.edu.iestpvillamaria.villasalud.ui.aprende.LearningUi;
import java.io.IOException;
import org.json.JSONException;
import android.database.sqlite.SQLiteException;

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
        // H3 añade solo un resumen de lecturas reales; el sistema completo pertenece a H7.
        findViewById(R.id.progress_learn_button).setOnClickListener(view ->
                Navigation.openPrimary(this, R.id.nav_learn));
    }

    @Override protected void onResume() {
        super.onResume();
        try {
            LearningRepository content=new LearningRepository(this);
            LearningProgress p=new LearningProgressRepository(this,content.catalog).read();
            setText(R.id.progress_summary_title,p.lastLessonId==null?R.string.progress_empty_title:R.string.learning_summary_title);
            if(p.lastLessonId==null) setText(R.id.progress_summary_body,R.string.progress_empty_description);
            else setText(R.id.progress_summary_body,LearningUi.stats(this,p,content.catalog.lessons));
            setText(R.id.progress_summary_note,R.string.learning_progress_note);
        } catch(IOException|JSONException|IllegalArgumentException|SQLiteException exception) {
            setText(R.id.progress_summary_body,R.string.learning_error);
        }
    }

    @Override
    protected int getNavigationId() { return R.id.nav_progress; }
}
