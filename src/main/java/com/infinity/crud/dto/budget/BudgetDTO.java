package com.infinity.crud.dto.budget;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BudgetDTO {

    @NotNull
    private Long id;

    @NotNull
    private double valueTotal;

    @NotNull
    double valuePaud;

    @NotNull
    double valueRemaining;



}
