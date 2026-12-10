package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class BuiltinMethodsWithSpecialGenericSignature extends SpecialGenericSignatures {

    /* JADX INFO: renamed from: n */
    public static final BuiltinMethodsWithSpecialGenericSignature f177303n = new BuiltinMethodsWithSpecialGenericSignature();

    private BuiltinMethodsWithSpecialGenericSignature() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final boolean m153360j(CallableMemberDescriptor callableMemberDescriptor) {
        return CollectionsKt.m151126j0(SpecialGenericSignatures.f177418a.m153499e(), MethodSignatureMappingKt.m154201d(callableMemberDescriptor));
    }

    /* JADX INFO: renamed from: k */
    public static final FunctionDescriptor m153361k(FunctionDescriptor functionDescriptor) {
        Intrinsics.m151744j(functionDescriptor, "functionDescriptor");
        BuiltinMethodsWithSpecialGenericSignature builtinMethodsWithSpecialGenericSignature = f177303n;
        Name name = functionDescriptor.getName();
        Intrinsics.m151743i(name, "functionDescriptor.name");
        if (builtinMethodsWithSpecialGenericSignature.m153363l(name)) {
            return (FunctionDescriptor) DescriptorUtilsKt.m156617f(functionDescriptor, false, new Function1<CallableMemberDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature$getOverriddenBuiltinFunctionWithErasedValueParametersInJava$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(CallableMemberDescriptor it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(BuiltinMethodsWithSpecialGenericSignature.f177303n.m153360j(it));
                }
            }, 1, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static final SpecialGenericSignatures.SpecialSignatureInfo m153362m(CallableMemberDescriptor callableMemberDescriptor) {
        CallableMemberDescriptor callableMemberDescriptorM156617f;
        String strM154201d;
        Intrinsics.m151744j(callableMemberDescriptor, "<this>");
        SpecialGenericSignatures.Companion companion = SpecialGenericSignatures.f177418a;
        if (!companion.m153498d().contains(callableMemberDescriptor.getName()) || (callableMemberDescriptorM156617f = DescriptorUtilsKt.m156617f(callableMemberDescriptor, false, new Function1<CallableMemberDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature$getSpecialSignatureInfo$builtinSignature$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(CallableMemberDescriptor it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf((it instanceof FunctionDescriptor) && BuiltinMethodsWithSpecialGenericSignature.f177303n.m153360j(it));
            }
        }, 1, null)) == null || (strM154201d = MethodSignatureMappingKt.m154201d(callableMemberDescriptorM156617f)) == null) {
            return null;
        }
        return companion.m153506l(strM154201d);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m153363l(Name name) {
        Intrinsics.m151744j(name, "<this>");
        return SpecialGenericSignatures.f177418a.m153498d().contains(name);
    }
}
