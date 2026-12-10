package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.JvmType;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes2.dex */
public final class JavaIncompatibilityRulesOverridabilityCondition implements ExternalOverridabilityCondition {

    /* JADX INFO: renamed from: a */
    public static final Companion f177330a = new Companion(null);

    /* JADX INFO: loaded from: classes12.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        private final boolean m153409b(FunctionDescriptor functionDescriptor) {
            if (functionDescriptor.mo152669h().size() != 1) {
                return false;
            }
            DeclarationDescriptor declarationDescriptorMo152520b = functionDescriptor.mo152520b();
            ClassDescriptor classDescriptor = declarationDescriptorMo152520b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo152520b : null;
            if (classDescriptor == null) {
                return false;
            }
            List listMo152669h = functionDescriptor.mo152669h();
            Intrinsics.m151743i(listMo152669h, "f.valueParameters");
            ClassifierDescriptor classifierDescriptorMo152538d = ((ValueParameterDescriptor) CollectionsKt.m151111Y0(listMo152669h)).getType().mo156539J0().mo152538d();
            ClassDescriptor classDescriptor2 = classifierDescriptorMo152538d instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo152538d : null;
            return classDescriptor2 != null && KotlinBuiltIns.m152409r0(classDescriptor) && Intrinsics.m151739e(DescriptorUtilsKt.m156623l(classDescriptor), DescriptorUtilsKt.m156623l(classDescriptor2));
        }

        /* JADX INFO: renamed from: c */
        private final JvmType m153410c(FunctionDescriptor functionDescriptor, ValueParameterDescriptor valueParameterDescriptor) {
            if (MethodSignatureMappingKt.m154202e(functionDescriptor) || m153409b(functionDescriptor)) {
                KotlinType type = valueParameterDescriptor.getType();
                Intrinsics.m151743i(type, "valueParameterDescriptor.type");
                return MethodSignatureMappingKt.m154204g(TypeUtilsKt.m157622w(type));
            }
            KotlinType type2 = valueParameterDescriptor.getType();
            Intrinsics.m151743i(type2, "valueParameterDescriptor.type");
            return MethodSignatureMappingKt.m154204g(type2);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m153411a(CallableDescriptor superDescriptor, CallableDescriptor subDescriptor) {
            Intrinsics.m151744j(superDescriptor, "superDescriptor");
            Intrinsics.m151744j(subDescriptor, "subDescriptor");
            if ((subDescriptor instanceof JavaMethodDescriptor) && (superDescriptor instanceof FunctionDescriptor)) {
                JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) subDescriptor;
                javaMethodDescriptor.mo152669h().size();
                FunctionDescriptor functionDescriptor = (FunctionDescriptor) superDescriptor;
                functionDescriptor.mo152669h().size();
                List listMo152669h = javaMethodDescriptor.mo152665a().mo152669h();
                Intrinsics.m151743i(listMo152669h, "subDescriptor.original.valueParameters");
                List listMo152669h2 = functionDescriptor.mo152665a().mo152669h();
                Intrinsics.m151743i(listMo152669h2, "superDescriptor.original.valueParameters");
                for (Pair pair : CollectionsKt.m151157y1(listMo152669h, listMo152669h2)) {
                    ValueParameterDescriptor subParameter = (ValueParameterDescriptor) pair.getFirst();
                    ValueParameterDescriptor superParameter = (ValueParameterDescriptor) pair.getSecond();
                    Intrinsics.m151743i(subParameter, "subParameter");
                    boolean z2 = m153410c((FunctionDescriptor) subDescriptor, subParameter) instanceof JvmType.Primitive;
                    Intrinsics.m151743i(superParameter, "superParameter");
                    if (z2 != (m153410c(functionDescriptor, superParameter) instanceof JvmType.Primitive)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private final boolean m153408c(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, ClassDescriptor classDescriptor) {
        if ((callableDescriptor instanceof CallableMemberDescriptor) && (callableDescriptor2 instanceof FunctionDescriptor) && !KotlinBuiltIns.m152396g0(callableDescriptor2)) {
            BuiltinMethodsWithSpecialGenericSignature builtinMethodsWithSpecialGenericSignature = BuiltinMethodsWithSpecialGenericSignature.f177303n;
            FunctionDescriptor functionDescriptor = (FunctionDescriptor) callableDescriptor2;
            Name name = functionDescriptor.getName();
            Intrinsics.m151743i(name, "subDescriptor.name");
            if (!builtinMethodsWithSpecialGenericSignature.m153363l(name)) {
                SpecialGenericSignatures.Companion companion = SpecialGenericSignatures.f177418a;
                Name name2 = functionDescriptor.getName();
                Intrinsics.m151743i(name2, "subDescriptor.name");
                if (!companion.m153505k(name2)) {
                    return false;
                }
            }
            CallableMemberDescriptor callableMemberDescriptorM153479e = SpecialBuiltinMembers.m153479e((CallableMemberDescriptor) callableDescriptor);
            boolean z2 = callableDescriptor instanceof FunctionDescriptor;
            FunctionDescriptor functionDescriptor2 = z2 ? (FunctionDescriptor) callableDescriptor : null;
            if (!(functionDescriptor2 != null && functionDescriptor.mo152739D0() == functionDescriptor2.mo152739D0()) && (callableMemberDescriptorM153479e == null || !functionDescriptor.mo152739D0())) {
                return true;
            }
            if ((classDescriptor instanceof JavaClassDescriptor) && functionDescriptor.mo152742x0() == null && callableMemberDescriptorM153479e != null && !SpecialBuiltinMembers.m153480f(classDescriptor, callableMemberDescriptorM153479e)) {
                if ((callableMemberDescriptorM153479e instanceof FunctionDescriptor) && z2 && BuiltinMethodsWithSpecialGenericSignature.m153361k((FunctionDescriptor) callableMemberDescriptorM153479e) != null) {
                    String strM154200c = MethodSignatureMappingKt.m154200c(functionDescriptor, false, false, 2, null);
                    FunctionDescriptor functionDescriptorMo152665a = ((FunctionDescriptor) callableDescriptor).mo152665a();
                    Intrinsics.m151743i(functionDescriptorMo152665a, "superDescriptor.original");
                    if (Intrinsics.m151739e(strM154200c, MethodSignatureMappingKt.m154200c(functionDescriptorMo152665a, false, false, 2, null))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    /* JADX INFO: renamed from: a */
    public ExternalOverridabilityCondition.Contract mo153384a() {
        return ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    /* JADX INFO: renamed from: b */
    public ExternalOverridabilityCondition.Result mo153385b(CallableDescriptor superDescriptor, CallableDescriptor subDescriptor, ClassDescriptor classDescriptor) {
        Intrinsics.m151744j(superDescriptor, "superDescriptor");
        Intrinsics.m151744j(subDescriptor, "subDescriptor");
        if (!m153408c(superDescriptor, subDescriptor, classDescriptor) && !f177330a.m153411a(superDescriptor, subDescriptor)) {
            return ExternalOverridabilityCondition.Result.UNKNOWN;
        }
        return ExternalOverridabilityCondition.Result.INCOMPATIBLE;
    }
}
