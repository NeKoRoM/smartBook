package com.fasterxml.jackson.module.kotlin;

import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KType;
import kotlin.reflect.jvm.KTypesJvm;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lkotlin/reflect/KType;", "Ljava/lang/Class;", "", "a", "(Lkotlin/reflect/KType;)Ljava/lang/Class;", "jackson-module-kotlin"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class TypesKt {
    /* JADX INFO: renamed from: a */
    public static final Class m65795a(KType kType) {
        Intrinsics.m151744j(kType, "<this>");
        return JvmClassMappingKt.m151690b(KTypesJvm.m151989b(kType));
    }
}
