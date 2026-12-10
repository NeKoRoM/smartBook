package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class InlineClassManglingRulesKt {
    /* JADX INFO: renamed from: a */
    private static final boolean m156647a(ClassDescriptor classDescriptor) {
        return Intrinsics.m151739e(DescriptorUtilsKt.m156623l(classDescriptor), StandardNames.f176489r);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m156648b(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m151744j(declarationDescriptor, "<this>");
        return InlineClassesUtilsKt.m156380b(declarationDescriptor) && !m156647a((ClassDescriptor) declarationDescriptor);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m156649c(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
        return classifierDescriptorMo152538d != null && m156648b(classifierDescriptorMo152538d);
    }

    /* JADX INFO: renamed from: d */
    private static final boolean m156650d(KotlinType kotlinType) {
        ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
        TypeParameterDescriptor typeParameterDescriptor = classifierDescriptorMo152538d instanceof TypeParameterDescriptor ? (TypeParameterDescriptor) classifierDescriptorMo152538d : null;
        if (typeParameterDescriptor == null) {
            return false;
        }
        return m156651e(TypeUtilsKt.m157609j(typeParameterDescriptor));
    }

    /* JADX INFO: renamed from: e */
    private static final boolean m156651e(KotlinType kotlinType) {
        return m156649c(kotlinType) || m156650d(kotlinType);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m156652f(CallableMemberDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        ClassConstructorDescriptor classConstructorDescriptor = descriptor instanceof ClassConstructorDescriptor ? (ClassConstructorDescriptor) descriptor : null;
        if (classConstructorDescriptor == null || DescriptorVisibilities.m152715g(classConstructorDescriptor.getVisibility())) {
            return false;
        }
        ClassDescriptor classDescriptorMo152690I = classConstructorDescriptor.mo152690I();
        Intrinsics.m151743i(classDescriptorMo152690I, "constructorDescriptor.constructedClass");
        if (InlineClassesUtilsKt.m156380b(classDescriptorMo152690I) || DescriptorUtils.m156346G(classConstructorDescriptor.mo152690I())) {
            return false;
        }
        List listMo152669h = classConstructorDescriptor.mo152669h();
        Intrinsics.m151743i(listMo152669h, "constructorDescriptor.valueParameters");
        List list = listMo152669h;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            KotlinType type = ((ValueParameterDescriptor) it.next()).getType();
            Intrinsics.m151743i(type, "it.type");
            if (m156651e(type)) {
                return true;
            }
        }
        return false;
    }
}
