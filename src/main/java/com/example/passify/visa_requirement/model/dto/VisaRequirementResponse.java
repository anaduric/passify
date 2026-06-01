package com.example.passify.visa_requirement.model.dto;

import com.example.passify.visa_requirement.model.entity.VisaType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VisaRequirementResponse {
    private Long id;
    private Long fromCountryId;
    private String fromCountryName;
    private Long toCountryId;
    private String toCountryName;
    private VisaType visaType;
    private Integer maxStayDays;
    private BigDecimal fee;
    private Integer processingDays;
    private List<String> notes;
}