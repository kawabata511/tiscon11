package com.tiscon11.validator;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.tiscon11.code.CodeEnum;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import jakarta.validation.ReportAsSingleViolation;

/**
 * 入力値が指定された形式の数値であるかをバリデーションするクラス。
 * 
 * @author TIS Taro
 */
@Documented
@Constraint(validatedBy = {AgeRangeValidator.class})
@Target({ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.CONSTRUCTOR, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@ReportAsSingleViolation
public @interface AgeRange {
    
    String message() default "{tiscon.AgeRange.message}";

    /**
     * 年齢の一番大きい値を取得する。
     *
     */
    int max();

    /**
     * 年齢の一番小さい値を取得する。
     *
     */
    int min();

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    @Target({ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.CONSTRUCTOR, ElementType.PARAMETER})
    @Retention(RetentionPolicy.RUNTIME)
    @Documented
    public @interface List {
        Numeric[] value();
    }
}
