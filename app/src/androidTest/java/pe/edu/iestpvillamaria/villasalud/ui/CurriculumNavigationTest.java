package pe.edu.iestpvillamaria.villasalud.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.widget.ListView;

import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.runner.lifecycle.ActivityLifecycleMonitorRegistry;
import androidx.test.runner.lifecycle.Stage;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.data.CurriculumRepository;
import pe.edu.iestpvillamaria.villasalud.data.ProfileRepository;
import pe.edu.iestpvillamaria.villasalud.database.DatabaseSchema;
import pe.edu.iestpvillamaria.villasalud.models.CurriculumUnit;
import pe.edu.iestpvillamaria.villasalud.models.LocalProfile;
import pe.edu.iestpvillamaria.villasalud.models.ProfessionalModule;
import pe.edu.iestpvillamaria.villasalud.ui.carrera.CarreraActivity;
import pe.edu.iestpvillamaria.villasalud.ui.competencias.CompetenciasActivity;
import pe.edu.iestpvillamaria.villasalud.ui.competencias.FichaUnidadActivity;
import pe.edu.iestpvillamaria.villasalud.ui.competencias.ModuloProfesionalActivity;
import pe.edu.iestpvillamaria.villasalud.ui.competencias.RutaFormativaActivity;

import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.pressBack;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.RootMatchers.isPlatformPopup;
import static androidx.test.espresso.matcher.ViewMatchers.*;
import static org.hamcrest.CoreMatchers.anything;
import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.*;

/** Se ejecuta solo en un AVD de pruebas: los datos debug se reinician entre casos. */
@RunWith(AndroidJUnit4.class)
public class CurriculumNavigationTest {
    private Context context;
    private CurriculumRepository content;

    @Before public void setUp() throws Exception {
        context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        context.deleteDatabase(DatabaseSchema.DATABASE_NAME);
        content = new CurriculumRepository(context);
    }

    @After public void tearDown() {
        InstrumentationRegistry.getInstrumentation().runOnMainSync(() -> {
            for (Stage stage : new Stage[]{Stage.RESUMED, Stage.STARTED, Stage.PAUSED,
                    Stage.STOPPED, Stage.CREATED}) {
                for (Activity activity : new ArrayList<>(ActivityLifecycleMonitorRegistry
                        .getInstance().getActivitiesInStage(stage))) activity.finish();
            }
        });
        InstrumentationRegistry.getInstrumentation().waitForIdleSync();
        context.deleteDatabase(DatabaseSchema.DATABASE_NAME);
    }

    @Test public void allTwentyFourUnitSheetsOpenFromTheirModuleListsWithoutProfile() {
        try (ActivityScenario<CompetenciasActivity> scenario = ActivityScenario.launch(CompetenciasActivity.class)) {
            int opened = 0;
            for (int moduleIndex = 0; moduleIndex < content.catalog.modules.size(); moduleIndex++) {
                ProfessionalModule module = content.catalog.modules.get(moduleIndex);
                selectRow(moduleIndex + 1); // La posición 0 es la cabecera no seleccionable.
                onView(withId(R.id.screen_heading)).check(matches(withText(module.title)));
                List<CurriculumUnit> units = content.catalog.unitsForModule(module.id);
                for (int unitIndex = 0; unitIndex < units.size(); unitIndex++) {
                    CurriculumUnit unit = units.get(unitIndex);
                    selectRow(unitIndex + 1);
                    onView(withId(R.id.screen_heading)).check(matches(withText(unit.title)));
                    onView(withText(R.string.unit_validation)).check(matches(isDisplayed()));
                    onView(withId(R.id.unit_source)).check(matches(withText(unit.source)));
                    checkExplore();
                    opened++;
                    pressBack();
                }
                pressBack();
            }
            assertEquals(24, opened);
            assertNull(new ProfileRepository(context).getProfile());
        }
    }

    @Test public void routeSpinnerCoversSixSemestersAndRetainsSelectionOnRecreation() {
        try (ActivityScenario<RutaFormativaActivity> scenario = ActivityScenario.launch(RutaFormativaActivity.class)) {
            for (int semester = 1; semester <= 6; semester++) {
                scenario.onActivity(activity -> ((ListView) activity.findViewById(R.id.curriculum_list)).setSelection(0));
                String label = semesterLabel(semester);
                onView(withId(R.id.semester_spinner)).perform(click());
                onData(is(label)).inRoot(isPlatformPopup()).perform(click());
                scenario.onActivity(activity -> {
                    ListView list = activity.findViewById(R.id.curriculum_list);
                    assertEquals(1 + content.catalog.unitsForSemester(
                            ((android.widget.Spinner) activity.findViewById(R.id.semester_spinner)).getSelectedItemPosition() + 1).size(),
                            list.getAdapter().getCount());
                });
                selectRow(1);
                onView(withId(R.id.screen_heading)).check(matches(withText(
                        content.catalog.unitsForSemester(semester).get(0).title)));
                pressBack();
            }
            scenario.onActivity(activity -> ((ListView) activity.findViewById(R.id.curriculum_list)).setSelection(0));
            scenario.recreate();
            onView(withId(R.id.semester_spinner)).check(matches(withSpinnerText(semesterLabel(6))));
        }
    }

    @Test public void invalidUnitIdsHaveRecoverableState() {
        for (String id : new String[]{null, "", "ud_inexistente"}) {
            Intent intent = new Intent(context, FichaUnidadActivity.class);
            if (id != null) intent.putExtra(FichaUnidadActivity.EXTRA_UNIT_ID, id);
            try (ActivityScenario<FichaUnidadActivity> scenario = ActivityScenario.launch(intent)) {
                onView(withId(R.id.content_error_message)).check(matches(withText(R.string.content_invalid_id)));
                onView(withId(R.id.content_catalog_button)).check(matches(isDisplayed()));
            }
        }
        assertNull(new ProfileRepository(context).getProfile());
    }

