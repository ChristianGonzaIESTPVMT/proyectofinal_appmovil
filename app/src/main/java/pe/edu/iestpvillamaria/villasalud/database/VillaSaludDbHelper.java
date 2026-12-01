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
    }

    @Override
    public void onUpgrade(SQLiteDatabase database, int oldVersion, int newVersion) {
        // La primera versión no tiene migraciones. Al subir DATABASE_VERSION, añadir aquí
        // ALTER TABLE / CREATE TABLE por versión y su prueba de conservación de datos.
        // Nunca borrar ni recrear el perfil o el futuro progreso del usuario.
        throw new IllegalStateException("Falta una migración aditiva para esta versión");
    }
}
