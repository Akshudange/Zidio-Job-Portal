package com.jobPortal.DTD;

public class RecruiterDTO {

    public String email;
    public String companyName;
    public String contactNumber;
    public String website;

    public RecruiterDTO() {};
    public RecruiterDTO(String email, String companyName, String contactNumber, String website){
        this.email = email;
        this.companyName = companyName;
        this.contactNumber = contactNumber;
        this.website = website;
    };
}
