package kotlin.reflect.jvm.internal.impl;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAbi;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class SpecialJvmAnnotations {

    /* JADX INFO: renamed from: a */
    public static final SpecialJvmAnnotations f176411a = new SpecialJvmAnnotations();

    /* JADX INFO: renamed from: b */
    private static final Set f176412b;

    /* JADX INFO: renamed from: c */
    private static final ClassId f176413c;

    static {
        List listQ = CollectionsKt.m151045q(JvmAnnotationNames.f177362a, JvmAnnotationNames.f177372k, JvmAnnotationNames.f177373l, JvmAnnotationNames.f177365d, JvmAnnotationNames.f177367f, JvmAnnotationNames.f177370i);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listQ.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(ClassId.m155619m((FqName) it.next()));
        }
        f176412b = linkedHashSet;
        ClassId classIdM155619m = ClassId.m155619m(JvmAnnotationNames.f177371j);
        Intrinsics.m151743i(classIdM155619m, "topLevel(JvmAnnotationNames.REPEATABLE_ANNOTATION)");
        f176413c = classIdM155619m;
    }

    private SpecialJvmAnnotations() {
    }

    /* JADX INFO: renamed from: a */
    public final ClassId m152343a() {
        return f176413c;
    }

    /* JADX INFO: renamed from: b */
    public final Set m152344b() {
        return f176412b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m152345c(KotlinJvmBinaryClass klass) {
        Intrinsics.m151744j(klass, "klass");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        klass.mo153171c(new KotlinJvmBinaryClass.AnnotationVisitor() { // from class: kotlin.reflect.jvm.internal.impl.SpecialJvmAnnotations$isAnnotatedWithContainerMetaAnnotation$1
            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor
            /* JADX INFO: renamed from: a */
            public void mo152346a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor
            /* JADX INFO: renamed from: c */
            public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo152347c(ClassId classId, SourceElement source) {
                Intrinsics.m151744j(classId, "classId");
                Intrinsics.m151744j(source, "source");
                if (!Intrinsics.m151739e(classId, JvmAbi.f177357a.m153444a())) {
                    return null;
                }
                booleanRef.f175962b = true;
                return null;
            }
        }, null);
        return booleanRef.f175962b;
    }
}
