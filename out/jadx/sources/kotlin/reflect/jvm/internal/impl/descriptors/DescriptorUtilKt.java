package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.util.OperatorNameConventions;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class DescriptorUtilKt {
    /* JADX INFO: renamed from: a */
    public static final ClassifierDescriptor m152705a(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m151744j(declarationDescriptor, "<this>");
        DeclarationDescriptor declarationDescriptorMo152520b = declarationDescriptor.mo152520b();
        if (declarationDescriptorMo152520b == null || (declarationDescriptor instanceof PackageFragmentDescriptor)) {
            return null;
        }
        if (!m152706b(declarationDescriptorMo152520b)) {
            return m152705a(declarationDescriptorMo152520b);
        }
        if (declarationDescriptorMo152520b instanceof ClassifierDescriptor) {
            return (ClassifierDescriptor) declarationDescriptorMo152520b;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m152706b(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m151744j(declarationDescriptor, "<this>");
        return declarationDescriptor.mo152520b() instanceof PackageFragmentDescriptor;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m152707c(FunctionDescriptor functionDescriptor) {
        SimpleType simpleTypeMo152678r;
        KotlinType kotlinTypeM157624y;
        KotlinType returnType;
        Intrinsics.m151744j(functionDescriptor, "<this>");
        DeclarationDescriptor declarationDescriptorMo152520b = functionDescriptor.mo152520b();
        ClassDescriptor classDescriptor = declarationDescriptorMo152520b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo152520b : null;
        if (classDescriptor == null) {
            return false;
        }
        ClassDescriptor classDescriptor2 = InlineClassesUtilsKt.m156384f(classDescriptor) ? classDescriptor : null;
        if (classDescriptor2 == null || (simpleTypeMo152678r = classDescriptor2.mo152678r()) == null || (kotlinTypeM157624y = TypeUtilsKt.m157624y(simpleTypeMo152678r)) == null || (returnType = functionDescriptor.getReturnType()) == null || !Intrinsics.m151739e(functionDescriptor.getName(), OperatorNameConventions.f180173e)) {
            return false;
        }
        if ((!TypeUtilsKt.m157613n(returnType) && !TypeUtilsKt.m157614o(returnType)) || functionDescriptor.mo152669h().size() != 1) {
            return false;
        }
        KotlinType type = ((ValueParameterDescriptor) functionDescriptor.mo152669h().get(0)).getType();
        Intrinsics.m151743i(type, "valueParameters[0].type");
        return Intrinsics.m151739e(TypeUtilsKt.m157624y(type), kotlinTypeM157624y) && functionDescriptor.mo152663A0().isEmpty() && functionDescriptor.mo152668e0() == null;
    }

    /* JADX INFO: renamed from: d */
    public static final ClassDescriptor m152708d(ModuleDescriptor moduleDescriptor, FqName fqName, LookupLocation lookupLocation) {
        ClassifierDescriptor classifierDescriptorMo153651f;
        MemberScope memberScopeMo152681F;
        Intrinsics.m151744j(moduleDescriptor, "<this>");
        Intrinsics.m151744j(fqName, "fqName");
        Intrinsics.m151744j(lookupLocation, "lookupLocation");
        if (fqName.m155633d()) {
            return null;
        }
        FqName fqNameM155634e = fqName.m155634e();
        Intrinsics.m151743i(fqNameM155634e, "fqName.parent()");
        MemberScope memberScopeMo152803q = moduleDescriptor.mo152772L(fqNameM155634e).mo152803q();
        Name nameM155636g = fqName.m155636g();
        Intrinsics.m151743i(nameM155636g, "fqName.shortName()");
        ClassifierDescriptor classifierDescriptorMo153651f2 = memberScopeMo152803q.mo153651f(nameM155636g, lookupLocation);
        ClassDescriptor classDescriptor = classifierDescriptorMo153651f2 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo153651f2 : null;
        if (classDescriptor != null) {
            return classDescriptor;
        }
        FqName fqNameM155634e2 = fqName.m155634e();
        Intrinsics.m151743i(fqNameM155634e2, "fqName.parent()");
        ClassDescriptor classDescriptorM152708d = m152708d(moduleDescriptor, fqNameM155634e2, lookupLocation);
        if (classDescriptorM152708d == null || (memberScopeMo152681F = classDescriptorM152708d.mo152681F()) == null) {
            classifierDescriptorMo153651f = null;
        } else {
            Name nameM155636g2 = fqName.m155636g();
            Intrinsics.m151743i(nameM155636g2, "fqName.shortName()");
            classifierDescriptorMo153651f = memberScopeMo152681F.mo153651f(nameM155636g2, lookupLocation);
        }
        if (classifierDescriptorMo153651f instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo153651f;
        }
        return null;
    }
}
