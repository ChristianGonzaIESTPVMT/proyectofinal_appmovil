package pe.edu.iestpvillamaria.villasalud.database;

/** Única fuente de nombres SQL y de la versión del esquema. */
public final class DatabaseSchema {
    public static final String DATABASE_NAME = "villasalud.db";
    public static final int DATABASE_VERSION = 1;
    public static final String PROFILE_TABLE = "local_profile";
    public static final String ID = "_id";
    public static final String NAME = "display_name";
    public static final String CREATED_AT = "created_at";
    public static final String UPDATED_AT = "updated_at";
    public static final long LOCAL_PROFILE_ID = 1L;

    // CHECK garantiza un solo perfil incluso si otro código intenta insertar un segundo id.
    public static final String CREATE_PROFILE = "CREATE TABLE " + PROFILE_TABLE + " ("
            + ID + " INTEGER PRIMARY KEY CHECK (" + ID + " = 1), "
            + NAME + " TEXT NOT NULL DEFAULT '' CHECK (length(" + NAME + ") <= 30), "
            + CREATED_AT + " INTEGER NOT NULL, " + UPDATED_AT + " INTEGER NOT NULL)";

    private DatabaseSchema() { }
}
