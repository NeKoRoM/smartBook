package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

/* JADX INFO: loaded from: classes14.dex */
public final class AbstractStrictEqualityTypeChecker {

    /* JADX INFO: renamed from: a */
    public static final AbstractStrictEqualityTypeChecker f179729a = new AbstractStrictEqualityTypeChecker();

    private AbstractStrictEqualityTypeChecker() {
    }

    /* JADX INFO: renamed from: a */
    private final boolean m157111a(TypeSystemContext typeSystemContext, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        if (typeSystemContext.mo156495i(simpleTypeMarker) == typeSystemContext.mo156495i(simpleTypeMarker2) && typeSystemContext.mo156509p(simpleTypeMarker) == typeSystemContext.mo156509p(simpleTypeMarker2)) {
            if ((typeSystemContext.mo156451C0(simpleTypeMarker) == null) == (typeSystemContext.mo156451C0(simpleTypeMarker2) == null) && typeSystemContext.mo156457F0(typeSystemContext.mo156487e(simpleTypeMarker), typeSystemContext.mo156487e(simpleTypeMarker2))) {
                if (typeSystemContext.mo156519u(simpleTypeMarker, simpleTypeMarker2)) {
                    return true;
                }
                int iMo156495i = typeSystemContext.mo156495i(simpleTypeMarker);
                for (int i3 = 0; i3 < iMo156495i; i3++) {
                    TypeArgumentMarker typeArgumentMarkerMo156490f0 = typeSystemContext.mo156490f0(simpleTypeMarker, i3);
                    TypeArgumentMarker typeArgumentMarkerMo156490f1 = typeSystemContext.mo156490f0(simpleTypeMarker2, i3);
                    if (typeSystemContext.mo156505n(typeArgumentMarkerMo156490f0) != typeSystemContext.mo156505n(typeArgumentMarkerMo156490f1)) {
                        return false;
                    }
                    if (!typeSystemContext.mo156505n(typeArgumentMarkerMo156490f0) && (typeSystemContext.mo156467O(typeArgumentMarkerMo156490f0) != typeSystemContext.mo156467O(typeArgumentMarkerMo156490f1) || !m157112c(typeSystemContext, typeSystemContext.mo156469Q(typeArgumentMarkerMo156490f0), typeSystemContext.mo156469Q(typeArgumentMarkerMo156490f1)))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private final boolean m157112c(TypeSystemContext typeSystemContext, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2) {
        if (kotlinTypeMarker == kotlinTypeMarker2) {
            return true;
        }
        SimpleTypeMarker simpleTypeMarkerMo156479a = typeSystemContext.mo156479a(kotlinTypeMarker);
        SimpleTypeMarker simpleTypeMarkerMo156479a2 = typeSystemContext.mo156479a(kotlinTypeMarker2);
        if (simpleTypeMarkerMo156479a != null && simpleTypeMarkerMo156479a2 != null) {
            return m157111a(typeSystemContext, simpleTypeMarkerMo156479a, simpleTypeMarkerMo156479a2);
        }
        FlexibleTypeMarker flexibleTypeMarkerMo156458G = typeSystemContext.mo156458G(kotlinTypeMarker);
        FlexibleTypeMarker flexibleTypeMarkerMo156458G2 = typeSystemContext.mo156458G(kotlinTypeMarker2);
        return flexibleTypeMarkerMo156458G != null && flexibleTypeMarkerMo156458G2 != null && m157111a(typeSystemContext, typeSystemContext.mo156485d(flexibleTypeMarkerMo156458G), typeSystemContext.mo156485d(flexibleTypeMarkerMo156458G2)) && m157111a(typeSystemContext, typeSystemContext.mo156491g(flexibleTypeMarkerMo156458G), typeSystemContext.mo156491g(flexibleTypeMarkerMo156458G2));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m157113b(TypeSystemContext context, KotlinTypeMarker a3, KotlinTypeMarker b3) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(a3, "a");
        Intrinsics.m151744j(b3, "b");
        return m157112c(context, a3, b3);
    }
}
