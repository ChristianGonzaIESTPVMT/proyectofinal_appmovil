package pe.edu.iestpvillamaria.villasalud.data;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.HashSet;
import java.util.Set;
import pe.edu.iestpvillamaria.villasalud.database.DatabaseSchema;
import pe.edu.iestpvillamaria.villasalud.database.VillaSaludDbHelper;
import pe.edu.iestpvillamaria.villasalud.models.LearningCatalog;
import pe.edu.iestpvillamaria.villasalud.models.LearningProgress;

/** Operaciones SQL pequeñas: lectura, visita y finalización idempotente del perfil local único. */
public final class LearningProgressRepository {
    private final Context context;
    private final LearningCatalog catalog;
    public LearningProgressRepository(Context context,LearningCatalog catalog) {
        this.context=context.getApplicationContext(); this.catalog=catalog;
    }
    public LearningProgress read() {
        Set<String> completed=new HashSet<>(); String last=null;
        try(VillaSaludDbHelper helper=new VillaSaludDbHelper(context);
            Cursor cursor=helper.getReadableDatabase().query(DatabaseSchema.PROGRESS_TABLE,
                    new String[]{"lesson_id","completed"},"profile_id = 1",null,null,null,"last_visited_at DESC, rowid DESC")) {
            while(cursor.moveToNext()) {
                String id=cursor.getString(0);
                if(catalog.findLesson(id)==null) continue;
                if(last==null) last=id;
                if(cursor.getInt(1)==1) completed.add(id);
            }
        }
        return new LearningProgress(completed,last);
    }
    public void visit(String id) { write(id,false); }
    public void complete(String id) { write(id,true); }
    private void write(String id,boolean complete) {
        if(catalog.findLesson(id)==null) throw new IllegalArgumentException("Lección desconocida");
        long now=System.currentTimeMillis();
        try(VillaSaludDbHelper helper=new VillaSaludDbHelper(context)) {
            SQLiteDatabase db=helper.getWritableDatabase(); db.beginTransaction();
            try {
                // Crear invitado solo al aprender; IGNORE conserva nombre, ID y fecha de H1/H2.
                ContentValues profile=new ContentValues(); profile.put(DatabaseSchema.ID,1);
                profile.put(DatabaseSchema.NAME,""); profile.put(DatabaseSchema.CREATED_AT,now); profile.put(DatabaseSchema.UPDATED_AT,now);
                db.insertWithOnConflict(DatabaseSchema.PROFILE_TABLE,null,profile,SQLiteDatabase.CONFLICT_IGNORE);
                ContentValues progress=new ContentValues(); progress.put("lesson_id",id); progress.put("profile_id",1);
                progress.put("last_visited_at",now); progress.put("completed",0);
                db.insertWithOnConflict(DatabaseSchema.PROGRESS_TABLE,null,progress,SQLiteDatabase.CONFLICT_IGNORE);
                // Garantizar orden de visitas incluso si dos aperturas ocurren en el mismo milisegundo.
                db.execSQL("UPDATE "+DatabaseSchema.PROGRESS_TABLE+" SET last_visited_at = "
                        +"MAX(?, (SELECT COALESCE(MAX(last_visited_at),0)+1 FROM "+DatabaseSchema.PROGRESS_TABLE+")) WHERE lesson_id = ?",new Object[]{now,id});
                if(complete) db.execSQL("UPDATE "+DatabaseSchema.PROGRESS_TABLE
                        +" SET completed = 1, completed_at = ? WHERE lesson_id = ? AND completed = 0",new Object[]{now,id});
                db.setTransactionSuccessful();
            } finally { db.endTransaction(); }
        }
    }
}
