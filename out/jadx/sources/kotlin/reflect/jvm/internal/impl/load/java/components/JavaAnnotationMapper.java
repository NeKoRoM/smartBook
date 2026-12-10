package kotlin.reflect.jvm.internal.impl.load.java.components;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes14.dex */
public final class JavaAnnotationMapper {

    /* JADX INFO: renamed from: a */
    public static final JavaAnnotationMapper f177457a = new JavaAnnotationMapper();

    /* JADX INFO: renamed from: b */
    private static final Name f177458b;

    /* JADX INFO: renamed from: c */
    private static final Name f177459c;

    /* JADX INFO: renamed from: d */
    private static final Name f177460d;

    /* JADX INFO: renamed from: e */
    private static final Map f177461e;

    static {
        Name nameM155663g = Name.m155663g(PglCryptUtils.KEY_MESSAGE);
        Intrinsics.m151743i(nameM155663g, "identifier(\"message\")");
        f177458b = nameM155663g;
        Name nameM155663g2 = Name.m155663g("allowedTargets");
        Intrinsics.m151743i(nameM155663g2, "identifier(\"allowedTargets\")");
        f177459c = nameM155663g2;
        Name nameM155663g3 = Name.m155663g("value");
        Intrinsics.m151743i(nameM155663g3, "identifier(\"value\")");
        f177460d = nameM155663g3;
        f177461e = MapsKt.m151210o(TuplesKt.m150704a(StandardNames.FqNames.f176512H, JvmAnnotationNames.f177365d), TuplesKt.m150704a(StandardNames.FqNames.f176520L, JvmAnnotationNames.f177367f), TuplesKt.m150704a(StandardNames.FqNames.f176524P, JvmAnnotationNames.f177370i));
    }

    private JavaAnnotationMapper() {
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ AnnotationDescriptor m153528f(JavaAnnotationMapper javaAnnotationMapper, JavaAnnotation javaAnnotation, LazyJavaResolverContext lazyJavaResolverContext, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        return javaAnnotationMapper.m153533e(javaAnnotation, lazyJavaResolverContext, z2);
    }

    /* JADX INFO: renamed from: a */
    public final AnnotationDescriptor m153529a(FqName kotlinName, JavaAnnotationOwner annotationOwner, LazyJavaResolverContext c3) {
        JavaAnnotation javaAnnotationMo153234c;
        Intrinsics.m151744j(kotlinName, "kotlinName");
        Intrinsics.m151744j(annotationOwner, "annotationOwner");
        Intrinsics.m151744j(c3, "c");
        if (Intrinsics.m151739e(kotlinName, StandardNames.FqNames.f176583y)) {
            FqName DEPRECATED_ANNOTATION = JvmAnnotationNames.f177369h;
            Intrinsics.m151743i(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
            JavaAnnotation javaAnnotationMo153234c2 = annotationOwner.mo153234c(DEPRECATED_ANNOTATION);
            if (javaAnnotationMo153234c2 != null || annotationOwner.mo153241w()) {
                return new JavaDeprecatedAnnotationDescriptor(javaAnnotationMo153234c2, c3);
            }
        }
        FqName fqName = (FqName) f177461e.get(kotlinName);
        if (fqName == null || (javaAnnotationMo153234c = annotationOwner.mo153234c(fqName)) == null) {
            return null;
        }
        return m153528f(f177457a, javaAnnotationMo153234c, c3, false, 4, null);
    }

    /* JADX INFO: renamed from: b */
    public final Name m153530b() {
        return f177458b;
    }

    /* JADX INFO: renamed from: c */
    public final Name m153531c() {
        return f177460d;
    }

    /* JADX INFO: renamed from: d */
    public final Name m153532d() {
        return f177459c;
    }

    /* JADX INFO: renamed from: e */
    public final AnnotationDescriptor m153533e(JavaAnnotation annotation, LazyJavaResolverContext c3, boolean z2) {
        Intrinsics.m151744j(annotation, "annotation");
        Intrinsics.m151744j(c3, "c");
        ClassId classIdMo153227e = annotation.mo153227e();
        if (Intrinsics.m151739e(classIdMo153227e, ClassId.m155619m(JvmAnnotationNames.f177365d))) {
            return new JavaTargetAnnotationDescriptor(annotation, c3);
        }
        if (Intrinsics.m151739e(classIdMo153227e, ClassId.m155619m(JvmAnnotationNames.f177367f))) {
            return new JavaRetentionAnnotationDescriptor(annotation, c3);
        }
        if (Intrinsics.m151739e(classIdMo153227e, ClassId.m155619m(JvmAnnotationNames.f177370i))) {
            return new JavaAnnotationDescriptor(c3, annotation, StandardNames.FqNames.f176524P);
        }
        if (Intrinsics.m151739e(classIdMo153227e, ClassId.m155619m(JvmAnnotationNames.f177369h))) {
            return null;
        }
        return new LazyJavaAnnotationDescriptor(c3, annotation, z2);
    }
}
