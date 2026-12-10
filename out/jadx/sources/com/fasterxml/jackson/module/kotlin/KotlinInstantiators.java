package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.ValueInstantiators;
import com.fasterxml.jackson.databind.deser.std.StdValueInstantiator;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/KotlinInstantiators;", "Lcom/fasterxml/jackson/databind/deser/ValueInstantiators;", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;", "cache", "", "nullToEmptyCollection", "nullToEmptyMap", "nullIsSameAsDefault", "strictNullChecks", "<init>", "(Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;ZZZZ)V", "Lcom/fasterxml/jackson/databind/DeserializationConfig;", "deserConfig", "Lcom/fasterxml/jackson/databind/BeanDescription;", "beanDescriptor", "Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;", "defaultInstantiator", "a", "(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;)Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;", "c", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class KotlinInstantiators implements ValueInstantiators {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ReflectionCache cache;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean nullToEmptyCollection;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean nullToEmptyMap;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean nullIsSameAsDefault;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final boolean strictNullChecks;

    public KotlinInstantiators(ReflectionCache cache, boolean z2, boolean z3, boolean z4, boolean z5) {
        Intrinsics.m151744j(cache, "cache");
        this.cache = cache;
        this.nullToEmptyCollection = z2;
        this.nullToEmptyMap = z3;
        this.nullIsSameAsDefault = z4;
        this.strictNullChecks = z5;
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiators
    /* JADX INFO: renamed from: a */
    public ValueInstantiator mo63896a(DeserializationConfig deserConfig, BeanDescription beanDescriptor, ValueInstantiator defaultInstantiator) {
        Intrinsics.m151744j(deserConfig, "deserConfig");
        Intrinsics.m151744j(beanDescriptor, "beanDescriptor");
        Intrinsics.m151744j(defaultInstantiator, "defaultInstantiator");
        Class clsM62957q = beanDescriptor.m62957q();
        Intrinsics.m151743i(clsM62957q, "beanDescriptor.beanClass");
        if (!KotlinModuleKt.m65757a(clsM62957q)) {
            return defaultInstantiator;
        }
        if (Intrinsics.m151739e(Reflection.m151767b(defaultInstantiator.getClass()), Reflection.m151767b(StdValueInstantiator.class))) {
            return new KotlinValueInstantiator((StdValueInstantiator) defaultInstantiator, this.cache, this.nullToEmptyCollection, this.nullToEmptyMap, this.nullIsSameAsDefault, this.strictNullChecks);
        }
        throw new IllegalStateException("KotlinValueInstantiator requires that the default ValueInstantiator is StdValueInstantiator");
    }
}
