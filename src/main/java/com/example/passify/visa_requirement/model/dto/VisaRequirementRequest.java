package com.example.passify.visa_requirement.model.dto;

import com.example.passify.visa_requirement.model.entity.VisaType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VisaRequirementRequest {

    @NotNull(message = "Von-Land ID darf nicht null sein!")
    private Long fromCountryId;

    @NotNull(message = "Ziel-Land ID darf nicht null sein!")
    private Long toCountryId;

    @NotNull(message = "Visa-Typ muss angegeben werden!")
    private VisaType visaType;

    @NotNull(message = "Maximale Aufenthaltsdauer muss angegeben werden!")
    @Min(value = 1, message = "Maximale Aufenthaltsdauer muss mindestens 1 Tag sein!")
    private Integer maxStayDays;

    @NotNull(message = "Gebühr muss angegeben werden!")
    @Min(value = 0, message = "Gebühr darf nicht negativ sein!")
    private BigDecimal fee;

    @NotNull(message = "Bearbeitungszeit muss angegeben werden!")
    @Min(value = 0, message = "Bearbeitungszeit darf nicht negativ sein!")
    private Integer processingDays;

    private List<String> notes;
}