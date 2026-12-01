package pe.edu.iestpvillamaria.villasalud.models;

/** Identidad local estable; el nombre puede cambiar sin cambiar el id. */
public final class LocalProfile {
    private final long id;
    private final String name;
    private final long createdAt;

    public LocalProfile(long id, String name, long createdAt) {
        this.id = id;
        this.name = name;
        this.createdAt = createdAt;
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public long getCreatedAt() { return createdAt; }
}
