package pe.edu.iestpvillamaria.villasalud.database;

/** Única fuente de nombres SQL y de la versión del esquema. */
public final class DatabaseSchema {
    public static final String DATABASE_NAME = "villasalud.db";
    public static final int DATABASE_VERSION = 2;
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

    public static final String PROGRESS_TABLE = "lesson_progress";
    public static final String CREATE_PROGRESS = "CREATE TABLE " + PROGRESS_TABLE + " ("
            + "lesson_id TEXT PRIMARY KEY NOT NULL, profile_id INTEGER NOT NULL CHECK (profile_id = 1), "
            + "completed INTEGER NOT NULL DEFAULT 0 CHECK (completed IN (0,1)), "
            + "completed_at INTEGER, last_visited_at INTEGER NOT NULL, "
            + "CHECK ((completed = 0 AND completed_at IS NULL) OR (completed = 1 AND completed_at IS NOT NULL)), "
            + "FOREIGN KEY (profile_id) REFERENCES " + PROFILE_TABLE + "(" + ID + "))";

    private DatabaseSchema() { }
}
