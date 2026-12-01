package pe.edu.iestpvillamaria.villasalud.ui.aprende;
import android.os.Bundle;
import android.widget.ListView;
import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.models.LearningUnit;
public class UnidadesActivity extends LearningActivity {
    private LearningUnitAdapter adapter;
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state); if(!loadContent()) return;
        setTitle(R.string.learning_catalog);
        ListView list=listScreen(R.layout.header_learning_units);
        adapter=new LearningUnitAdapter(this,content.catalog,progress); list.setAdapter(adapter);
        list.setOnItemClickListener((parent,view,position,id)->{
            Object selected=parent.getItemAtPosition(position);
            if(selected instanceof LearningUnit) LearningUi.openUnit(this,((LearningUnit)selected).id);
        });
    }
    @Override protected void onResume() {
        super.onResume(); if(adapter!=null && refreshProgress()) {
            adapter.update(progress); LearningUi.progress(listHeader,progress,content.catalog.lessons);
        }
    }
}
