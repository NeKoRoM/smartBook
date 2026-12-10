package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class DynamicTypesKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m157190a(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        return kotlinType.mo157219M0() instanceof DynamicType;
    }
}
