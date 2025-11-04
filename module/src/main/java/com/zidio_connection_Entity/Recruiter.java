package com.zidio_connection_Entity;


import jakarta.persistence.*;

@Entity
@Table (name = "recruiters")
public class Recruiter {

@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long Id;
    private Long userId;
    private String recruitername;
    private String companyName;
    private String recruiterCompanyEmail;
    private String recruiterPhone;
    private String companyWebsite;

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getRecruitername() {
        return recruitername;
    }

    public void setRecruitername(String recruitername) {
        this.recruitername = recruitername;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getRecruiterCompanyEmail() {
        return recruiterCompanyEmail;
    }

    public void setRecruiterCompanyEmail(String recruiterCompanyEmail) {
        this.recruiterCompanyEmail = recruiterCompanyEmail;
    }

    public String getRecruiterPhone() {
        return recruiterPhone;
    }

    public void setRecruiterPhone(String recruiterPhone) {
        this.recruiterPhone = recruiterPhone;
    }

    public String getCompanyWebsite() {
        return companyWebsite;
    }

    public void setCompanyWebsite(String companyWebsite) {
        this.companyWebsite = companyWebsite;
    }

    public String getCompanyLocation() {
        return companyLocation;
    }

    public void setCompanyLocation(String companyLocation) {
        this.companyLocation = companyLocation;
    }

    private String companyLocation;

}
