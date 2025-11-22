package com.tiscon11.validator;

import com.tiscon11.code.CodeEnum;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * 年齢の検証を行う実装クラス。
 * 
 * @author TIS Taro
 */
public class AgeRangeValidator implements ConstraintValidator<AgeRange, String> {

    // 年齢の最大値
    private int max;

    // 年齢の最小値
    private int min;

    /**
     * CodeValueValidator を初期化する。
     *
     * @param constraintAnnotation 対象プロパティに付与されたアノテーション
     */
    @Override
    public void initialize(AgeRange constraintAnnotation) {
        max = constraintAnnotation.max();
        min = constraintAnnotation.min();
    }

    /**
     * 検証対象の値が指定したenumクラスに含まれるかどうかを検証する。
     *
     * @param value   検証対象の値
     * @param context バリデーションコンテキスト
     * @return 含まれる場合 {@code true}
     */
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isEmpty()) {
            return true;
        }
    int num;
    try {
        num = Integer.parseInt(value);
    } catch (NumberFormatException e) {
        return true;
    }
        return num >= min && num <= max;
    }
}
