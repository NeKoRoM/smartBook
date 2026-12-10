package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.checker.TypeCheckingProcedure;

/* JADX INFO: loaded from: classes2.dex */
@JvmName
@SourceDebugExtension
public final class SpecialBuiltinMembers {
    /* JADX INFO: renamed from: a */
    public static final boolean m153475a(CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.m151744j(callableMemberDescriptor, "<this>");
        return m153478d(callableMemberDescriptor) != null;
    }

    /* JADX INFO: renamed from: b */
    public static final String m153476b(CallableMemberDescriptor callableMemberDescriptor) {
        CallableMemberDescriptor callableMemberDescriptorM156630s;
        Name nameM153355i;
        Intrinsics.m151744j(callableMemberDescriptor, "callableMemberDescriptor");
        CallableMemberDescriptor callableMemberDescriptorM153477c = m153477c(callableMemberDescriptor);
        if (callableMemberDescriptorM153477c == null || (callableMemberDescriptorM156630s = DescriptorUtilsKt.m156630s(callableMemberDescriptorM153477c)) == null) {
            return null;
        }
        if (callableMemberDescriptorM156630s instanceof PropertyDescriptor) {
            return ClassicBuiltinSpecialProperties.f177311a.m153375a(callableMemberDescriptorM156630s);
        }
        if (!(callableMemberDescriptorM156630s instanceof SimpleFunctionDescriptor) || (nameM153355i = BuiltinMethodsWithDifferentJvmName.f177301n.m153355i((SimpleFunctionDescriptor) callableMemberDescriptorM156630s)) == null) {
            return null;
        }
        return nameM153355i.m155666b();
    }

    /* JADX INFO: renamed from: c */
    private static final CallableMemberDescriptor m153477c(CallableMemberDescriptor callableMemberDescriptor) {
        if (KotlinBuiltIns.m152396g0(callableMemberDescriptor)) {
            return m153478d(callableMemberDescriptor);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final CallableMemberDescriptor m153478d(CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.m151744j(callableMemberDescriptor, "<this>");
        if (!SpecialGenericSignatures.f177418a.m153501g().contains(callableMemberDescriptor.getName()) && !BuiltinSpecialProperties.f177306a.m153369d().contains(DescriptorUtilsKt.m156630s(callableMemberDescriptor).getName())) {
            return null;
        }
        if (callableMemberDescriptor instanceof PropertyDescriptor ? true : callableMemberDescriptor instanceof PropertyAccessorDescriptor) {
            return DescriptorUtilsKt.m156617f(callableMemberDescriptor, false, new Function1<CallableMemberDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers$getOverriddenBuiltinWithDifferentJvmName$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(CallableMemberDescriptor it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(ClassicBuiltinSpecialProperties.f177311a.m153376b(DescriptorUtilsKt.m156630s(it)));
                }
            }, 1, null);
        }
        if (callableMemberDescriptor instanceof SimpleFunctionDescriptor) {
            return DescriptorUtilsKt.m156617f(callableMemberDescriptor, false, new Function1<CallableMemberDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers$getOverriddenBuiltinWithDifferentJvmName$2
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(CallableMemberDescriptor it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(BuiltinMethodsWithDifferentJvmName.f177301n.m153356j((SimpleFunctionDescriptor) it));
                }
            }, 1, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final CallableMemberDescriptor m153479e(CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.m151744j(callableMemberDescriptor, "<this>");
        CallableMemberDescriptor callableMemberDescriptorM153478d = m153478d(callableMemberDescriptor);
        if (callableMemberDescriptorM153478d != null) {
            return callableMemberDescriptorM153478d;
        }
        BuiltinMethodsWithSpecialGenericSignature builtinMethodsWithSpecialGenericSignature = BuiltinMethodsWithSpecialGenericSignature.f177303n;
        Name name = callableMemberDescriptor.getName();
        Intrinsics.m151743i(name, "name");
        if (builtinMethodsWithSpecialGenericSignature.m153363l(name)) {
            return DescriptorUtilsKt.m156617f(callableMemberDescriptor, false, new Function1<CallableMemberDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers$getOverriddenSpecialBuiltin$2
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(CallableMemberDescriptor it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(KotlinBuiltIns.m152396g0(it) && BuiltinMethodsWithSpecialGenericSignature.m153362m(it) != null);
                }
            }, 1, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m153480f(ClassDescriptor classDescriptor, CallableDescriptor specialCallableDescriptor) {
        Intrinsics.m151744j(classDescriptor, "<this>");
        Intrinsics.m151744j(specialCallableDescriptor, "specialCallableDescriptor");
        DeclarationDescriptor declarationDescriptorMo152520b = specialCallableDescriptor.mo152520b();
        Intrinsics.m151742h(declarationDescriptorMo152520b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        SimpleType simpleTypeMo152678r = ((ClassDescriptor) declarationDescriptorMo152520b).mo152678r();
        Intrinsics.m151743i(simpleTypeMo152678r, "specialCallableDescripto…ssDescriptor).defaultType");
        for (ClassDescriptor classDescriptorM156371s = DescriptorUtils.m156371s(classDescriptor); classDescriptorM156371s != null; classDescriptorM156371s = DescriptorUtils.m156371s(classDescriptorM156371s)) {
            if (!(classDescriptorM156371s instanceof JavaClassDescriptor) && TypeCheckingProcedure.m157537b(classDescriptorM156371s.mo152678r(), simpleTypeMo152678r) != null) {
                return !KotlinBuiltIns.m152396g0(classDescriptorM156371s);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m153481g(CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.m151744j(callableMemberDescriptor, "<this>");
        return DescriptorUtilsKt.m156630s(callableMemberDescriptor).mo152520b() instanceof JavaClassDescriptor;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m153482h(CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.m151744j(callableMemberDescriptor, "<this>");
        return m153481g(callableMemberDescriptor) || KotlinBuiltIns.m152396g0(callableMemberDescriptor);
    }
}
