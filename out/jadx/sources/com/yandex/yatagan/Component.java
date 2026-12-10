package com.yandex.yatagan;

import io.appmetrica.analytics.BuildConfig;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.annotation.MustBeDocumented;

/* JADX WARN: Method from annotation default annotation not found: dependencies */
/* JADX WARN: Method from annotation default annotation not found: isRoot */
/* JADX WARN: Method from annotation default annotation not found: modules */
/* JADX WARN: Method from annotation default annotation not found: multiThreadAccess */
/* JADX WARN: Method from annotation default annotation not found: variant */
/* JADX INFO: loaded from: classes9.dex */
@Target({ElementType.TYPE})
@kotlin.annotation.Target
@Retention(RetentionPolicy.RUNTIME)
@kotlin.annotation.Retention
@MustBeDocumented
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\u0002\u0018\u00002\u00020\u0001:\u0001\fB[\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0012\b\u0002\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004\u0012\u0012\b\u0002\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00050\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, m150671d2 = {"Lcom/yandex/yatagan/Component;", "", "", "isRoot", "", "Lkotlin/reflect/KClass;", "modules", "dependencies", "variant", "multiThreadAccess", "<init>", "(ZLkotlin/Array;Lkotlin/Array;Lkotlin/Array;Z)V", "Builder", BuildConfig.SDK_BUILD_FLAVOR}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Documented
public @interface Component {

    @Target({ElementType.TYPE})
    @kotlin.annotation.Target
    @Retention(RetentionPolicy.RUNTIME)
    @kotlin.annotation.Retention
    @MustBeDocumented
    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, m150671d2 = {"Lcom/yandex/yatagan/Component$Builder;", "", BuildConfig.SDK_BUILD_FLAVOR}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @Documented
    public @interface Builder {
    }
}
