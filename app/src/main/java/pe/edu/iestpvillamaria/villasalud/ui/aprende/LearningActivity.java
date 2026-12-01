package pe.edu.iestpvillamaria.villasalud.ui.aprende;
import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.view.View;
import android.widget.ListView;
import android.widget.Toast;
import androidx.core.view.ViewCompat;
import org.json.JSONException;
import java.io.IOException;
import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.data.*;
import pe.edu.iestpvillamaria.villasalud.models.LearningProgress;
import pe.edu.iestpvillamaria.villasalud.ui.common.BaseActivity;

/** Comparte carga y errores; la lógica de cada pantalla sigue en su Activity. */
public abstract class LearningActivity extends BaseActivity {
    protected View listHeader;
    protected LearningRepository content;
    protected LearningProgressRepository storage;
    protected LearningProgress progress;
    protected boolean loadContent() {
        try {
            content=new LearningRepository(this);
            storage=new LearningProgressRepository(this,content.catalog);
            progress=storage.read(); return true;
        } catch(IOException|JSONException|IllegalArgumentException|SQLiteException exception) {
            showLearningError(false); return false;
        }
    }
    protected boolean refreshProgress() {
        try { progress=storage.read(); return true; }
        catch(SQLiteException exception) { Toast.makeText(this,R.string.storage_error,Toast.LENGTH_LONG).show(); return false; }
    }
    protected void showLearningError(boolean invalidId) {
        showScreen(R.layout.activity_content_error);
        setTitle(R.string.content_unavailable);
        setText(R.id.content_error_message,invalidId?R.string.content_invalid_id:R.string.learning_error);
        findViewById(R.id.content_retry_button).setVisibility(invalidId?View.GONE:View.VISIBLE);
        findViewById(R.id.content_retry_button).setOnClickListener(v->recreate());
        setText(R.id.content_catalog_button,R.string.learning_back_catalog);
        findViewById(R.id.content_catalog_button).setOnClickListener(v->{
            startActivity(new Intent(this,UnidadesActivity.class).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP|Intent.FLAG_ACTIVITY_SINGLE_TOP)); finish();
        });
    }
    protected ListView listScreen(int headerLayout) {
        showScreen(R.layout.activity_curriculum_list);
        ListView list=findViewById(R.id.curriculum_list);
        listHeader=getLayoutInflater().inflate(headerLayout,list,false); list.addHeaderView(listHeader,null,false);
        listHeader.findViewById(R.id.back_button).setOnClickListener(v->finish());
        ViewCompat.setAccessibilityHeading(listHeader.findViewById(R.id.screen_heading),true);
        return list;
    }
    @Override protected int getNavigationId() { return R.id.nav_learn; }
    @Override protected boolean isDetailScreen() { return true; }
}
