package pe.edu.iestpvillamaria.villasalud.ui.aprende;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.models.*;
public final class LearningUnitAdapter extends ArrayAdapter<LearningUnit> {
    private final LearningCatalog catalog;
    private LearningProgress progress;
    public LearningUnitAdapter(Context c,LearningCatalog catalog,LearningProgress progress) {
        super(c,0,catalog.units);
        this.catalog=catalog;
        this.progress=progress;
    }
    public void update(LearningProgress p) { progress=p; notifyDataSetChanged(); }
    @Override public View getView(int position,View recycled,ViewGroup parent) {
        View row=recycled==null?LayoutInflater.from(getContext()).inflate(R.layout.item_learning_unit,parent,false):recycled;
        LearningUnit u=getItem(position);
        ((TextView)row.findViewById(R.id.learning_number)).setText(getContext().getString(R.string.learning_unit_number,u.number));
        ((TextView)row.findViewById(R.id.learning_title)).setText(u.title);
        ((TextView)row.findViewById(R.id.learning_intro)).setText(u.introduction);
        ((ImageView)row.findViewById(R.id.learning_icon)).setImageResource(LearningUi.icon(u.icon));
        LearningUi.progress(row,progress,catalog.lessonsFor(u.id)); ViewCompat.setScreenReaderFocusable(row,true); return row;
    }
}
