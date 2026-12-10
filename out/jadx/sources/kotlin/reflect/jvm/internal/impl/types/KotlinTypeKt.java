package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;

/* JADX INFO: loaded from: classes13.dex */
public final class KotlinTypeKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m157237a(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        UnwrappedType unwrappedTypeMo157219M0 = kotlinType.mo157219M0();
        return (unwrappedTypeMo157219M0 instanceof ErrorType) || ((unwrappedTypeMo157219M0 instanceof FlexibleType) && (((FlexibleType) unwrappedTypeMo157219M0).mo153884Q0() instanceof ErrorType));
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m157238b(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        return TypeUtils.m157397l(kotlinType);
    }
}
