package pe.edu.iestpvillamaria.villasalud.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabase;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import pe.edu.iestpvillamaria.villasalud.data.ProfileRepository;
import pe.edu.iestpvillamaria.villasalud.models.LocalProfile;

import static org.junit.Assert.*;

/** Solo en el dispositivo de pruebas: reinicia la BD antes y después de cada caso. */
@RunWith(AndroidJUnit4.class)
public class ProfileDatabaseTest {
    private Context context;

    @Before public void setUp() {
        context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        context.deleteDatabase(DatabaseSchema.DATABASE_NAME);
    }

    @After public void tearDown() {
        context.deleteDatabase(DatabaseSchema.DATABASE_NAME);
    }

    @Test public void readingAsGuestDoesNotInsertProfile() {
        assertNull(new ProfileRepository(context).getProfile());
        assertEquals(0, countProfiles());
    }

    @Test public void persistsAcrossHelperAndRepositoryReopening() {
        new ProfileRepository(context).saveName("  Ana   María  ");
        LocalProfile profile = new ProfileRepository(context).getProfile();
        assertNotNull(profile);
        assertEquals("Ana María", profile.getName());
        assertEquals(DatabaseSchema.LOCAL_PROFILE_ID, profile.getId());
    }

    @Test public void editingPreservesIdentityAndDoesNotDuplicate() {
        ProfileRepository repository = new ProfileRepository(context);
        repository.saveName("Ana");
        LocalProfile original = repository.getProfile();
        repository.saveName("María");
        repository.saveName("María");
        LocalProfile edited = repository.getProfile();
        assertEquals(original.getId(), edited.getId());
        assertEquals(original.getCreatedAt(), edited.getCreatedAt());
        assertEquals(1, countProfiles());
    }

    @Test public void clearingNameKeepsSameProfile() {
        ProfileRepository repository = new ProfileRepository(context);
        repository.saveName("Ana");
        long originalId = repository.getProfile().getId();
        repository.saveName("   ");
        assertEquals(originalId, repository.getProfile().getId());
        assertEquals("", repository.getProfile().getName());
        assertEquals(1, countProfiles());
    }

    @Test public void rejectsInvalidNameWithoutOverwriting() {
        ProfileRepository repository = new ProfileRepository(context);
        repository.saveName("Ana");
        assertThrows(IllegalArgumentException.class, () -> repository.saveName("a".repeat(31)));
        assertEquals("Ana", repository.getProfile().getName());
    }

    @Test public void sqlConstraintRejectsSecondProfile() {
        try (VillaSaludDbHelper helper = new VillaSaludDbHelper(context)) {
            ContentValues values = new ContentValues();
            values.put(DatabaseSchema.ID, 2);
            values.put(DatabaseSchema.NAME, "Otro");
            values.put(DatabaseSchema.CREATED_AT, 1L);
            values.put(DatabaseSchema.UPDATED_AT, 1L);
            assertThrows(SQLiteConstraintException.class, () ->
                    helper.getWritableDatabase().insertOrThrow(DatabaseSchema.PROFILE_TABLE, null, values));
        }
    }

    @Test public void versionAndOnlyNecessaryTableAreCreated() {
        try (VillaSaludDbHelper helper = new VillaSaludDbHelper(context)) {
            SQLiteDatabase database = helper.getReadableDatabase();
            assertEquals(DatabaseSchema.DATABASE_VERSION, database.getVersion());
            try (Cursor cursor = database.rawQuery("SELECT name FROM sqlite_master WHERE type = 'table' "
                    + "AND name NOT LIKE 'android_%' AND name NOT LIKE 'sqlite_%'", null)) {
                assertEquals(1, cursor.getCount());
                assertTrue(cursor.moveToFirst());
                assertEquals(DatabaseSchema.PROFILE_TABLE, cursor.getString(0));
            }
        }
    }

    private int countProfiles() {
        try (VillaSaludDbHelper helper = new VillaSaludDbHelper(context);
             Cursor cursor = helper.getReadableDatabase().rawQuery(
                     "SELECT COUNT(*) FROM " + DatabaseSchema.PROFILE_TABLE, null)) {
            cursor.moveToFirst();
            return cursor.getInt(0);
        }
    }
}
