package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

/* JADX INFO: loaded from: classes2.dex */
public final class BuiltinMethodsWithDifferentJvmName extends SpecialGenericSignatures {

    /* JADX INFO: renamed from: n */
    public static final BuiltinMethodsWithDifferentJvmName f177301n = new BuiltinMethodsWithDifferentJvmName();

    private BuiltinMethodsWithDifferentJvmName() {
    }

    /* JADX INFO: renamed from: i */
    public final Name m153355i(SimpleFunctionDescriptor functionDescriptor) {
        Intrinsics.m151744j(functionDescriptor, "functionDescriptor");
        Map mapM153504j = SpecialGenericSignatures.f177418a.m153504j();
        String strM154201d = MethodSignatureMappingKt.m154201d(functionDescriptor);
        if (strM154201d == null) {
            return null;
        }
        return (Name) mapM153504j.get(strM154201d);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m153356j(final SimpleFunctionDescriptor functionDescriptor) {
        Intrinsics.m151744j(functionDescriptor, "functionDescriptor");
        return KotlinBuiltIns.m152396g0(functionDescriptor) && DescriptorUtilsKt.m156617f(functionDescriptor, false, new Function1<CallableMemberDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithDifferentJvmName$isBuiltinFunctionWithDifferentNameInJvm$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(CallableMemberDescriptor it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(SpecialGenericSignatures.f177418a.m153504j().containsKey(MethodSignatureMappingKt.m154201d(functionDescriptor)));
            }
        }, 1, null) != null;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m153357k(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        Intrinsics.m151744j(simpleFunctionDescriptor, "<this>");
        return Intrinsics.m151739e(simpleFunctionDescriptor.getName().m155666b(), "removeAt") && Intrinsics.m151739e(MethodSignatureMappingKt.m154201d(simpleFunctionDescriptor), SpecialGenericSignatures.f177418a.m153502h().m153508b());
    }
}
