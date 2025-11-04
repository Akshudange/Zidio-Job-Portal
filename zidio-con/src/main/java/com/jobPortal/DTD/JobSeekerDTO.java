package com.jobPortal.DTD;

public class JobSeekerDTO {

    private Long id;
    private Long userId;
    private String jobSeekerFullName;
    private String jobSeekerEmail;
    private String universityName;
    private String educationalStream;
    private String passoutYear;
    private String skills;
    private String resumeUrl;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getJobSeekerFullName() {
        return jobSeekerFullName;
    }

    public void setJobSeekerFullName(String jobSeekerFullName) {
        this.jobSeekerFullName = jobSeekerFullName;
    }

    public String getJobSeekerEmail() {
        return jobSeekerEmail;
    }

    public void setJobSeekerEmail(String jobSeekerEmail) {
        this.jobSeekerEmail = jobSeekerEmail;
    }

    public String getUniversityName() {
        return universityName;
    }

    public void setUniversityName(String universityName) {
        this.universityName = universityName;
    }

    public String getEducationalStream() {
        return educationalStream;
    }

    public void setEducationalStream(String educationalStream) {
        this.educationalStream = educationalStream;
    }

    public String getPassoutYear() {
        return passoutYear;
    }

    public void setPassoutYear(String passoutYear) {
        this.passoutYear = passoutYear;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public String getResumeUrl() {
        return resumeUrl;
    }

    public void setResumeUrl(String resumeUrl) {
        this.resumeUrl = resumeUrl;
    }

    public String getCertificateJpg() {
        return certificateJpg;
    }

    public void setCertificateJpg(String certificateJpg) {
        this.certificateJpg = certificateJpg;
    }

    private String certificateJpg;



}
