package com.yandex.yatagan;

import io.appmetrica.analytics.BuildConfig;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.annotation.MustBeDocumented;

/* JADX INFO: loaded from: classes9.dex */
@Target({ElementType.ANNOTATION_TYPE})
@kotlin.annotation.Target
@Retention(RetentionPolicy.RUNTIME)
@kotlin.annotation.Retention
@MustBeDocumented
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/yandex/yatagan/AnyCondition;", "", "", "Lcom/yandex/yatagan/Condition;", "value", "<init>", "(Lkotlin/Array;)V", BuildConfig.SDK_BUILD_FLAVOR}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@ConditionsApi
@Documented
@Repeatable(AnyConditions.class)
public @interface AnyCondition {
}
