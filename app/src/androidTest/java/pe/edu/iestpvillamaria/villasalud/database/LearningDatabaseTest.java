package pe.edu.iestpvillamaria.villasalud.database;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;
import org.junit.*;
import org.junit.runner.RunWith;
import pe.edu.iestpvillamaria.villasalud.data.*;
import pe.edu.iestpvillamaria.villasalud.models.*;
import static org.junit.Assert.*;
@RunWith(AndroidJUnit4.class)
public class LearningDatabaseTest {
    private Context context; private LearningRepository content; private LearningProgressRepository progress;
    @Before public void setup() throws Exception {
        context=InstrumentationRegistry.getInstrumentation().getTargetContext(); context.deleteDatabase(DatabaseSchema.DATABASE_NAME);
        content=new LearningRepository(context); progress=new LearningProgressRepository(context,content.catalog);
    }
    @After public void cleanup() { context.deleteDatabase(DatabaseSchema.DATABASE_NAME); }
    @Test public void browsingDoesNotCreateProfileAndInvalidIdsNeverWrite() {
        assertNull(new ProfileRepository(context).getProfile()); assertNull(progress.read().lastLessonId);
        assertThrows(IllegalArgumentException.class,()->progress.complete("unknown"));
        assertNull(new ProfileRepository(context).getProfile());
    }
    @Test public void guestCompletionIsIdempotentAndPreservesOriginalCompletionDate() {
        String id=content.catalog.lessons.get(0).id; progress.visit(id); assertEquals(0,progress.read().completedCount(content.catalog.lessons));
        assertEquals("",new ProfileRepository(context).getProfile().getName()); progress.complete(id);
        long first=completionDate(id); progress.complete(id); assertEquals(first,completionDate(id));
        assertEquals(1,progress.read().completedCount(content.catalog.lessons)); assertEquals(4,progress.read().percent(content.catalog.lessons));
        try(VillaSaludDbHelper h=new VillaSaludDbHelper(context); Cursor c=h.getReadableDatabase().rawQuery("SELECT COUNT(*) FROM lesson_progress",null)) {
            c.moveToFirst(); assertEquals(1,c.getInt(0));
        }
    }
    @Test public void reopenedRepositoryKeepsLastVisitAndNameChangesKeepProgress() {
        ProfileRepository profile=new ProfileRepository(context); profile.saveName("Estudiante H2"); LocalProfile before=profile.getProfile();
        String first=content.catalog.lessons.get(0).id, second=content.catalog.lessons.get(1).id;
        progress.complete(first); progress.visit(second);
        LearningProgress restored=new LearningProgressRepository(context,content.catalog).read();
        assertEquals(second,restored.lastLessonId); assertEquals(1,restored.completedCount(content.catalog.lessons));
        assertEquals(before.getName(),profile.getProfile().getName()); assertEquals(before.getCreatedAt(),profile.getProfile().getCreatedAt());
        profile.saveName("Nuevo nombre"); profile.saveName("");
        assertEquals(before.getId(),profile.getProfile().getId()); assertEquals(1,progress.read().completedCount(content.catalog.lessons));
    }
    @Test public void migratesVersionOneWithoutChangingExistingProfileOrSeedingProgress() {
        try(SQLiteDatabase db=context.openOrCreateDatabase(DatabaseSchema.DATABASE_NAME,0,null)) {
            db.execSQL(DatabaseSchema.CREATE_PROFILE);
            db.execSQL("INSERT INTO local_profile VALUES (1, 'Perfil anterior', 123, 456)"); db.setVersion(1);
        }
        try(VillaSaludDbHelper h=new VillaSaludDbHelper(context)) { assertEquals(2,h.getWritableDatabase().getVersion()); }
        LocalProfile profile=new ProfileRepository(context).getProfile(); assertEquals("Perfil anterior",profile.getName()); assertEquals(123,profile.getCreatedAt());
        assertEquals(0,progress.read().completedCount(content.catalog.lessons));
        progress.complete(content.catalog.lessons.get(0).id); assertEquals("Perfil anterior",new ProfileRepository(context).getProfile().getName());
    }
    @Test public void completingAllLessonsProducesOneHundredPercentAndEightCompleteUnits() {
        for(LearningLesson l:content.catalog.lessons) progress.complete(l.id);
        LearningProgress result=progress.read(); assertEquals(24,result.completedCount(content.catalog.lessons)); assertEquals(100,result.percent(content.catalog.lessons));
        for(LearningUnit u:content.catalog.units) assertEquals(100,result.percent(content.catalog.lessonsFor(u.id)));
    }
    private long completionDate(String id) {
        try(VillaSaludDbHelper h=new VillaSaludDbHelper(context); Cursor c=h.getReadableDatabase().rawQuery("SELECT completed_at FROM lesson_progress WHERE lesson_id = ?",new String[]{id})) {
            assertTrue(c.moveToFirst()); return c.getLong(0);
        }
    }
}
