package kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class TypeWithEnhancementKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final KotlinType m157411a(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        if (kotlinType instanceof TypeWithEnhancement) {
            return ((TypeWithEnhancement) kotlinType).mo157201o0();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final UnwrappedType m157412b(UnwrappedType unwrappedType, KotlinType origin) {
        Intrinsics.m151744j(unwrappedType, "<this>");
        Intrinsics.m151744j(origin, "origin");
        return m157414d(unwrappedType, m157411a(origin));
    }

    /* JADX INFO: renamed from: c */
    public static final UnwrappedType m157413c(UnwrappedType unwrappedType, KotlinType origin, Function1 transform) {
        Intrinsics.m151744j(unwrappedType, "<this>");
        Intrinsics.m151744j(origin, "origin");
        Intrinsics.m151744j(transform, "transform");
        KotlinType kotlinTypeM157411a = m157411a(origin);
        return m157414d(unwrappedType, kotlinTypeM157411a != null ? (KotlinType) transform.invoke(kotlinTypeM157411a) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final UnwrappedType m157414d(UnwrappedType unwrappedType, KotlinType kotlinType) {
        Intrinsics.m151744j(unwrappedType, "<this>");
        if (unwrappedType instanceof TypeWithEnhancement) {
            return m157414d(((TypeWithEnhancement) unwrappedType).mo157198S(), kotlinType);
        }
        if (kotlinType == null || Intrinsics.m151739e(kotlinType, unwrappedType)) {
            return unwrappedType;
        }
        if (unwrappedType instanceof SimpleType) {
            return new SimpleTypeWithEnhancement((SimpleType) unwrappedType, kotlinType);
        }
        if (unwrappedType instanceof FlexibleType) {
            return new FlexibleTypeWithEnhancement((FlexibleType) unwrappedType, kotlinType);
        }
        throw new NoWhenBranchMatchedException();
    }
}
