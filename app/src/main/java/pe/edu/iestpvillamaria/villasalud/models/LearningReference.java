package pe.edu.iestpvillamaria.villasalud.models;
public final class LearningReference {
    public final String id, title, organization, url, consultedOn;
    public LearningReference(String id, String title, String organization, String url, String consultedOn) {
        this.id=id;
        this.title=title;
        this.organization=organization;
        this.url=url;
        this.consultedOn=consultedOn;
    }
}
