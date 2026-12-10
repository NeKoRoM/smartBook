package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMapping;
import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMappingUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;

/* JADX INFO: loaded from: classes.dex */
public final class DescriptorsJvmAbiUtil {
    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m153379a(int i3) {
        Object[] objArr = new Object[3];
        if (i3 == 1 || i3 == 2) {
            objArr[0] = "companionObject";
        } else if (i3 != 3) {
            objArr[0] = "propertyDescriptor";
        } else {
            objArr[0] = "memberDescriptor";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil";
        if (i3 == 1) {
            objArr[2] = "isClassCompanionObjectWithBackingFieldsInOuter";
        } else if (i3 == 2) {
            objArr[2] = "isMappedIntrinsicCompanionObject";
        } else if (i3 != 3) {
            objArr[2] = "isPropertyWithBackingFieldInOuterClass";
        } else {
            objArr[2] = "hasJvmFieldAnnotation";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m153380b(CallableMemberDescriptor callableMemberDescriptor) {
        FieldDescriptor fieldDescriptorMo152810N;
        if (callableMemberDescriptor == null) {
            m153379a(3);
        }
        if ((callableMemberDescriptor instanceof PropertyDescriptor) && (fieldDescriptorMo152810N = ((PropertyDescriptor) callableMemberDescriptor).mo152810N()) != null && fieldDescriptorMo152810N.getAnnotations().mo152859X1(JvmAbi.f177358b)) {
            return true;
        }
        return callableMemberDescriptor.getAnnotations().mo152859X1(JvmAbi.f177358b);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m153381c(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m153379a(1);
        }
        return DescriptorUtils.m156376x(declarationDescriptor) && DescriptorUtils.m156375w(declarationDescriptor.mo152520b()) && !m153382d((ClassDescriptor) declarationDescriptor);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m153382d(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m153379a(2);
        }
        return CompanionObjectMappingUtilsKt.m152353a(CompanionObjectMapping.f176419a, classDescriptor);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m153383e(PropertyDescriptor propertyDescriptor) {
        if (propertyDescriptor == null) {
            m153379a(0);
        }
        if (propertyDescriptor.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            return false;
        }
        if (m153381c(propertyDescriptor.mo152520b())) {
            return true;
        }
        return DescriptorUtils.m156376x(propertyDescriptor.mo152520b()) && m153380b(propertyDescriptor);
    }
}
