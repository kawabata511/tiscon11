package com.tiscon11.form;

import com.tiscon11.validator.AgeRange;
import com.tiscon11.validator.Numeric;

import jakarta.validation.constraints.NotBlank;

public record SimpleEstimateForm(
    @NotBlank @Numeric
    String insuranceType,    // 保険種別
    @NotBlank @Numeric @AgeRange(max = 100, min = 20)
    String age               // 年齢
) {
}
