package com.jobPortal.Entity;


import jakarta.persistence.*;

import javax.xml.crypto.dsig.spec.XSLTTransformParameterSpec;

@Entity
@Table
public class Jobseeker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private Long userId;
    private String jobseekerFullName;
    private String jobseekerEmail;
    private String universityName;
    private String educationalStream;
    private String passoutYear;
    private String skill;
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

    public String getJobseekerFullName() {
        return jobseekerFullName;
    }

    public void setJobseekerFullName(String jobseekerFullName) {
        this.jobseekerFullName = jobseekerFullName;
    }

    public String getJobseekerEmail() {
        return jobseekerEmail;
    }

    public void setJobseekerEmail(String jobseekerEmail) {
        this.jobseekerEmail = jobseekerEmail;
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

    public String getSkill() {
        return skill;
    }

    public void setSkill(String skill) {
        this.skill = skill;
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