    @Test public void invalidModuleAndSemesterExtrasDoNotCrash() {
        Intent module = new Intent(context, ModuloProfesionalActivity.class)
                .putExtra(ModuloProfesionalActivity.EXTRA_MODULE_ID, "mp_99");
        try (ActivityScenario<ModuloProfesionalActivity> scenario = ActivityScenario.launch(module)) {
            onView(withId(R.id.content_error_message)).check(matches(withText(R.string.content_invalid_id)));
            onView(withId(R.id.content_catalog_button)).perform(click());
            onView(withId(R.id.catalog_totals)).check(matches(isDisplayed()));
        }
        Intent route = new Intent(context, RutaFormativaActivity.class)
                .putExtra(RutaFormativaActivity.EXTRA_SEMESTER, 99);
        try (ActivityScenario<RutaFormativaActivity> scenario = ActivityScenario.launch(route)) {
            onView(withId(R.id.semester_spinner)).check(matches(withSpinnerText(semesterLabel(1))));
        }
    }

    @Test public void careerShowsEmptyGalleryAndAllowsLearningAsGuest() {
        try (ActivityScenario<CarreraActivity> scenario = ActivityScenario.launch(CarreraActivity.class)) {
            onView(withId(R.id.gallery_empty)).perform(scrollTo()).check(matches(isDisplayed()));
            onView(withId(R.id.gallery_empty_title)).check(matches(withText(R.string.gallery_empty_title)));
            onView(withId(R.id.career_learn_button)).perform(scrollTo(), click());
            onView(withId(R.id.profile_greeting)).check(matches(withText(R.string.guest_greeting)));
            assertNull(new ProfileRepository(context).getProfile());
        }
    }

    @Test public void browsingPreservesExistingProfileIdentityNameAndCreationTime() {
        ProfileRepository profiles = new ProfileRepository(context);
        profiles.saveName("Estudiante H2");
        LocalProfile before = profiles.getProfile();
        try (ActivityScenario<CarreraActivity> scenario = ActivityScenario.launch(CarreraActivity.class)) {
            onView(withId(R.id.career_catalog_button)).perform(scrollTo(), click());
            selectRow(1);
            selectRow(1);
            onView(withId(R.id.screen_heading)).check(matches(withText("Anatomía Funcional")));
            LocalProfile after = new ProfileRepository(context).getProfile();
            assertEquals(before.getId(), after.getId());
            assertEquals(before.getName(), after.getName());
            assertEquals(before.getCreatedAt(), after.getCreatedAt());
        }
    }

    @Test public void captureRealHitoTwoScreens() throws Exception {
        try (ActivityScenario<CarreraActivity> scenario = ActivityScenario.launch(CarreraActivity.class)) {
            capture("01-nuestra-carrera");
            onView(withId(R.id.gallery_empty)).perform(scrollTo());
            capture("02-galeria-pendiente");
            onView(withId(R.id.career_catalog_button)).perform(scrollTo(), click());
            capture("03-catalogo");
            selectRow(1);
            capture("04-modulo-profesional");
            selectRow(1);
            capture("05-ficha-unidad");
            onView(withId(R.id.unit_route_button)).perform(scrollTo(), click());
            capture("06-ruta-semestre-i");
            onView(withId(R.id.semester_spinner)).perform(click());
            onData(is(semesterLabel(6))).inRoot(isPlatformPopup()).perform(click());
            capture("07-ruta-semestre-vi");
            selectRow(4);
            capture("08-ficha-semestre-vi");
        }
        Intent invalid = new Intent(context, FichaUnidadActivity.class)
                .putExtra(FichaUnidadActivity.EXTRA_UNIT_ID, "ud_inexistente");
        try (ActivityScenario<FichaUnidadActivity> scenario = ActivityScenario.launch(invalid)) {
            capture("09-identificador-invalido");
        }
    }

    private void selectRow(int position) {
        onData(anything()).inAdapterView(withId(R.id.curriculum_list)).atPosition(position).perform(click());
    }

    private String semesterLabel(int semester) {
        return context.getString(R.string.semester_name,
                context.getResources().getStringArray(R.array.semester_numbers)[semester - 1]);
    }

    private void checkExplore() {
        onView(withId(R.id.bottom_navigation)).check((view, error) -> {
            if (error != null) throw error;
            assertTrue(((BottomNavigationView) view).getMenu().findItem(R.id.nav_explore).isChecked());
        });
    }

    private void capture(String name) throws Exception {
        InstrumentationRegistry.getInstrumentation().waitForIdleSync();
        // La cola principal puede estar vacía antes de pintar un desplazamiento.
        // Se espera inactividad; cada evidencia aún requiere revisión visual del fotograma.
        InstrumentationRegistry.getInstrumentation().getUiAutomation().waitForIdle(500, 5000);
        Bitmap screenshot = InstrumentationRegistry.getInstrumentation().getUiAutomation().takeScreenshot();
        assertNotNull(screenshot);
        String output = InstrumentationRegistry.getArguments().getString("additionalTestOutputDir");
        File directory = output == null ? new File(context.getExternalFilesDir(null), "hito-02")
                : new File(output, "hito-02");
        if (!directory.isDirectory() && !directory.mkdirs()) throw new java.io.IOException("No se pudo guardar evidencias");
        try (FileOutputStream stream = new FileOutputStream(new File(directory, name + ".png"))) {
            assertTrue(screenshot.compress(Bitmap.CompressFormat.PNG, 100, stream));
        } finally { screenshot.recycle(); }
    }
}
