package pe.edu.iestpvillamaria.villasalud.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import pe.edu.iestpvillamaria.villasalud.database.DatabaseSchema;
import pe.edu.iestpvillamaria.villasalud.database.VillaSaludDbHelper;
import pe.edu.iestpvillamaria.villasalud.models.LocalProfile;
import pe.edu.iestpvillamaria.villasalud.utils.ProfileValidator;

/** Operaciones SQL pequeñas. No guarda referencias a Activities ni conexiones abiertas. */
public final class ProfileRepository {
    private final Context context;

    public ProfileRepository(Context context) {
        this.context = context.getApplicationContext();
    }

    /** Consultar no crea perfiles: entrar como invitado no requiere un registro. */
    public LocalProfile getProfile() {
        try (VillaSaludDbHelper helper = new VillaSaludDbHelper(context)) {
            SQLiteDatabase database = helper.getReadableDatabase();
            try (Cursor cursor = database.query(DatabaseSchema.PROFILE_TABLE,
                    new String[]{DatabaseSchema.ID, DatabaseSchema.NAME, DatabaseSchema.CREATED_AT},
                    DatabaseSchema.ID + " = ?", new String[]{"1"}, null, null, null)) {
                if (!cursor.moveToFirst()) return null;
                return new LocalProfile(cursor.getLong(0), cursor.getString(1), cursor.getLong(2));
            }
        }
    }

    public void saveName(String input) {
        if (ProfileValidator.validate(input) != ProfileValidator.Error.NONE) {
            throw new IllegalArgumentException("Nombre no válido");
        }
        try (VillaSaludDbHelper helper = new VillaSaludDbHelper(context)) {
            SQLiteDatabase database = helper.getWritableDatabase();
            ContentValues values = new ContentValues();
            values.put(DatabaseSchema.NAME, ProfileValidator.normalize(input));
            values.put(DatabaseSchema.UPDATED_AT, System.currentTimeMillis());
            database.beginTransaction();
            try {
                int changed = database.update(DatabaseSchema.PROFILE_TABLE, values,
                        DatabaseSchema.ID + " = ?", new String[]{"1"});
                if (changed == 0) {
                    values.put(DatabaseSchema.ID, DatabaseSchema.LOCAL_PROFILE_ID);
                    values.put(DatabaseSchema.CREATED_AT, System.currentTimeMillis());
                    database.insertOrThrow(DatabaseSchema.PROFILE_TABLE, null, values);
                }
                // UPDATE conserva la identidad; no se usa REPLACE ni se eliminan otros datos.
                database.setTransactionSuccessful();
            } finally {
                database.endTransaction();
            }
        }
    }
}
