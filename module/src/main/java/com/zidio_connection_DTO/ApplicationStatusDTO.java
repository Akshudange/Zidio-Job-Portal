package com.zidio_connection_DTO;


import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class ApplicationStatusDTO {

    private int totalJobApplications;
    private int shortlisted;
    private int rejected;
    private int pendingApplications;
    private int interviewProcess;

}
