package pe.edu.iestpvillamaria.villasalud.ui;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.widget.ListView;
import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.runner.lifecycle.ActivityLifecycleMonitorRegistry;
import androidx.test.runner.lifecycle.Stage;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import org.junit.*;
import org.junit.runner.RunWith;
import java.util.ArrayList;
import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.data.*;
import pe.edu.iestpvillamaria.villasalud.database.DatabaseSchema;
import pe.edu.iestpvillamaria.villasalud.models.*;
import pe.edu.iestpvillamaria.villasalud.ui.aprende.*;
import pe.edu.iestpvillamaria.villasalud.ui.competencias.FichaUnidadActivity;
import pe.edu.iestpvillamaria.villasalud.ui.inicio.InicioActivity;
import static androidx.test.espresso.Espresso.*;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;
import static org.hamcrest.CoreMatchers.*;
import static org.junit.Assert.*;
@RunWith(AndroidJUnit4.class)
public class LearningNavigationTest {
    private Context context; private LearningRepository content;
    @Before public void setup() throws Exception {
        context=InstrumentationRegistry.getInstrumentation().getTargetContext(); context.deleteDatabase(DatabaseSchema.DATABASE_NAME);
        content=new LearningRepository(context);
    }
    @After public void cleanup() {
        InstrumentationRegistry.getInstrumentation().runOnMainSync(()->{
            for(Stage stage:new Stage[]{Stage.RESUMED,Stage.STARTED,Stage.PAUSED,Stage.STOPPED,Stage.CREATED})
                for(Activity a:new ArrayList<>(ActivityLifecycleMonitorRegistry.getInstance().getActivitiesInStage(stage))) a.finish();
        });
        InstrumentationRegistry.getInstrumentation().waitForIdleSync(); context.deleteDatabase(DatabaseSchema.DATABASE_NAME);
    }
    @Test public void eightUnitsAndAllTwentyFourLessonsOpenThroughTheirListsAsGuest() {
        try(ActivityScenario<UnidadesActivity> scenario=ActivityScenario.launch(UnidadesActivity.class)) {
            assertNull(new ProfileRepository(context).getProfile()); int opened=0;
            for(int i=0;i<8;i++) {
                LearningUnit u=content.catalog.units.get(i); selectRow(i+1);
                onView(withId(R.id.screen_heading)).check(matches(withText(u.title)));
                for(int j=0;j<3;j++) {
                    LearningLesson l=content.catalog.lessonsFor(u.id).get(j); selectRow(j+1);
                    onView(withId(R.id.screen_heading)).check(matches(withText(l.title)));
                    onView(withId(R.id.lesson_objective)).check(matches(withText(l.objective)));
                    onView(withId(R.id.lesson_references)).check(matches(withText(containsString("https://"))));
                    checkLearn(); opened++; pressBack();
                }
                pressBack();
            }
            assertEquals(24,opened); assertEquals("",new ProfileRepository(context).getProfile().getName());
            assertEquals(0,new LearningProgressRepository(context,content.catalog).read().completedCount(content.catalog.lessons));
        }
    }
    @Test public void completesConfirmsContinuesAndUpdatesUnitWithRealPercentage() {
        LearningUnit u=content.catalog.units.get(0);
        try(ActivityScenario<UnidadAprendizajeActivity> scenario=ActivityScenario.launch(unitIntent(u.id))) {
            selectRow(1); onView(withId(R.id.lesson_complete)).perform(scrollTo(),click());
            onView(withText(R.string.learning_confirmation)).check(matches(isDisplayed()));
            onView(withText(containsString("33%"))).check(matches(isDisplayed()));
            onView(withText(R.string.learning_next)).perform(click());
            onView(withId(R.id.screen_heading)).check(matches(withText(content.catalog.lessonsFor(u.id).get(1).title)));
            pressBack(); onView(withId(R.id.learning_progress)).check(matches(withText(containsString("33%"))));
            scenario.onActivity(a->a.findViewById(R.id.learning_start).performClick());
            onView(withId(R.id.screen_heading)).check(matches(withText(content.catalog.lessonsFor(u.id).get(1).title)));
        }
    }
    @Test public void previousNextReuseLessonAndRecreationKeepsCurrentIdentifier() {
        try(ActivityScenario<LeccionActivity> scenario=ActivityScenario.launch(lessonIntent(content.catalog.lessons.get(0).id))) {
            onView(withId(R.id.lesson_next)).perform(scrollTo(),click());
            onView(withId(R.id.screen_heading)).check(matches(withText(content.catalog.lessons.get(1).title)));
            scenario.recreate(); onView(withId(R.id.screen_heading)).check(matches(withText(content.catalog.lessons.get(1).title)));
            onView(withId(R.id.lesson_previous)).perform(scrollTo(),click());
            onView(withId(R.id.screen_heading)).check(matches(withText(content.catalog.lessons.get(0).title)));
        }
    }
    @Test public void invalidLessonAndUnitIdsAreRecoverableAndDoNotCreateProfile() {
        for(String id:new String[]{null,"","unknown"}) {
            try(ActivityScenario<LeccionActivity> scenario=ActivityScenario.launch(lessonIntent(id))) {
                onView(withId(R.id.content_error_message)).check(matches(withText(R.string.content_invalid_id)));
            }
            try(ActivityScenario<UnidadAprendizajeActivity> scenario=ActivityScenario.launch(unitIntent(id))) {
                onView(withId(R.id.content_error_message)).check(matches(withText(R.string.content_invalid_id)));
            }
        }
        assertNull(new ProfileRepository(context).getProfile());
    }
    @Test public void homeAndLearnResumeTheLastActuallyVisitedLessonAfterRelaunch() {
        String id=content.catalog.lessons.get(5).id;
        try(ActivityScenario<LeccionActivity> scenario=ActivityScenario.launch(lessonIntent(id))) {
            onView(withId(R.id.screen_heading)).check(matches(withText(content.catalog.findLesson(id).title)));
        }
        try(ActivityScenario<InicioActivity> scenario=ActivityScenario.launch(InicioActivity.class)) {
            onView(withId(R.id.learning_last_title)).check(matches(withText(content.catalog.findLesson(id).title)));
            onView(withId(R.id.learning_continue_button)).perform(scrollTo(),click());
            onView(withId(R.id.screen_heading)).check(matches(withText(content.catalog.findLesson(id).title)));
            pressBack(); onView(withId(R.id.nav_learn)).perform(click());
            onView(withId(R.id.learning_last_title)).check(matches(withText(content.catalog.findLesson(id).title)));
        }
    }
    @Test public void validCurriculumLinkOpensLearnAndBackReturnsToOriginalSheet() {
        Intent intent=new Intent(context,FichaUnidadActivity.class).putExtra(FichaUnidadActivity.EXTRA_UNIT_ID,"ud_anatomia_funcional");
        try(ActivityScenario<FichaUnidadActivity> scenario=ActivityScenario.launch(intent)) {
            onView(withText(content.catalog.units.get(0).title)).perform(scrollTo(),click());
            onView(withId(R.id.screen_heading)).check(matches(withText(content.catalog.units.get(0).title))); checkLearn();
            pressBack(); onView(withId(R.id.screen_heading)).check(matches(withText("Anatomía Funcional")));
        }
        Intent unrelated=new Intent(context,FichaUnidadActivity.class).putExtra(FichaUnidadActivity.EXTRA_UNIT_ID,"ud_muestras_biologicas");
        try(ActivityScenario<FichaUnidadActivity> scenario=ActivityScenario.launch(unrelated)) {
            onView(withId(R.id.curriculum_learning_links)).check(matches(withEffectiveVisibility(Visibility.GONE)));
        }
    }
    @Test public void returningToScrolledUnitListRefreshesTheDetachedHeaderTotal() {
        try(ActivityScenario<UnidadesActivity> scenario=ActivityScenario.launch(UnidadesActivity.class)) {
            // Llevar la cabecera fuera de pantalla: las tarjetas también tienen barras de progreso.
            onData(anything()).inAdapterView(withId(R.id.curriculum_list)).atPosition(6).check(matches(isDisplayed()));
            new LearningProgressRepository(context,content.catalog).complete(content.catalog.lessons.get(0).id);
            scenario.moveToState(androidx.lifecycle.Lifecycle.State.CREATED);
            scenario.moveToState(androidx.lifecycle.Lifecycle.State.RESUMED);
            onData(anything()).inAdapterView(withId(R.id.curriculum_list)).atPosition(0).check(matches(isDisplayed()));
            onView(allOf(withId(R.id.learning_progress),isDescendantOfA(withId(R.id.learning_header))))
                    .check(matches(withText(context.getString(R.string.learning_stats,1,24,4))));
        }
    }
    private Intent lessonIntent(String id) { return new Intent(context,LeccionActivity.class).putExtra(LeccionActivity.EXTRA_LESSON_ID,id); }
    private Intent unitIntent(String id) { return new Intent(context,UnidadAprendizajeActivity.class).putExtra(UnidadAprendizajeActivity.EXTRA_UNIT_ID,id); }
    private void selectRow(int position) { onData(anything()).inAdapterView(withId(R.id.curriculum_list)).atPosition(position).perform(click()); }
    private void checkLearn() {
        onView(withId(R.id.bottom_navigation)).check((view,error)->{ if(error!=null) throw error;
            assertTrue(((BottomNavigationView)view).getMenu().findItem(R.id.nav_learn).isChecked()); });
    }
}
