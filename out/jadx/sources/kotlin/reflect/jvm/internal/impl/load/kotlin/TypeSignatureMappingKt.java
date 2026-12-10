package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeEnhancementUtilsKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class TypeSignatureMappingKt {
    /* JADX INFO: renamed from: a */
    public static final Object m154232a(JvmTypeFactory jvmTypeFactory, Object possiblyPrimitiveType, boolean z2) {
        Intrinsics.m151744j(jvmTypeFactory, "<this>");
        Intrinsics.m151744j(possiblyPrimitiveType, "possiblyPrimitiveType");
        return z2 ? jvmTypeFactory.mo154175c(possiblyPrimitiveType) : possiblyPrimitiveType;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m154233b(TypeSystemCommonBackendContext typeSystemCommonBackendContext, KotlinTypeMarker type, JvmTypeFactory typeFactory, TypeMappingMode mode) {
        Intrinsics.m151744j(typeSystemCommonBackendContext, "<this>");
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(typeFactory, "typeFactory");
        Intrinsics.m151744j(mode, "mode");
        TypeConstructorMarker typeConstructorMarkerMo156452D = typeSystemCommonBackendContext.mo156452D(type);
        if (!typeSystemCommonBackendContext.mo156464L(typeConstructorMarkerMo156452D)) {
            return null;
        }
        PrimitiveType primitiveTypeMo156492g0 = typeSystemCommonBackendContext.mo156492g0(typeConstructorMarkerMo156452D);
        if (primitiveTypeMo156492g0 != null) {
            return m154232a(typeFactory, typeFactory.mo154176d(primitiveTypeMo156492g0), typeSystemCommonBackendContext.mo156494h0(type) || TypeEnhancementUtilsKt.m154041c(typeSystemCommonBackendContext, type));
        }
        PrimitiveType primitiveTypeMo156504m0 = typeSystemCommonBackendContext.mo156504m0(typeConstructorMarkerMo156452D);
        if (primitiveTypeMo156504m0 != null) {
            return typeFactory.mo154173a('[' + JvmPrimitiveType.m156664c(primitiveTypeMo156504m0).m156665d());
        }
        if (typeSystemCommonBackendContext.mo156493h(typeConstructorMarkerMo156452D)) {
            FqNameUnsafe fqNameUnsafeMo156520u0 = typeSystemCommonBackendContext.mo156520u0(typeConstructorMarkerMo156452D);
            ClassId classIdM152580n = fqNameUnsafeMo156520u0 != null ? JavaToKotlinClassMap.f176642a.m152580n(fqNameUnsafeMo156520u0) : null;
            if (classIdM152580n != null) {
                if (!mode.m154225a()) {
                    List listM152576i = JavaToKotlinClassMap.f176642a.m152576i();
                    if (!(listM152576i instanceof Collection) || !listM152576i.isEmpty()) {
                        Iterator it = listM152576i.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.m151739e(((JavaToKotlinClassMap.PlatformMutabilityMapping) it.next()).m152586d(), classIdM152580n)) {
                                return null;
                            }
                        }
                    }
                }
                String strM156660f = JvmClassName.m156656b(classIdM152580n).m156660f();
                Intrinsics.m151743i(strM156660f, "byClassId(classId).internalName");
                return typeFactory.mo154178f(strM156660f);
            }
        }
        return null;
    }
}
