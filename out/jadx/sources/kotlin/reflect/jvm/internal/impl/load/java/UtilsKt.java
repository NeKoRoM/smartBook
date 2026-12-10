package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class UtilsKt {
    /* JADX INFO: renamed from: a */
    public static final AnnotationDescriptor m153511a(LazyJavaResolverContext c3, JavaWildcardType wildcardType) {
        AnnotationDescriptor next;
        Intrinsics.m151744j(c3, "c");
        Intrinsics.m151744j(wildcardType, "wildcardType");
        if (wildcardType.mo153309r() == null) {
            throw new IllegalArgumentException("Nullability annotations on unbounded wildcards aren't supported");
        }
        Iterator<AnnotationDescriptor> it = new LazyJavaAnnotations(c3, wildcardType, false, 4, null).iterator();
        while (it.hasNext()) {
            next = it.next();
            AnnotationDescriptor annotationDescriptor = next;
            for (FqName fqName : JavaNullabilityAnnotationSettingsKt.m153418f()) {
                if (Intrinsics.m151739e(annotationDescriptor.mo152850d(), fqName)) {
                    return next;
                }
            }
        }
        next = null;
        return next;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m153512b(CallableMemberDescriptor memberDescriptor) {
        Intrinsics.m151744j(memberDescriptor, "memberDescriptor");
        return (memberDescriptor instanceof FunctionDescriptor) && Intrinsics.m151739e(memberDescriptor.mo152664M(JavaMethodDescriptor.f177490J), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m153513c(JavaTypeEnhancementState javaTypeEnhancementState) {
        Intrinsics.m151744j(javaTypeEnhancementState, "javaTypeEnhancementState");
        return javaTypeEnhancementState.m153428c().invoke(JavaNullabilityAnnotationSettingsKt.m153417e()) == ReportLevel.STRICT;
    }

    /* JADX INFO: renamed from: d */
    public static final DescriptorVisibility m153514d(Visibility visibility) {
        Intrinsics.m151744j(visibility, "<this>");
        DescriptorVisibility descriptorVisibilityM153404g = JavaDescriptorVisibilities.m153404g(visibility);
        Intrinsics.m151743i(descriptorVisibilityM153404g, "toDescriptorVisibility(this)");
        return descriptorVisibilityM153404g;
    }
}
