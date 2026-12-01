package pe.edu.iestpvillamaria.villasalud.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;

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
import java.io.IOException;
import java.util.ArrayList;

import pe.edu.iestpvillamaria.villasalud.R;
import pe.edu.iestpvillamaria.villasalud.data.ProfileRepository;
import pe.edu.iestpvillamaria.villasalud.database.DatabaseSchema;
import pe.edu.iestpvillamaria.villasalud.ui.inicio.InicioActivity;
import pe.edu.iestpvillamaria.villasalud.ui.perfil.PerfilActivity;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.pressBack;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;
import static org.junit.Assert.*;

/** Pruebas sobre el APK real. Usar un emulador de desarrollo sin datos personales. */
@RunWith(AndroidJUnit4.class)
public class NavigationTest {
    private Context context;

    @Before public void setUp() {
        context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        context.deleteDatabase(DatabaseSchema.DATABASE_NAME);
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

    @Test public void discoveryRouteReachesItsModulesWithoutProfile() {
        try (ActivityScenario<InicioActivity> scenario = ActivityScenario.launch(InicioActivity.class)) {
            onView(withId(R.id.discover_button)).perform(scrollTo(), click());
            checkNavigation(R.id.nav_explore);
            for (int title : new int[]{R.string.career_title, R.string.competencies_card_title,
                    R.string.instruments_title}) {
                onView(withText(title)).perform(scrollTo(), click());
                if (title == R.string.career_title) {
                    onView(withId(R.id.career_program)).check(matches(withText(R.string.program)));
                } else if (title == R.string.competencies_card_title) {
                    onView(withId(R.id.catalog_totals)).check(matches(isDisplayed()));
                } else {
                    onView(withText(R.string.pending_label)).check(matches(isDisplayed()));
                }
                checkNavigation(R.id.nav_explore);
                pressBack();
                onView(withId(R.id.dashboard_title)).check(matches(withText(R.string.explore_title)));
            }
            assertNull(new ProfileRepository(context).getProfile());
        }
    }

    @Test public void learningRouteReachesAllEducationalModulesAsGuest() {
        try (ActivityScenario<InicioActivity> scenario = ActivityScenario.launch(InicioActivity.class)) {
            onView(withId(R.id.learn_button)).perform(scrollTo(), click());
            onView(withId(R.id.profile_greeting)).check(matches(withText(R.string.guest_greeting)));
            for (int title : new int[]{R.string.units_title, R.string.instruments_title,
                    R.string.activities_title, R.string.quizzes_title}) {
                onView(withText(title)).perform(scrollTo(), click());
                if (title == R.string.units_title) onView(withId(R.id.screen_heading)).check(matches(withText(R.string.learning_catalog)));
                else onView(withText(R.string.pending_label)).check(matches(isDisplayed()));
                checkNavigation(R.id.nav_learn);
                pressBack();
            }
            onView(withText(R.string.progress_title)).perform(scrollTo(), click());
            checkNavigation(R.id.nav_progress);
            onView(withText(R.string.progress_empty_title)).check(matches(isDisplayed()));
            assertNull(new ProfileRepository(context).getProfile());
        }
    }

    @Test public void switchesRoutesAndReturnsHomeWithoutAccumulatingScreens() {
        try (ActivityScenario<InicioActivity> scenario = ActivityScenario.launch(InicioActivity.class)) {
            for (int round = 0; round < 3; round++) {
                for (int destination : new int[]{R.id.nav_explore, R.id.nav_learn, R.id.nav_progress}) {
                    onView(withId(destination)).perform(click());
                    checkNavigation(destination);
                    // Pulsar otra vez el destino actual debe conservar la instancia.
                    onView(withId(destination)).perform(click());
                }
            }
            pressBack();
            onView(withId(R.id.discover_button)).check(matches(isDisplayed()));
            checkNavigation(R.id.nav_home);
        }
    }

    @Test public void profileIsOptionalAndCanBeSkippedWithoutCreatingRecord() {
        try (ActivityScenario<InicioActivity> scenario = ActivityScenario.launch(InicioActivity.class)) {
            openProfile();
            onView(withId(R.id.guest_button)).perform(scrollTo(), click());
            onView(withId(R.id.profile_greeting)).check(matches(withText(R.string.guest_greeting)));
            assertNull(new ProfileRepository(context).getProfile());
        }
    }

    @Test public void savesEditsAndRestoresNameAfterActivityRelaunch() {
        try (ActivityScenario<InicioActivity> scenario = ActivityScenario.launch(InicioActivity.class)) {
            openProfile();
            onView(withId(R.id.profile_name)).perform(replaceText("  Ana   Maria  "), closeSoftKeyboard());
            onView(withId(R.id.save_profile_button)).perform(scrollTo(), click());
            onView(withId(R.id.profile_greeting)).check(matches(withText("Hola, Ana Maria")));
            long profileId = new ProfileRepository(context).getProfile().getId();
            onView(withId(R.id.profile_button)).perform(scrollTo(), click());
            onView(withId(R.id.profile_name)).perform(replaceText("Estudiante"), closeSoftKeyboard());
            onView(withId(R.id.save_profile_button)).perform(scrollTo(), click());
            assertEquals(profileId, new ProfileRepository(context).getProfile().getId());
            onView(withId(R.id.nav_home)).perform(click());
            scenario.recreate();
            onView(withId(R.id.nav_learn)).perform(click());
            onView(withId(R.id.profile_greeting)).check(matches(withText("Hola, Estudiante")));
        }
    }

    @Test public void profileValidationPreventsOversizedName() {
        try (ActivityScenario<InicioActivity> scenario = ActivityScenario.launch(InicioActivity.class)) {
            openProfile();
            onView(withId(R.id.profile_name)).perform(replaceText("a".repeat(31)), closeSoftKeyboard());
            onView(withId(R.id.save_profile_button)).perform(scrollTo(), click());
            onView(withId(R.id.profile_name)).check(matches(hasErrorText(context.getString(R.string.profile_too_long))));
            assertNull(new ProfileRepository(context).getProfile());
        }
    }

    @Test public void profileDraftSurvivesActivityRecreation() {
        try (ActivityScenario<PerfilActivity> scenario = ActivityScenario.launch(PerfilActivity.class)) {
            onView(withId(R.id.profile_name)).perform(replaceText("Borrador"), closeSoftKeyboard());
            scenario.recreate();
            onView(withId(R.id.profile_name)).check(matches(withText("Borrador")));
            assertNull(new ProfileRepository(context).getProfile());
        }
    }

    @Test public void detailTabSelectionClearsDetailAndKeepsCorrectRoute() {
        try (ActivityScenario<InicioActivity> scenario = ActivityScenario.launch(InicioActivity.class)) {
            onView(withId(R.id.nav_explore)).perform(click());
            onView(withText(R.string.career_title)).perform(scrollTo(), click());
            onView(withId(R.id.nav_learn)).perform(click());
            checkNavigation(R.id.nav_learn);
            onView(withText(R.string.instruments_title)).perform(scrollTo(), click());
            onView(withId(R.id.nav_learn)).perform(click());
            onView(withId(R.id.dashboard_title)).check(matches(withText(R.string.learn_title)));
            pressBack();
            checkNavigation(R.id.nav_home);
        }
    }

    @Test public void captureRealHitoOneScreens() throws IOException {
        try (ActivityScenario<InicioActivity> scenario = ActivityScenario.launch(InicioActivity.class)) {
            capture("01-inicio");
            onView(withId(R.id.nav_explore)).perform(click());
            capture("02-explora");
            onView(withText(R.string.instruments_title)).perform(scrollTo(), click());
            capture("03-modulo-pendiente");
            onView(withId(R.id.nav_learn)).perform(click());
            capture("04-aprende-invitado");
            onView(withId(R.id.profile_button)).perform(scrollTo(), click());
            capture("05-perfil-opcional");
            onView(withId(R.id.profile_name)).perform(replaceText("Estudiante"), closeSoftKeyboard());
            onView(withId(R.id.save_profile_button)).perform(scrollTo(), click());
            capture("06-aprende-perfil");
            onView(withId(R.id.nav_progress)).perform(click());
            capture("07-progreso-inicial");
        }
    }

    private void openProfile() {
        onView(withId(R.id.nav_learn)).perform(click());
        onView(withId(R.id.profile_button)).perform(scrollTo(), click());
    }

    private void checkNavigation(int destination) {
        onView(withId(R.id.bottom_navigation)).check((view, error) -> {
            if (error != null) throw error;
            assertTrue(((BottomNavigationView) view).getMenu().findItem(destination).isChecked());
        });
    }

    private void capture(String name) throws IOException {
        InstrumentationRegistry.getInstrumentation().waitForIdleSync();
        Bitmap screenshot = InstrumentationRegistry.getInstrumentation().getUiAutomation().takeScreenshot();
        assertNotNull(screenshot);
        // AGP puede recuperar este directorio antes de desinstalar el APK de pruebas.
        String output = InstrumentationRegistry.getArguments().getString("additionalTestOutputDir");
        File directory = output == null ? new File(context.getExternalFilesDir(null), "hito-01")
                : new File(output);
        if (!directory.isDirectory() && !directory.mkdirs()) throw new IOException("No se pudo crear evidencias");
        try (FileOutputStream stream = new FileOutputStream(new File(directory, name + ".png"))) {
            assertTrue(screenshot.compress(Bitmap.CompressFormat.PNG, 100, stream));
        } finally {
            screenshot.recycle();
        }
    }
}
