package com.zidio_connection_DTO;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Setter
@Getter
public class JobStatusDTO {

    private int totalJobs;
    private int internships;
    private int fullTimes;
    private int contractual;
    private int partTime;
    private int freelance;

}
