package kotlin.reflect.jvm.internal.calls;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a=\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0005*\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\r\u001a\u00020\f*\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u000f\u001a\u00020\f*\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u000f\u0010\u000e\u001a\u0019\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b*\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b*\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u0004\u0018\u00010\u00162\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\"\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u0010*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"Ljava/lang/reflect/Member;", "M", "Lkotlin/reflect/jvm/internal/calls/Caller;", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "descriptor", "", "isDefault", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/reflect/jvm/internal/calls/Caller;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Z)Lkotlin/reflect/jvm/internal/calls/Caller;", "g", "(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Z", "Ljava/lang/Class;", "Ljava/lang/reflect/Method;", "f", "(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Ljava/lang/reflect/Method;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/reflect/jvm/internal/impl/types/KotlinType;", "i", "(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Ljava/lang/Class;", "Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;", "h", "(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Ljava/lang/Class;", "", "a", "(Ljava/lang/Object;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Ljava/lang/Object;", "getExpectedReceiverType", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;)Lorg/jetbrains/kotlin/types/KotlinType;", "expectedReceiverType", "kotlin-reflection"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class InlineClassAwareCallerKt {
    /* JADX INFO: renamed from: a */
    public static final Object m152330a(Object obj, CallableMemberDescriptor descriptor) {
        KotlinType kotlinTypeM152334e;
        Class clsM152338i;
        Method methodM152335f;
        Intrinsics.m151744j(descriptor, "descriptor");
        return (((descriptor instanceof PropertyDescriptor) && InlineClassesUtilsKt.m156383e((VariableDescriptor) descriptor)) || (kotlinTypeM152334e = m152334e(descriptor)) == null || (clsM152338i = m152338i(kotlinTypeM152334e)) == null || (methodM152335f = m152335f(clsM152338i, descriptor)) == null) ? obj : methodM152335f.invoke(obj, null);
    }

    /* JADX INFO: renamed from: b */
    public static final Caller m152331b(Caller caller, CallableMemberDescriptor descriptor, boolean z2) {
        KotlinType returnType;
        Intrinsics.m151744j(caller, "<this>");
        Intrinsics.m151744j(descriptor, "descriptor");
        if (!InlineClassesUtilsKt.m156379a(descriptor)) {
            List listMo152669h = descriptor.mo152669h();
            Intrinsics.m151743i(listMo152669h, "descriptor.valueParameters");
            List list = listMo152669h;
            if ((list instanceof Collection) && list.isEmpty()) {
                returnType = descriptor.getReturnType();
                return returnType != null ? caller : caller;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                KotlinType type = ((ValueParameterDescriptor) it.next()).getType();
                Intrinsics.m151743i(type, "it.type");
                if (InlineClassesUtilsKt.m156381c(type)) {
                }
            }
            returnType = descriptor.getReturnType();
            if ((returnType != null || !InlineClassesUtilsKt.m156381c(returnType)) && ((caller instanceof BoundCaller) || !m152336g(descriptor))) {
                return caller;
            }
        }
        return new InlineClassAwareCaller(descriptor, caller, z2);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Caller m152332c(Caller caller, CallableMemberDescriptor callableMemberDescriptor, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        return m152331b(caller, callableMemberDescriptor, z2);
    }

    /* JADX INFO: renamed from: d */
    public static final Method m152333d(Class cls, CallableMemberDescriptor descriptor) {
        Intrinsics.m151744j(cls, "<this>");
        Intrinsics.m151744j(descriptor, "descriptor");
        try {
            Method declaredMethod = cls.getDeclaredMethod("box-impl", m152335f(cls, descriptor).getReturnType());
            Intrinsics.m151743i(declaredMethod, "{\n        getDeclaredMet…riptor).returnType)\n    }");
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new KotlinReflectionInternalError("No box method found in inline class: " + cls + " (calling " + descriptor + ')');
        }
    }

    /* JADX INFO: renamed from: e */
    private static final KotlinType m152334e(CallableMemberDescriptor callableMemberDescriptor) {
        ReceiverParameterDescriptor receiverParameterDescriptorMo152668e0 = callableMemberDescriptor.mo152668e0();
        ReceiverParameterDescriptor receiverParameterDescriptorMo152666b0 = callableMemberDescriptor.mo152666b0();
        if (receiverParameterDescriptorMo152668e0 != null) {
            return receiverParameterDescriptorMo152668e0.getType();
        }
        if (receiverParameterDescriptorMo152666b0 != null) {
            if (callableMemberDescriptor instanceof ConstructorDescriptor) {
                return receiverParameterDescriptorMo152666b0.getType();
            }
            DeclarationDescriptor declarationDescriptorMo152520b = callableMemberDescriptor.mo152520b();
            ClassDescriptor classDescriptor = declarationDescriptorMo152520b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo152520b : null;
            if (classDescriptor != null) {
                return classDescriptor.mo152678r();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final Method m152335f(Class cls, CallableMemberDescriptor descriptor) {
        Intrinsics.m151744j(cls, "<this>");
        Intrinsics.m151744j(descriptor, "descriptor");
        try {
            Method declaredMethod = cls.getDeclaredMethod("unbox-impl", null);
            Intrinsics.m151743i(declaredMethod, "{\n        getDeclaredMet…LINE_CLASS_MEMBERS)\n    }");
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new KotlinReflectionInternalError("No unbox method found in inline class: " + cls + " (calling " + descriptor + ')');
        }
    }

    /* JADX INFO: renamed from: g */
    private static final boolean m152336g(CallableMemberDescriptor callableMemberDescriptor) {
        KotlinType kotlinTypeM152334e = m152334e(callableMemberDescriptor);
        return kotlinTypeM152334e != null && InlineClassesUtilsKt.m156381c(kotlinTypeM152334e);
    }

    /* JADX INFO: renamed from: h */
    public static final Class m152337h(DeclarationDescriptor declarationDescriptor) {
        if (!(declarationDescriptor instanceof ClassDescriptor) || !InlineClassesUtilsKt.m156380b(declarationDescriptor)) {
            return null;
        }
        ClassDescriptor classDescriptor = (ClassDescriptor) declarationDescriptor;
        Class clsM152294p = UtilKt.m152294p(classDescriptor);
        if (clsM152294p != null) {
            return clsM152294p;
        }
        throw new KotlinReflectionInternalError("Class object for the class " + classDescriptor.getName() + " cannot be found (classId=" + DescriptorUtilsKt.m156622k((ClassifierDescriptor) declarationDescriptor) + ')');
    }

    /* JADX INFO: renamed from: i */
    public static final Class m152338i(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        Class clsM152337h = m152337h(kotlinType.mo156539J0().mo152538d());
        if (clsM152337h == null) {
            return null;
        }
        if (!TypeUtils.m157397l(kotlinType)) {
            return clsM152337h;
        }
        KotlinType kotlinTypeM156385g = InlineClassesUtilsKt.m156385g(kotlinType);
        if (kotlinTypeM156385g == null || TypeUtils.m157397l(kotlinTypeM156385g) || KotlinBuiltIns.m152410s0(kotlinTypeM156385g)) {
            return null;
        }
        return clsM152337h;
    }
}
