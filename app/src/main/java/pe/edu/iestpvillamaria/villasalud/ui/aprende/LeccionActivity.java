package pe.edu.iestpvillamaria.villasalud.ui.aprende;
import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.core.view.ViewCompat;
import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.models.*;
import pe.edu.iestpvillamaria.villasalud.ui.common.CurriculumUi;

/** Una Activity para las 24 lecciones. Anterior/siguiente reutilizan la instancia con SINGLE_TOP. */
public class LeccionActivity extends LearningActivity {
    public static final String EXTRA_LESSON_ID="learning_lesson_id";
    private LearningLesson lesson;
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state); if(!loadContent()) return;
        display(state==null?getIntent().getStringExtra(EXTRA_LESSON_ID):state.getString(EXTRA_LESSON_ID));
    }
    @Override protected void onSaveInstanceState(Bundle state) {
        if(lesson!=null) state.putString(EXTRA_LESSON_ID,lesson.id); super.onSaveInstanceState(state);
    }
    @Override protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent); if(content!=null) display(intent.getStringExtra(EXTRA_LESSON_ID));
    }
    private void display(String id) {
        lesson=content.catalog.findLesson(id);
        if(lesson==null) { showLearningError(true); return; }
        showScreen(R.layout.activity_learning_lesson); setTitle(lesson.title);
        try { storage.visit(id); progress=storage.read(); }
        catch(SQLiteException exception) { Toast.makeText(this,R.string.storage_error,Toast.LENGTH_LONG).show(); }
        setText(R.id.screen_heading,lesson.title);
        setText(R.id.learning_breadcrumb,getString(R.string.learning_breadcrumb,content.catalog.findUnit(lesson.unitId).title,lesson.order));
        setText(R.id.lesson_objective,lesson.objective); setText(R.id.lesson_intro,lesson.introduction);
        setText(R.id.lesson_fundamentals,CurriculumUi.bullets(this,lesson.fundamentals));
        LinearLayout sections=findViewById(R.id.lesson_sections);
        for(LearningLesson.Section section:lesson.sections) {
            View row=getLayoutInflater().inflate(R.layout.item_learning_section,sections,false);
            TextView heading=row.findViewById(R.id.section_heading); heading.setText(section.title); ViewCompat.setAccessibilityHeading(heading,true);
            ((TextView)row.findViewById(R.id.section_body)).setText(section.text); sections.addView(row);
        }
        setText(R.id.lesson_example,lesson.example); setText(R.id.lesson_keys,CurriculumUi.bullets(this,lesson.keyConcepts));
        setText(R.id.lesson_summary,lesson.summary);
        StringBuilder sources=new StringBuilder();
        for(String referenceId:lesson.referenceIds) {
            LearningReference r=content.catalog.findReference(referenceId);
            if(sources.length()>0) sources.append("\n\n");
            sources.append(getString(R.string.learning_reference,r.organization,r.title,r.url,r.consultedOn));
        }
        setText(R.id.lesson_references,sources); updateState();
        findViewById(R.id.lesson_complete).setOnClickListener(v->complete());
        bindAdjacent(R.id.lesson_previous,-1); bindAdjacent(R.id.lesson_next,1);
    }
    private void bindAdjacent(int viewId,int direction) {
        LearningLesson adjacent=content.catalog.adjacent(lesson,direction); View button=findViewById(viewId);
        button.setVisibility(adjacent==null?View.GONE:View.VISIBLE);
        button.setOnClickListener(v->LearningUi.openLesson(this,adjacent.id));
    }
    private void updateState() {
        LearningUi.progress(findViewById(R.id.screen_root),progress,content.catalog.lessonsFor(lesson.unitId));
        boolean done=progress.isCompleted(lesson.id);
        setText(R.id.lesson_state,done?R.string.learning_done:R.string.learning_pending);
        setText(R.id.lesson_complete,done?R.string.learning_done:R.string.learning_complete);
    }
    private void complete() {
        try { storage.complete(lesson.id); progress=storage.read(); updateState(); }
        catch(SQLiteException exception) { Toast.makeText(this,R.string.storage_error,Toast.LENGTH_LONG).show(); return; }
        String stats=LearningUi.stats(this,progress,content.catalog.lessonsFor(lesson.unitId));
        AlertDialog.Builder dialog=new AlertDialog.Builder(this).setTitle(R.string.learning_confirmation)
                .setMessage(getString(R.string.learning_confirmation_body,lesson.title,stats))
                .setNegativeButton(R.string.learning_back_unit,(d,w)->{
                    Intent intent=new Intent(this,UnidadAprendizajeActivity.class).putExtra(UnidadAprendizajeActivity.EXTRA_UNIT_ID,lesson.unitId)
                            .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP|Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    startActivity(intent); finish();
                });
        LearningLesson next=content.catalog.adjacent(lesson,1);
        if(next!=null) dialog.setPositiveButton(R.string.learning_next,(d,w)->LearningUi.openLesson(this,next.id));
        else dialog.setPositiveButton(android.R.string.ok,(d,w)->d.dismiss());
        dialog.show();
    }
}
