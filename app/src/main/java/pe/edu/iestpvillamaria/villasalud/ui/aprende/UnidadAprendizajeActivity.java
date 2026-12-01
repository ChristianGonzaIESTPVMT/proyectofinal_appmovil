package pe.edu.iestpvillamaria.villasalud.ui.aprende;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.models.*;
import pe.edu.iestpvillamaria.villasalud.ui.common.CurriculumUi;
import pe.edu.iestpvillamaria.villasalud.ui.competencias.FichaUnidadActivity;
public class UnidadAprendizajeActivity extends LearningActivity {
    public static final String EXTRA_UNIT_ID="learning_unit_id";
    private LearningUnit unit;
    private LearningLessonAdapter adapter;
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state); if(!loadContent()) return;
        unit=content.catalog.findUnit(getIntent().getStringExtra(EXTRA_UNIT_ID));
        if(unit==null) { showLearningError(true); return; }
        setTitle(unit.title); ListView list=listScreen(R.layout.header_learning_unit);
        setText(R.id.screen_heading,unit.title); setText(R.id.learning_intro,unit.introduction);
        setText(R.id.learning_number,getString(R.string.learning_unit_number,unit.number));
        ((android.widget.ImageView)findViewById(R.id.learning_icon)).setImageResource(LearningUi.icon(unit.icon));
        setText(R.id.learning_objectives,CurriculumUi.bullets(this,unit.objectives));
        LinearLayout relations=findViewById(R.id.learning_relations);
        for(String id:unit.curriculumIds) {
            View button=getLayoutInflater().inflate(R.layout.item_learning_link,relations,false);
            ((TextView)button).setText(content.curriculum.findUnit(id).title);
            button.setOnClickListener(v->startActivity(new Intent(this,FichaUnidadActivity.class).putExtra(FichaUnidadActivity.EXTRA_UNIT_ID,id)));
            relations.addView(button);
        }
        adapter=new LearningLessonAdapter(this,content.catalog.lessonsFor(unit.id),progress); list.setAdapter(adapter);
        list.setOnItemClickListener((parent,view,position,id)->{
            Object item=parent.getItemAtPosition(position);
            if(item instanceof LearningLesson) LearningUi.openLesson(this,((LearningLesson)item).id);
        });
        findViewById(R.id.learning_start).setOnClickListener(v->LearningUi.openLesson(this,progress.firstPending(content.catalog.lessonsFor(unit.id)).id));
    }
    @Override protected void onResume() {
        super.onResume(); if(adapter==null || !refreshProgress()) return;
        java.util.List<LearningLesson> lessons=content.catalog.lessonsFor(unit.id);
        adapter.update(progress); LearningUi.progress(listHeader,progress,lessons);
        int count=progress.completedCount(lessons);
        setText(R.id.learning_start,count==3?R.string.learning_review:count>0?R.string.learning_continue_unit:R.string.learning_begin);
    }
}
