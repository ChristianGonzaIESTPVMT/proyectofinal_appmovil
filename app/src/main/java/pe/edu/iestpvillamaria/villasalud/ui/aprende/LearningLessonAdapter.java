package pe.edu.iestpvillamaria.villasalud.ui.aprende;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import java.util.List;
import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.models.*;
public final class LearningLessonAdapter extends ArrayAdapter<LearningLesson> {
    private LearningProgress progress;
    public LearningLessonAdapter(Context c,List<LearningLesson> lessons,LearningProgress progress) { super(c,0,lessons);
        this.progress=progress; }
    public void update(LearningProgress p) { progress=p; notifyDataSetChanged(); }
    @Override public View getView(int position,View recycled,ViewGroup parent) {
        View row=recycled==null?LayoutInflater.from(getContext()).inflate(R.layout.item_learning_lesson,parent,false):recycled;
        LearningLesson l=getItem(position);
        ((TextView)row.findViewById(R.id.learning_number)).setText(getContext().getString(R.string.learning_lesson_number,l.order));
        ((TextView)row.findViewById(R.id.learning_title)).setText(l.title);
        ((TextView)row.findViewById(R.id.learning_state)).setText(progress.isCompleted(l.id)?R.string.learning_done:R.string.learning_pending);
        ViewCompat.setScreenReaderFocusable(row,true); return row;
    }
}
