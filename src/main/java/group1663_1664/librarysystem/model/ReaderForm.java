package group1663_1664.librarysystem.model;

import group1663_1664.librarysystem.enums.FormStatus;
import java.io.Serializable;
import java.time.LocalDate;

public class ReaderForm implements Serializable {
    private String id;
    private String applicantName;
    private String desiredUsername;
    private String desiredPassword;
    private String personalInfo;
    private LocalDate submissionDate;
    private FormStatus status;

    public void setSubmissionDate(LocalDate submissionDate) { this.submissionDate = submissionDate; }

    public ReaderForm(String id, String applicantName, String desiredUsername, String desiredPassword, String personalInfo) {
        this.id = id;
        this.applicantName = applicantName;
        this.desiredUsername = desiredUsername;
        this.desiredPassword = desiredPassword;
        this.personalInfo = personalInfo;
        this.submissionDate = LocalDate.now();
        this.status = FormStatus.PENDING;
    }

    public String getId() { return id; }
    public String getApplicantName() { return applicantName; }
    public String getDesiredUsername() { return desiredUsername; }
    public String getDesiredPassword() { return desiredPassword; }
    public String getPersonalInfo() { return personalInfo; }
    public LocalDate getSubmissionDate() { return submissionDate; }
    public FormStatus getStatus() { return status; }
    public void setStatus(FormStatus status) { this.status = status; }
}