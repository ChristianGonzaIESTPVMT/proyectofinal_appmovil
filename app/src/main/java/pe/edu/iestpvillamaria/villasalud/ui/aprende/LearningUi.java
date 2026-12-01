package pe.edu.iestpvillamaria.villasalud.ui.aprende;
import pe.edu.iestpvillamaria.villasalud.data.LearningRepository;
import pe.edu.iestpvillamaria.villasalud.data.LearningProgressRepository;
import java.io.IOException;
import org.json.JSONException;
import android.database.sqlite.SQLiteException;
import android.widget.Toast;
import java.util.List;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.models.*;
public final class LearningUi {
    private LearningUi() { }
    public static int icon(String key) {
        switch(key) {
            case "body": return R.drawable.ic_learning_body;
            case "aid": return R.drawable.ic_learning_aid;
            case "community": return R.drawable.ic_learning_community;
            case "shield": return R.drawable.ic_learning_shield;
            case "care": return R.drawable.ic_learning_care;
            case "vitals": return R.drawable.ic_learning_vitals;
            case "nutrition": return R.drawable.ic_learning_nutrition;
            default: return R.drawable.ic_book;
        }
    }
    public static String stats(Context c,LearningProgress p,List<LearningLesson> lessons) {
        return c.getString(R.string.learning_stats,p.completedCount(lessons),lessons.size(),p.percent(lessons));
    }
    public static void progress(View root,LearningProgress p,List<LearningLesson> lessons) {
        ((TextView)root.findViewById(R.id.learning_progress)).setText(stats(root.getContext(),p,lessons));
        ((ProgressBar)root.findViewById(R.id.learning_bar)).setProgress(p.percent(lessons));
    }
    public static void openLesson(Context context,String id) {
        context.startActivity(new Intent(context,LeccionActivity.class).putExtra(LeccionActivity.EXTRA_LESSON_ID,id)
                .addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP));
    }
    public static void openUnit(Context context,String id) {
        context.startActivity(new Intent(context,UnidadAprendizajeActivity.class).putExtra(UnidadAprendizajeActivity.EXTRA_UNIT_ID,id));
    }
    public static void bindContinue(View root,LearningCatalog catalog,LearningProgress progress) {
        View panel=root.findViewById(R.id.learning_continue_panel);
        LearningLesson last=catalog.findLesson(progress.lastLessonId);
        panel.setVisibility(last==null?View.GONE:View.VISIBLE);
        if(last==null) return;
        ((TextView)panel.findViewById(R.id.learning_last_title)).setText(last.title);
        ((TextView)panel.findViewById(R.id.learning_total)).setText(stats(root.getContext(),progress,catalog.lessons));
        panel.findViewById(R.id.learning_continue_button).setOnClickListener(v->openLesson(root.getContext(),last.id));
    }
    /** Lectura sin insertar perfil. Oculta el acceso si no existe visita real. */
    public static void refreshContinue(View root) {
        try {
            LearningRepository repository=
                    new LearningRepository(root.getContext());
            LearningProgress p=new LearningProgressRepository(root.getContext(),repository.catalog).read();
            bindContinue(root,repository.catalog,p);
            View initial=root.findViewById(R.id.initial_state);
            if(initial!=null) initial.setVisibility(p.lastLessonId==null?View.VISIBLE:View.GONE);
        } catch(IOException|JSONException|IllegalArgumentException|SQLiteException exception) {
            root.findViewById(R.id.learning_continue_panel).setVisibility(View.GONE);
            View initial=root.findViewById(R.id.initial_state); if(initial!=null) initial.setVisibility(View.GONE);
            Toast.makeText(root.getContext(),R.string.learning_error,Toast.LENGTH_LONG).show();
        }
    }

}
