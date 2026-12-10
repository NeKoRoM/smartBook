package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.MultiFieldValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class InlineClassesUtilsKt {

    /* JADX INFO: renamed from: a */
    private static final FqName f179192a;

    /* JADX INFO: renamed from: b */
    private static final ClassId f179193b;

    static {
        FqName fqName = new FqName("kotlin.jvm.JvmInline");
        f179192a = fqName;
        ClassId classIdM155619m = ClassId.m155619m(fqName);
        Intrinsics.m151743i(classIdM155619m, "topLevel(JVM_INLINE_ANNOTATION_FQ_NAME)");
        f179193b = classIdM155619m;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m156379a(CallableDescriptor callableDescriptor) {
        Intrinsics.m151744j(callableDescriptor, "<this>");
        if (callableDescriptor instanceof PropertyGetterDescriptor) {
            PropertyDescriptor correspondingProperty = ((PropertyGetterDescriptor) callableDescriptor).mo152808g0();
            Intrinsics.m151743i(correspondingProperty, "correspondingProperty");
            if (m156383e(correspondingProperty)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m156380b(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m151744j(declarationDescriptor, "<this>");
        return (declarationDescriptor instanceof ClassDescriptor) && (((ClassDescriptor) declarationDescriptor).mo152522f0() instanceof InlineClassRepresentation);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m156381c(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
        if (classifierDescriptorMo152538d != null) {
            return m156380b(classifierDescriptorMo152538d);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m156382d(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m151744j(declarationDescriptor, "<this>");
        return (declarationDescriptor instanceof ClassDescriptor) && (((ClassDescriptor) declarationDescriptor).mo152522f0() instanceof MultiFieldValueClassRepresentation);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m156383e(VariableDescriptor variableDescriptor) {
        InlineClassRepresentation inlineClassRepresentationM156625n;
        Intrinsics.m151744j(variableDescriptor, "<this>");
        if (variableDescriptor.mo152668e0() == null) {
            DeclarationDescriptor declarationDescriptorMo152520b = variableDescriptor.mo152520b();
            Name nameM152764c = null;
            ClassDescriptor classDescriptor = declarationDescriptorMo152520b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo152520b : null;
            if (classDescriptor != null && (inlineClassRepresentationM156625n = DescriptorUtilsKt.m156625n(classDescriptor)) != null) {
                nameM152764c = inlineClassRepresentationM156625n.m152764c();
            }
            if (Intrinsics.m151739e(nameM152764c, variableDescriptor.getName())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m156384f(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m151744j(declarationDescriptor, "<this>");
        return m156380b(declarationDescriptor) || m156382d(declarationDescriptor);
    }

    /* JADX INFO: renamed from: g */
    public static final KotlinType m156385g(KotlinType kotlinType) {
        InlineClassRepresentation inlineClassRepresentationM156625n;
        Intrinsics.m151744j(kotlinType, "<this>");
        ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
        ClassDescriptor classDescriptor = classifierDescriptorMo152538d instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo152538d : null;
        if (classDescriptor == null || (inlineClassRepresentationM156625n = DescriptorUtilsKt.m156625n(classDescriptor)) == null) {
            return null;
        }
        return (SimpleType) inlineClassRepresentationM156625n.m152765d();
    }
}
