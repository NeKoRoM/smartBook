package kotlin.reflect.jvm.internal.impl.types;

import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class ExpandedTypeUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final KotlinTypeMarker m157192a(TypeSystemCommonBackendContext typeSystemCommonBackendContext, KotlinTypeMarker inlineClassType) {
        Intrinsics.m151744j(typeSystemCommonBackendContext, "<this>");
        Intrinsics.m151744j(inlineClassType, "inlineClassType");
        return m157193b(typeSystemCommonBackendContext, inlineClassType, new HashSet());
    }

    /* JADX INFO: renamed from: b */
    private static final KotlinTypeMarker m157193b(TypeSystemCommonBackendContext typeSystemCommonBackendContext, KotlinTypeMarker kotlinTypeMarker, HashSet hashSet) {
        KotlinTypeMarker kotlinTypeMarkerM157193b;
        KotlinTypeMarker kotlinTypeMarkerMo156470R;
        TypeConstructorMarker typeConstructorMarkerMo156452D = typeSystemCommonBackendContext.mo156452D(kotlinTypeMarker);
        if (!hashSet.add(typeConstructorMarkerMo156452D)) {
            return null;
        }
        TypeParameterMarker typeParameterMarkerMo156476X = typeSystemCommonBackendContext.mo156476X(typeConstructorMarkerMo156452D);
        if (typeParameterMarkerMo156476X != null) {
            KotlinTypeMarker kotlinTypeMarkerMo156527y = typeSystemCommonBackendContext.mo156527y(typeParameterMarkerMo156476X);
            kotlinTypeMarkerM157193b = m157193b(typeSystemCommonBackendContext, kotlinTypeMarkerMo156527y, hashSet);
            if (kotlinTypeMarkerM157193b == null) {
                return null;
            }
            boolean z2 = typeSystemCommonBackendContext.mo156484c0(typeSystemCommonBackendContext.mo156452D(kotlinTypeMarkerMo156527y)) || ((kotlinTypeMarkerMo156527y instanceof SimpleTypeMarker) && typeSystemCommonBackendContext.mo156500k0((SimpleTypeMarker) kotlinTypeMarkerMo156527y));
            if ((kotlinTypeMarkerM157193b instanceof SimpleTypeMarker) && typeSystemCommonBackendContext.mo156500k0((SimpleTypeMarker) kotlinTypeMarkerM157193b) && typeSystemCommonBackendContext.mo156494h0(kotlinTypeMarker) && z2) {
                kotlinTypeMarkerMo156470R = typeSystemCommonBackendContext.mo156470R(kotlinTypeMarkerMo156527y);
            } else if (!typeSystemCommonBackendContext.mo156494h0(kotlinTypeMarkerM157193b) && typeSystemCommonBackendContext.mo156447A0(kotlinTypeMarker)) {
                kotlinTypeMarkerMo156470R = typeSystemCommonBackendContext.mo156470R(kotlinTypeMarkerM157193b);
            }
            return kotlinTypeMarkerMo156470R;
        }
        if (!typeSystemCommonBackendContext.mo156484c0(typeConstructorMarkerMo156452D)) {
            return kotlinTypeMarker;
        }
        KotlinTypeMarker kotlinTypeMarkerMo156524w0 = typeSystemCommonBackendContext.mo156524w0(kotlinTypeMarker);
        if (kotlinTypeMarkerMo156524w0 == null || (kotlinTypeMarkerM157193b = m157193b(typeSystemCommonBackendContext, kotlinTypeMarkerMo156524w0, hashSet)) == null) {
            return null;
        }
        if (typeSystemCommonBackendContext.mo156494h0(kotlinTypeMarker)) {
            if (typeSystemCommonBackendContext.mo156494h0(kotlinTypeMarkerM157193b)) {
                return kotlinTypeMarker;
            }
            return ((kotlinTypeMarkerM157193b instanceof SimpleTypeMarker) && typeSystemCommonBackendContext.mo156500k0((SimpleTypeMarker) kotlinTypeMarkerM157193b)) ? kotlinTypeMarker : typeSystemCommonBackendContext.mo156470R(kotlinTypeMarkerM157193b);
        }
        return kotlinTypeMarkerM157193b;
    }
}
