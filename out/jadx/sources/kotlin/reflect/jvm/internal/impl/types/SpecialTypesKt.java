package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedType;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class SpecialTypesKt {
    /* JADX INFO: renamed from: a */
    public static final AbbreviatedType m157251a(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        UnwrappedType unwrappedTypeMo157219M0 = kotlinType.mo157219M0();
        if (unwrappedTypeMo157219M0 instanceof AbbreviatedType) {
            return (AbbreviatedType) unwrappedTypeMo157219M0;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final SimpleType m157252b(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        AbbreviatedType abbreviatedTypeM157251a = m157251a(kotlinType);
        if (abbreviatedTypeM157251a != null) {
            return abbreviatedTypeM157251a.m157099V0();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m157253c(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        return kotlinType.mo157219M0() instanceof DefinitelyNotNullType;
    }

    /* JADX INFO: renamed from: d */
    private static final IntersectionTypeConstructor m157254d(IntersectionTypeConstructor intersectionTypeConstructor) {
        KotlinType kotlinType;
        Collection collectionMo152897i = intersectionTypeConstructor.mo152897i();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(collectionMo152897i, 10));
        Iterator it = collectionMo152897i.iterator();
        boolean z2 = false;
        while (true) {
            kotlinType = null;
            if (!it.hasNext()) {
                break;
            }
            KotlinType kotlinTypeM157256f = (KotlinType) it.next();
            if (TypeUtils.m157397l(kotlinTypeM157256f)) {
                kotlinTypeM157256f = m157256f(kotlinTypeM157256f.mo157219M0(), false, 1, null);
                z2 = true;
            }
            arrayList.add(kotlinTypeM157256f);
        }
        if (!z2) {
            return null;
        }
        KotlinType kotlinTypeM157211h = intersectionTypeConstructor.m157211h();
        if (kotlinTypeM157211h != null) {
            if (TypeUtils.m157397l(kotlinTypeM157211h)) {
                kotlinTypeM157211h = m157256f(kotlinTypeM157211h.mo157219M0(), false, 1, null);
            }
            kotlinType = kotlinTypeM157211h;
        }
        return new IntersectionTypeConstructor(arrayList).m157214m(kotlinType);
    }

    /* JADX INFO: renamed from: e */
    public static final UnwrappedType m157255e(UnwrappedType unwrappedType, boolean z2) {
        Intrinsics.m151744j(unwrappedType, "<this>");
        DefinitelyNotNullType definitelyNotNullTypeM157176c = DefinitelyNotNullType.Companion.m157176c(DefinitelyNotNullType.f179770f, unwrappedType, z2, false, 4, null);
        if (definitelyNotNullTypeM157176c != null) {
            return definitelyNotNullTypeM157176c;
        }
        SimpleType simpleTypeM157257g = m157257g(unwrappedType);
        return simpleTypeM157257g != null ? simpleTypeM157257g : unwrappedType.mo153881N0(false);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ UnwrappedType m157256f(UnwrappedType unwrappedType, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        return m157255e(unwrappedType, z2);
    }

    /* JADX INFO: renamed from: g */
    private static final SimpleType m157257g(KotlinType kotlinType) {
        IntersectionTypeConstructor intersectionTypeConstructorM157254d;
        TypeConstructor typeConstructorMo156539J0 = kotlinType.mo156539J0();
        IntersectionTypeConstructor intersectionTypeConstructor = typeConstructorMo156539J0 instanceof IntersectionTypeConstructor ? (IntersectionTypeConstructor) typeConstructorMo156539J0 : null;
        if (intersectionTypeConstructor == null || (intersectionTypeConstructorM157254d = m157254d(intersectionTypeConstructor)) == null) {
            return null;
        }
        return intersectionTypeConstructorM157254d.m157210g();
    }

    /* JADX INFO: renamed from: h */
    public static final SimpleType m157258h(SimpleType simpleType, boolean z2) {
        Intrinsics.m151744j(simpleType, "<this>");
        DefinitelyNotNullType definitelyNotNullTypeM157176c = DefinitelyNotNullType.Companion.m157176c(DefinitelyNotNullType.f179770f, simpleType, z2, false, 4, null);
        if (definitelyNotNullTypeM157176c != null) {
            return definitelyNotNullTypeM157176c;
        }
        SimpleType simpleTypeM157257g = m157257g(simpleType);
        return simpleTypeM157257g == null ? simpleType.mo153881N0(false) : simpleTypeM157257g;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ SimpleType m157259i(SimpleType simpleType, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        return m157258h(simpleType, z2);
    }

    /* JADX INFO: renamed from: j */
    public static final SimpleType m157260j(SimpleType simpleType, SimpleType abbreviatedType) {
        Intrinsics.m151744j(simpleType, "<this>");
        Intrinsics.m151744j(abbreviatedType, "abbreviatedType");
        return KotlinTypeKt.m157237a(simpleType) ? simpleType : new AbbreviatedType(simpleType, abbreviatedType);
    }

    /* JADX INFO: renamed from: k */
    public static final NewCapturedType m157261k(NewCapturedType newCapturedType) {
        Intrinsics.m151744j(newCapturedType, "<this>");
        return new NewCapturedType(newCapturedType.m157507S0(), newCapturedType.mo156539J0(), newCapturedType.m157509U0(), newCapturedType.mo156538I0(), newCapturedType.mo153952K0(), true);
    }
}
