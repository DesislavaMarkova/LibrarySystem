package group1663_1664.librarysystem.model;

import group1663_1664.librarysystem.enums.FormStatus;
import java.time.LocalDate;

public class ReaderForm {
    private String id, applicantName, desiredUsername, desiredPassword, personalInfo;
    private LocalDate submissionDate = LocalDate.now();
    private FormStatus status = FormStatus.PENDING;

    public ReaderForm(String id, String applicantName, String desiredUsername, String desiredPassword, String personalInfo) {
        this.id = id;
        this.applicantName = applicantName;
        this.desiredUsername = desiredUsername;
        this.desiredPassword = desiredPassword;
        this.personalInfo = personalInfo;
    }

    public String getId() { return id; }
    public String getApplicantName() { return applicantName; }
    public String getDesiredUsername() { return desiredUsername; }
    public String getDesiredPassword() { return desiredPassword; }
    public String getPersonalInfo() { return personalInfo; }
    public LocalDate getSubmissionDate() { return submissionDate; }
    public void setSubmissionDate(LocalDate d) { this.submissionDate = d; }
    public FormStatus getStatus() { return status; }
    public void setStatus(FormStatus status) { this.status = status; }
}