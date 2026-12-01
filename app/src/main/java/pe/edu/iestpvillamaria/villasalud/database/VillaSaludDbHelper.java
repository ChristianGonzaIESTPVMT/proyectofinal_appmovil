package pe.edu.iestpvillamaria.villasalud.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public final class VillaSaludDbHelper extends SQLiteOpenHelper {
    public VillaSaludDbHelper(Context context) {
        super(context.getApplicationContext(), DatabaseSchema.DATABASE_NAME, null,
                DatabaseSchema.DATABASE_VERSION);
    }

    @Override
    public void onConfigure(SQLiteDatabase database) {
        super.onConfigure(database);
        database.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase database) {
        database.execSQL(DatabaseSchema.CREATE_PROFILE);
        database.execSQL(DatabaseSchema.CREATE_PROGRESS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase database, int oldVersion, int newVersion) {
        // Migración 1 → 2: solo añade la tabla de Aprende. No modifica ni borra el perfil.
        if (oldVersion == 1 && newVersion == 2) {
            database.execSQL(DatabaseSchema.CREATE_PROGRESS);
            return;
        }
        throw new IllegalStateException("Falta una migración aditiva para esta versión");
    }
}
