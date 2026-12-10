package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class TypeCapabilitiesKt {
    /* JADX INFO: renamed from: a */
    public static final CustomTypeParameter m157309a(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        Object objMo157219M0 = kotlinType.mo157219M0();
        CustomTypeParameter customTypeParameter = objMo157219M0 instanceof CustomTypeParameter ? (CustomTypeParameter) objMo157219M0 : null;
        if (customTypeParameter == null || !customTypeParameter.mo153951E0()) {
            return null;
        }
        return customTypeParameter;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m157310b(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        Object objMo157219M0 = kotlinType.mo157219M0();
        CustomTypeParameter customTypeParameter = objMo157219M0 instanceof CustomTypeParameter ? (CustomTypeParameter) objMo157219M0 : null;
        if (customTypeParameter != null) {
            return customTypeParameter.mo153951E0();
        }
        return false;
    }
}
