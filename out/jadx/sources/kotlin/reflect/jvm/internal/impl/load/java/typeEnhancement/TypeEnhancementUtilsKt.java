package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TypeEnhancementUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final JavaTypeQualifiers m154039a(JavaTypeQualifiers javaTypeQualifiers, Collection superQualifiers, boolean z2, boolean z3, boolean z4) {
        NullabilityQualifier nullabilityQualifierM154043e;
        boolean z5;
        Intrinsics.m151744j(javaTypeQualifiers, "<this>");
        Intrinsics.m151744j(superQualifiers, "superQualifiers");
        Collection collection = superQualifiers;
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            NullabilityQualifier nullabilityQualifierM154040b = m154040b((JavaTypeQualifiers) it.next());
            if (nullabilityQualifierM154040b != null) {
                arrayList.add(nullabilityQualifierM154040b);
            }
        }
        NullabilityQualifier nullabilityQualifierM154043e2 = m154043e(CollectionsKt.m151147t1(arrayList), m154040b(javaTypeQualifiers), z2);
        if (nullabilityQualifierM154043e2 == null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                NullabilityQualifier nullabilityQualifierM153946d = ((JavaTypeQualifiers) it2.next()).m153946d();
                if (nullabilityQualifierM153946d != null) {
                    arrayList2.add(nullabilityQualifierM153946d);
                }
            }
            nullabilityQualifierM154043e = m154043e(CollectionsKt.m151147t1(arrayList2), javaTypeQualifiers.m153946d(), z2);
        } else {
            nullabilityQualifierM154043e = nullabilityQualifierM154043e2;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = collection.iterator();
        while (it3.hasNext()) {
            MutabilityQualifier mutabilityQualifierM153945c = ((JavaTypeQualifiers) it3.next()).m153945c();
            if (mutabilityQualifierM153945c != null) {
                arrayList3.add(mutabilityQualifierM153945c);
            }
        }
        MutabilityQualifier mutabilityQualifier = (MutabilityQualifier) m154042d(CollectionsKt.m151147t1(arrayList3), MutabilityQualifier.MUTABLE, MutabilityQualifier.READ_ONLY, javaTypeQualifiers.m153945c(), z2);
        NullabilityQualifier nullabilityQualifier = null;
        if (nullabilityQualifierM154043e != null && !z4 && (!z3 || nullabilityQualifierM154043e != NullabilityQualifier.NULLABLE)) {
            nullabilityQualifier = nullabilityQualifierM154043e;
        }
        boolean z6 = false;
        if (nullabilityQualifier != NullabilityQualifier.NOT_NULL) {
            z5 = false;
        } else {
            if (!javaTypeQualifiers.m153944b()) {
                if (!collection.isEmpty()) {
                    Iterator it4 = collection.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            if (((JavaTypeQualifiers) it4.next()).m153944b()) {
                            }
                        }
                    }
                }
                z5 = false;
            }
            z5 = true;
        }
        if (nullabilityQualifier != null && nullabilityQualifierM154043e2 != nullabilityQualifierM154043e) {
            z6 = true;
        }
        return new JavaTypeQualifiers(nullabilityQualifier, mutabilityQualifier, z5, z6);
    }

    /* JADX INFO: renamed from: b */
    private static final NullabilityQualifier m154040b(JavaTypeQualifiers javaTypeQualifiers) {
        if (javaTypeQualifiers.m153947e()) {
            return null;
        }
        return javaTypeQualifiers.m153946d();
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m154041c(TypeSystemCommonBackendContext typeSystemCommonBackendContext, KotlinTypeMarker type) {
        Intrinsics.m151744j(typeSystemCommonBackendContext, "<this>");
        Intrinsics.m151744j(type, "type");
        FqName ENHANCED_NULLABILITY_ANNOTATION = JvmAnnotationNames.f177382u;
        Intrinsics.m151743i(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        return typeSystemCommonBackendContext.mo156468P(type, ENHANCED_NULLABILITY_ANNOTATION);
    }

    /* JADX INFO: renamed from: d */
    private static final Object m154042d(Set set, Object obj, Object obj2, Object obj3, boolean z2) {
        Set setT1;
        Object obj4;
        if (!z2) {
            if (obj3 != null && (setT1 = CollectionsKt.m151147t1(SetsKt.m151250m(set, obj3))) != null) {
                set = setT1;
            }
            return CollectionsKt.m151112Z0(set);
        }
        if (set.contains(obj)) {
            obj4 = obj;
        } else {
            obj4 = set.contains(obj2) ? obj2 : null;
        }
        if (Intrinsics.m151739e(obj4, obj) && Intrinsics.m151739e(obj3, obj2)) {
            return null;
        }
        return obj3 == null ? obj4 : obj3;
    }

    /* JADX INFO: renamed from: e */
    private static final NullabilityQualifier m154043e(Set set, NullabilityQualifier nullabilityQualifier, boolean z2) {
        NullabilityQualifier nullabilityQualifier2 = NullabilityQualifier.FORCE_FLEXIBILITY;
        return nullabilityQualifier == nullabilityQualifier2 ? nullabilityQualifier2 : (NullabilityQualifier) m154042d(set, NullabilityQualifier.NOT_NULL, NullabilityQualifier.NULLABLE, nullabilityQualifier, z2);
    }
}
