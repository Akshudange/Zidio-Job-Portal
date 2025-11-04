package com.zidio_connection_DTO;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserStatusDTO {

    private int totalJobseekers;
    private int totalRecruiters;
    private int blockedUsers;

    public int getTotalJobseekers() {
        return totalJobseekers;
    }

    public void setTotalJobseekers(int totalJobseekers) {
        this.totalJobseekers = totalJobseekers;
    }

    public int getTotalRecruiters() {
        return totalRecruiters;
    }

    public void setTotalRecruiters(int totalRecruiters) {
        this.totalRecruiters= totalRecruiters;
    }

    public int getBlockedUsers() {
        return blockedUsers;
    }

    public void setBlockedUsers(int blockedUsers) {
        this.blockedUsers = blockedUsers;
    }
}
