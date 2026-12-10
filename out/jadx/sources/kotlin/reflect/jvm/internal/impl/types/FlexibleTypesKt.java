package kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class FlexibleTypesKt {
    /* JADX INFO: renamed from: a */
    public static final FlexibleType m157202a(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        UnwrappedType unwrappedTypeMo157219M0 = kotlinType.mo157219M0();
        Intrinsics.m151742h(unwrappedTypeMo157219M0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return (FlexibleType) unwrappedTypeMo157219M0;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m157203b(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        return kotlinType.mo157219M0() instanceof FlexibleType;
    }

    /* JADX INFO: renamed from: c */
    public static final SimpleType m157204c(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        UnwrappedType unwrappedTypeMo157219M0 = kotlinType.mo157219M0();
        if (unwrappedTypeMo157219M0 instanceof FlexibleType) {
            return ((FlexibleType) unwrappedTypeMo157219M0).m157194R0();
        }
        if (unwrappedTypeMo157219M0 instanceof SimpleType) {
            return (SimpleType) unwrappedTypeMo157219M0;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: d */
    public static final SimpleType m157205d(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        UnwrappedType unwrappedTypeMo157219M0 = kotlinType.mo157219M0();
        if (unwrappedTypeMo157219M0 instanceof FlexibleType) {
            return ((FlexibleType) unwrappedTypeMo157219M0).m157195S0();
        }
        if (unwrappedTypeMo157219M0 instanceof SimpleType) {
            return (SimpleType) unwrappedTypeMo157219M0;
        }
        throw new NoWhenBranchMatchedException();
    }
}
