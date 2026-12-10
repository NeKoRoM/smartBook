package com.yandex.yatagan;

import io.appmetrica.analytics.BuildConfig;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.annotation.MustBeDocumented;

/* JADX WARN: Method from annotation default annotation not found: importAs */
/* JADX INFO: loaded from: classes9.dex */
@Target({ElementType.ANNOTATION_TYPE})
@kotlin.annotation.Target
@Retention(RetentionPolicy.RUNTIME)
@kotlin.annotation.Retention
@MustBeDocumented
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001a\u0010\u0006\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004\"\u0006\u0012\u0002\b\u00030\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, m150671d2 = {"Lcom/yandex/yatagan/ConditionExpression;", "", "", "value", "", "Lkotlin/reflect/KClass;", "imports", "Lcom/yandex/yatagan/ConditionExpression$ImportAs;", "importAs", "<init>", "(Ljava/lang/String;Lkotlin/Array;Lkotlin/Array;)V", "ImportAs", BuildConfig.SDK_BUILD_FLAVOR}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@ConditionsApi
@Documented
public @interface ConditionExpression {

    @Target({})
    @kotlin.annotation.Target
    @Retention(RetentionPolicy.RUNTIME)
    @kotlin.annotation.Retention
    @MustBeDocumented
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lcom/yandex/yatagan/ConditionExpression$ImportAs;", "", "Lkotlin/reflect/KClass;", "value", "", "alias", "<init>", "(Lkotlin/reflect/KClass;Ljava/lang/String;)V", BuildConfig.SDK_BUILD_FLAVOR}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @ConditionsApi
    @Documented
    public @interface ImportAs {
    }
}
