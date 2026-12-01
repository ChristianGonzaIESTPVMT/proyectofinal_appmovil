package pe.edu.iestpvillamaria.villasalud.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Información actualizable en assets/content/institutional_info.json. */
public final class InstitutionalInfo {
    public final String institution;
    public final String program;
    public final String qualification;
    public final String description;
    public final String address;
    public final String phone;
    public final String daySchedule;
    public final String nightSchedule;
    public final String officialUrl;
    public final String institutionalSource;
    public final String curriculumSource;
    public final String curriculumStatus;
    public final List<String> trainingProfile;
    public final List<String> careerFields;
    public final List<String> historicalReferences;
    public final int durationYears;
    public final int semesterCount;
    public final int totalCredits;
    public final int totalHours;
    public final int specificCredits;
    public final int specificHours;
    public final int transversalHours;

    public InstitutionalInfo(String institution, String program, String qualification,
            String description, String address, String phone, String daySchedule,
            String nightSchedule, String officialUrl, String institutionalSource,
            String curriculumSource, String curriculumStatus, List<String> trainingProfile,
            List<String> careerFields, List<String> historicalReferences, int durationYears,
            int semesterCount, int totalCredits, int totalHours, int specificCredits,
            int specificHours, int transversalHours) {
        this.institution = institution;
        this.program = program;
        this.qualification = qualification;
        this.description = description;
        this.address = address;
        this.phone = phone;
        this.daySchedule = daySchedule;
        this.nightSchedule = nightSchedule;
        this.officialUrl = officialUrl;
        this.institutionalSource = institutionalSource;
        this.curriculumSource = curriculumSource;
        this.curriculumStatus = curriculumStatus;
        this.trainingProfile = Collections.unmodifiableList(new ArrayList<>(trainingProfile));
        this.careerFields = Collections.unmodifiableList(new ArrayList<>(careerFields));
        this.historicalReferences = Collections.unmodifiableList(new ArrayList<>(historicalReferences));
        this.durationYears = durationYears;
        this.semesterCount = semesterCount;
        this.totalCredits = totalCredits;
        this.totalHours = totalHours;
        this.specificCredits = specificCredits;
        this.specificHours = specificHours;
        this.transversalHours = transversalHours;
    }
}
