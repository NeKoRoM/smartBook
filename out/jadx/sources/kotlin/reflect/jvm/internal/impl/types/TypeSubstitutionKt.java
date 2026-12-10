package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.FilteredAnnotations;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;

/* JADX INFO: loaded from: classes10.dex */
public final class TypeSubstitutionKt {
    /* JADX INFO: renamed from: a */
    public static final SimpleType m157356a(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        UnwrappedType unwrappedTypeMo157219M0 = kotlinType.mo157219M0();
        SimpleType simpleType = unwrappedTypeMo157219M0 instanceof SimpleType ? (SimpleType) unwrappedTypeMo157219M0 : null;
        if (simpleType != null) {
            return simpleType;
        }
        throw new IllegalStateException(("This is should be simple type: " + kotlinType).toString());
    }

    /* JADX INFO: renamed from: b */
    public static final KotlinType m157357b(KotlinType kotlinType, List newArguments, Annotations newAnnotations) {
        Intrinsics.m151744j(kotlinType, "<this>");
        Intrinsics.m151744j(newArguments, "newArguments");
        Intrinsics.m151744j(newAnnotations, "newAnnotations");
        return m157360e(kotlinType, newArguments, newAnnotations, null, 4, null);
    }

    /* JADX INFO: renamed from: c */
    public static final KotlinType m157358c(KotlinType kotlinType, List newArguments, Annotations newAnnotations, List newArgumentsForUpperBound) {
        Intrinsics.m151744j(kotlinType, "<this>");
        Intrinsics.m151744j(newArguments, "newArguments");
        Intrinsics.m151744j(newAnnotations, "newAnnotations");
        Intrinsics.m151744j(newArgumentsForUpperBound, "newArgumentsForUpperBound");
        if ((newArguments.isEmpty() || newArguments == kotlinType.mo156537H0()) && newAnnotations == kotlinType.getAnnotations()) {
            return kotlinType;
        }
        TypeAttributes typeAttributesMo156538I0 = kotlinType.mo156538I0();
        if ((newAnnotations instanceof FilteredAnnotations) && newAnnotations.isEmpty()) {
            newAnnotations = Annotations.f176841A8.m152862b();
        }
        TypeAttributes typeAttributesM157307a = TypeAttributesKt.m157307a(typeAttributesMo156538I0, newAnnotations);
        UnwrappedType unwrappedTypeMo157219M0 = kotlinType.mo157219M0();
        if (unwrappedTypeMo157219M0 instanceof FlexibleType) {
            FlexibleType flexibleType = (FlexibleType) unwrappedTypeMo157219M0;
            return KotlinTypeFactory.m157223d(m157359d(flexibleType.m157194R0(), newArguments, typeAttributesM157307a), m157359d(flexibleType.m157195S0(), newArgumentsForUpperBound, typeAttributesM157307a));
        }
        if (unwrappedTypeMo157219M0 instanceof SimpleType) {
            return m157359d((SimpleType) unwrappedTypeMo157219M0, newArguments, typeAttributesM157307a);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: d */
    public static final SimpleType m157359d(SimpleType simpleType, List newArguments, TypeAttributes newAttributes) {
        Intrinsics.m151744j(simpleType, "<this>");
        Intrinsics.m151744j(newArguments, "newArguments");
        Intrinsics.m151744j(newAttributes, "newAttributes");
        if (newArguments.isEmpty() && newAttributes == simpleType.mo156538I0()) {
            return simpleType;
        }
        if (newArguments.isEmpty()) {
            return simpleType.mo153883P0(newAttributes);
        }
        return simpleType instanceof ErrorType ? ((ErrorType) simpleType).m157569V0(newArguments) : KotlinTypeFactory.m157229j(newAttributes, simpleType.mo156539J0(), newArguments, simpleType.mo153952K0(), null, 16, null);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ KotlinType m157360e(KotlinType kotlinType, List list, Annotations annotations, List list2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = kotlinType.mo156537H0();
        }
        if ((i3 & 2) != 0) {
            annotations = kotlinType.getAnnotations();
        }
        if ((i3 & 4) != 0) {
            list2 = list;
        }
        return m157358c(kotlinType, list, annotations, list2);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ SimpleType m157361f(SimpleType simpleType, List list, TypeAttributes typeAttributes, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = simpleType.mo156537H0();
        }
        if ((i3 & 2) != 0) {
            typeAttributes = simpleType.mo156538I0();
        }
        return m157359d(simpleType, list, typeAttributes);
    }
}
