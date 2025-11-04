package com.zidio_connection_Entity;


import com.zidio_connection_Enum.SubPlanDuration;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "sub_plan")

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SubcriptionPlan {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    private String planName;
    private Double price;
    private String currency;
    private SubPlanDuration duration;
    private String features;


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getPlanName() {
        return planName;
    }
    public void setPlanName(String planName) {
        this.planName = planName;
    }
    public Double getPrice() {
        return price;
    }
    public void setPrice(Double price) {
        this.price = price;
    }
    public String getCurrency() {
        return currency;
    }
    public void setCurrency(String currency) {
        this.currency = currency;
    }
    public SubPlanDuration getDuration() {
        return duration;
    }
    public void setDuration(SubPlanDuration duration) {
        this.duration = duration;
    }
    public String getFeatures() {
        return features;
    }
    public void setFeatures(String features) {
        this.features = features;
    }

}
