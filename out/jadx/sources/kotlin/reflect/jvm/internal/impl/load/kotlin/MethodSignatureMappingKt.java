package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class MethodSignatureMappingKt {
    /* JADX INFO: renamed from: a */
    private static final void m154198a(StringBuilder sb, KotlinType kotlinType) {
        sb.append(m154204g(kotlinType));
    }

    /* JADX INFO: renamed from: b */
    public static final String m154199b(FunctionDescriptor functionDescriptor, boolean z2, boolean z3) {
        String strM155666b;
        Intrinsics.m151744j(functionDescriptor, "<this>");
        StringBuilder sb = new StringBuilder();
        if (z3) {
            if (functionDescriptor instanceof ConstructorDescriptor) {
                strM155666b = "<init>";
            } else {
                strM155666b = functionDescriptor.getName().m155666b();
                Intrinsics.m151743i(strM155666b, "name.asString()");
            }
            sb.append(strM155666b);
        }
        sb.append("(");
        ReceiverParameterDescriptor receiverParameterDescriptorMo152668e0 = functionDescriptor.mo152668e0();
        if (receiverParameterDescriptorMo152668e0 != null) {
            KotlinType type = receiverParameterDescriptorMo152668e0.getType();
            Intrinsics.m151743i(type, "it.type");
            m154198a(sb, type);
        }
        Iterator it = functionDescriptor.mo152669h().iterator();
        while (it.hasNext()) {
            KotlinType type2 = ((ValueParameterDescriptor) it.next()).getType();
            Intrinsics.m151743i(type2, "parameter.type");
            m154198a(sb, type2);
        }
        sb.append(")");
        if (z2) {
            if (DescriptorBasedTypeSignatureMappingKt.m154115c(functionDescriptor)) {
                sb.append("V");
            } else {
                KotlinType returnType = functionDescriptor.getReturnType();
                Intrinsics.m151741g(returnType);
                m154198a(sb, returnType);
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ String m154200c(FunctionDescriptor functionDescriptor, boolean z2, boolean z3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = true;
        }
        if ((i3 & 2) != 0) {
            z3 = true;
        }
        return m154199b(functionDescriptor, z2, z3);
    }

    /* JADX INFO: renamed from: d */
    public static final String m154201d(CallableDescriptor callableDescriptor) {
        Intrinsics.m151744j(callableDescriptor, "<this>");
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f177932a;
        if (DescriptorUtils.m156344E(callableDescriptor)) {
            return null;
        }
        DeclarationDescriptor declarationDescriptorMo152520b = callableDescriptor.mo152520b();
        ClassDescriptor classDescriptor = declarationDescriptorMo152520b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo152520b : null;
        if (classDescriptor == null || classDescriptor.getName().m155669h()) {
            return null;
        }
        CallableDescriptor callableDescriptorMo152665a = callableDescriptor.mo152665a();
        SimpleFunctionDescriptor simpleFunctionDescriptor = callableDescriptorMo152665a instanceof SimpleFunctionDescriptor ? (SimpleFunctionDescriptor) callableDescriptorMo152665a : null;
        if (simpleFunctionDescriptor == null) {
            return null;
        }
        return MethodSignatureBuildingUtilsKt.m154197a(signatureBuildingComponents, classDescriptor, m154200c(simpleFunctionDescriptor, false, false, 3, null));
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m154202e(CallableDescriptor f3) {
        FunctionDescriptor functionDescriptorM153361k;
        Intrinsics.m151744j(f3, "f");
        if (!(f3 instanceof FunctionDescriptor)) {
            return false;
        }
        FunctionDescriptor functionDescriptor = (FunctionDescriptor) f3;
        if (!Intrinsics.m151739e(functionDescriptor.getName().m155666b(), "remove") || functionDescriptor.mo152669h().size() != 1 || SpecialBuiltinMembers.m153482h((CallableMemberDescriptor) f3)) {
            return false;
        }
        List listMo152669h = functionDescriptor.mo152665a().mo152669h();
        Intrinsics.m151743i(listMo152669h, "f.original.valueParameters");
        KotlinType type = ((ValueParameterDescriptor) CollectionsKt.m151111Y0(listMo152669h)).getType();
        Intrinsics.m151743i(type, "f.original.valueParameters.single().type");
        JvmType jvmTypeM154204g = m154204g(type);
        JvmType.Primitive primitive = jvmTypeM154204g instanceof JvmType.Primitive ? (JvmType.Primitive) jvmTypeM154204g : null;
        if ((primitive != null ? primitive.m154172i() : null) != JvmPrimitiveType.INT || (functionDescriptorM153361k = BuiltinMethodsWithSpecialGenericSignature.m153361k(functionDescriptor)) == null) {
            return false;
        }
        List listMo152669h2 = functionDescriptorM153361k.mo152665a().mo152669h();
        Intrinsics.m151743i(listMo152669h2, "overridden.original.valueParameters");
        KotlinType type2 = ((ValueParameterDescriptor) CollectionsKt.m151111Y0(listMo152669h2)).getType();
        Intrinsics.m151743i(type2, "overridden.original.valueParameters.single().type");
        JvmType jvmTypeM154204g2 = m154204g(type2);
        DeclarationDescriptor declarationDescriptorMo152520b = functionDescriptorM153361k.mo152520b();
        Intrinsics.m151743i(declarationDescriptorMo152520b, "overridden.containingDeclaration");
        return Intrinsics.m151739e(DescriptorUtilsKt.m156624m(declarationDescriptorMo152520b), StandardNames.FqNames.f176542d0.m155639j()) && (jvmTypeM154204g2 instanceof JvmType.Object) && Intrinsics.m151739e(((JvmType.Object) jvmTypeM154204g2).m154171i(), "java/lang/Object");
    }

    /* JADX INFO: renamed from: f */
    public static final String m154203f(ClassDescriptor classDescriptor) {
        Intrinsics.m151744j(classDescriptor, "<this>");
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f176642a;
        FqNameUnsafe fqNameUnsafeM155639j = DescriptorUtilsKt.m156623l(classDescriptor).m155639j();
        Intrinsics.m151743i(fqNameUnsafeM155639j, "fqNameSafe.toUnsafe()");
        ClassId classIdM152580n = javaToKotlinClassMap.m152580n(fqNameUnsafeM155639j);
        if (classIdM152580n == null) {
            return DescriptorBasedTypeSignatureMappingKt.m154114b(classDescriptor, null, 2, null);
        }
        String strM156660f = JvmClassName.m156656b(classIdM152580n).m156660f();
        Intrinsics.m151743i(strM156660f, "byClassId(it).internalName");
        return strM156660f;
    }

    /* JADX INFO: renamed from: g */
    public static final JvmType m154204g(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        return (JvmType) DescriptorBasedTypeSignatureMappingKt.m154117e(kotlinType, JvmTypeFactoryImpl.f177919a, TypeMappingMode.f177939o, TypeMappingConfigurationImpl.f177934a, null, null, 32, null);
    }
}
