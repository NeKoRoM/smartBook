package kotlin.reflect.jvm.internal.impl.resolve;

import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.Collections;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ReceiverParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.NameUtils;
import kotlin.reflect.jvm.internal.impl.name.StandardClassIds;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ContextClassReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ContextReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ExtensionReceiver;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes2.dex */
public class DescriptorFactory {

    private static class DefaultClassConstructorDescriptor extends ClassConstructorDescriptorImpl {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DefaultClassConstructorDescriptor(ClassDescriptor classDescriptor, SourceElement sourceElement, boolean z2) {
            super(classDescriptor, null, Annotations.f176841A8.m152862b(), true, CallableMemberDescriptor.Kind.DECLARATION, sourceElement);
            if (classDescriptor == null) {
                m156339S(0);
            }
            if (sourceElement == null) {
                m156339S(1);
            }
            m152919m1(Collections.emptyList(), DescriptorUtils.m156363k(classDescriptor, z2));
        }

        /* JADX INFO: renamed from: S */
        private static /* synthetic */ void m156339S(int i3) {
            Object[] objArr = new Object[3];
            if (i3 != 1) {
                objArr[0] = "containingClass";
            } else {
                objArr[0] = "source";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory$DefaultClassConstructorDescriptor";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m156322a(int i3) {
        String str = (i3 == 12 || i3 == 23 || i3 == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 12 || i3 == 23 || i3 == 25) ? 2 : 3];
        switch (i3) {
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 33:
            case C24020c9.f164483J /* 35 */:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case 7:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case 6:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = "visibility";
                break;
            case 12:
            case 23:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case 22:
            case 24:
            case 26:
                objArr[0] = "enumClass";
                break;
            case 27:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case 29:
                objArr[0] = "descriptor";
                break;
            case 30:
            case 32:
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                objArr[0] = "owner";
                break;
        }
        if (i3 == 12) {
            objArr[1] = "createSetter";
        } else if (i3 == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i3 != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i3) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case 23:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 29:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case 32:
            case 33:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
            case C24020c9.f164483J /* 35 */:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 12 && i3 != 23 && i3 != 25) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static ReceiverParameterDescriptor m156323b(CallableDescriptor callableDescriptor, KotlinType kotlinType, Name name, Annotations annotations, int i3) {
        if (callableDescriptor == null) {
            m156322a(32);
        }
        if (annotations == null) {
            m156322a(33);
        }
        if (kotlinType == null) {
            return null;
        }
        return new ReceiverParameterDescriptorImpl(callableDescriptor, new ContextReceiver(callableDescriptor, kotlinType, name, null), annotations, NameUtils.m155670a(i3));
    }

    /* JADX INFO: renamed from: c */
    public static ReceiverParameterDescriptor m156324c(ClassDescriptor classDescriptor, KotlinType kotlinType, Name name, Annotations annotations, int i3) {
        if (classDescriptor == null) {
            m156322a(34);
        }
        if (annotations == null) {
            m156322a(35);
        }
        if (kotlinType == null) {
            return null;
        }
        return new ReceiverParameterDescriptorImpl(classDescriptor, new ContextClassReceiver(classDescriptor, kotlinType, name, null), annotations, NameUtils.m155670a(i3));
    }

    /* JADX INFO: renamed from: d */
    public static PropertyGetterDescriptorImpl m156325d(PropertyDescriptor propertyDescriptor, Annotations annotations) {
        if (propertyDescriptor == null) {
            m156322a(13);
        }
        if (annotations == null) {
            m156322a(14);
        }
        return m156331j(propertyDescriptor, annotations, true, false, false);
    }

    /* JADX INFO: renamed from: e */
    public static PropertySetterDescriptorImpl m156326e(PropertyDescriptor propertyDescriptor, Annotations annotations, Annotations annotations2) {
        if (propertyDescriptor == null) {
            m156322a(0);
        }
        if (annotations == null) {
            m156322a(1);
        }
        if (annotations2 == null) {
            m156322a(2);
        }
        return m156335n(propertyDescriptor, annotations, annotations2, true, false, false, propertyDescriptor.mo152521f());
    }

    /* JADX INFO: renamed from: f */
    public static PropertyDescriptor m156327f(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m156322a(26);
        }
        ClassDescriptor classDescriptorM152733a = FindClassInModuleKt.m152733a(DescriptorUtils.m156359g(classDescriptor), StandardClassIds.f178817a.m155682i());
        if (classDescriptorM152733a == null) {
            return null;
        }
        Annotations.Companion companion = Annotations.f176841A8;
        Annotations annotationsM152862b = companion.m152862b();
        Modality modality = Modality.FINAL;
        DescriptorVisibility descriptorVisibility = DescriptorVisibilities.f176746e;
        Name name = StandardNames.f176476e;
        CallableMemberDescriptor.Kind kind = CallableMemberDescriptor.Kind.SYNTHESIZED;
        PropertyDescriptorImpl propertyDescriptorImplM153063L0 = PropertyDescriptorImpl.m153063L0(classDescriptor, annotationsM152862b, modality, descriptorVisibility, false, name, kind, classDescriptor.mo152521f(), false, false, false, false, false, false);
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl = new PropertyGetterDescriptorImpl(propertyDescriptorImplM153063L0, companion.m152862b(), modality, descriptorVisibility, false, false, false, kind, null, classDescriptor.mo152521f());
        propertyDescriptorImplM153063L0.m153075R0(propertyGetterDescriptorImpl, null);
        propertyDescriptorImplM153063L0.m153081Y0(KotlinTypeFactory.m157227h(TypeAttributes.f179844c.m157306h(), classDescriptorM152733a.mo152527m(), Collections.singletonList(new TypeProjectionImpl(classDescriptor.mo152678r())), false), Collections.emptyList(), null, null, Collections.emptyList());
        propertyGetterDescriptorImpl.m153108M0(propertyDescriptorImplM153063L0.getReturnType());
        return propertyDescriptorImplM153063L0;
    }

    /* JADX INFO: renamed from: g */
    public static SimpleFunctionDescriptor m156328g(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m156322a(24);
        }
        Annotations.Companion companion = Annotations.f176841A8;
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplM153115h1 = SimpleFunctionDescriptorImpl.m153115h1(classDescriptor, companion.m152862b(), StandardNames.f176477f, CallableMemberDescriptor.Kind.SYNTHESIZED, classDescriptor.mo152521f());
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplM153118j1 = simpleFunctionDescriptorImplM153115h1.mo152964N0(null, null, Collections.emptyList(), Collections.emptyList(), Collections.singletonList(new ValueParameterDescriptorImpl(simpleFunctionDescriptorImplM153115h1, null, 0, companion.m152862b(), Name.m155663g("value"), DescriptorUtilsKt.m156621j(classDescriptor).m152436W(), false, false, false, null, classDescriptor.mo152521f())), classDescriptor.mo152678r(), Modality.FINAL, DescriptorVisibilities.f176746e);
        if (simpleFunctionDescriptorImplM153118j1 == null) {
            m156322a(25);
        }
        return simpleFunctionDescriptorImplM153118j1;
    }

    /* JADX INFO: renamed from: h */
    public static SimpleFunctionDescriptor m156329h(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m156322a(22);
        }
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplM153118j1 = SimpleFunctionDescriptorImpl.m153115h1(classDescriptor, Annotations.f176841A8.m152862b(), StandardNames.f176475d, CallableMemberDescriptor.Kind.SYNTHESIZED, classDescriptor.mo152521f()).mo152964N0(null, null, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), DescriptorUtilsKt.m156621j(classDescriptor).m152446l(Variance.INVARIANT, classDescriptor.mo152678r()), Modality.FINAL, DescriptorVisibilities.f176746e);
        if (simpleFunctionDescriptorImplM153118j1 == null) {
            m156322a(23);
        }
        return simpleFunctionDescriptorImplM153118j1;
    }

    /* JADX INFO: renamed from: i */
    public static ReceiverParameterDescriptor m156330i(CallableDescriptor callableDescriptor, KotlinType kotlinType, Annotations annotations) {
        if (callableDescriptor == null) {
            m156322a(30);
        }
        if (annotations == null) {
            m156322a(31);
        }
        if (kotlinType == null) {
            return null;
        }
        return new ReceiverParameterDescriptorImpl(callableDescriptor, new ExtensionReceiver(callableDescriptor, kotlinType, null), annotations);
    }

    /* JADX INFO: renamed from: j */
    public static PropertyGetterDescriptorImpl m156331j(PropertyDescriptor propertyDescriptor, Annotations annotations, boolean z2, boolean z3, boolean z4) {
        if (propertyDescriptor == null) {
            m156322a(15);
        }
        if (annotations == null) {
            m156322a(16);
        }
        return m156332k(propertyDescriptor, annotations, z2, z3, z4, propertyDescriptor.mo152521f());
    }

    /* JADX INFO: renamed from: k */
    public static PropertyGetterDescriptorImpl m156332k(PropertyDescriptor propertyDescriptor, Annotations annotations, boolean z2, boolean z3, boolean z4, SourceElement sourceElement) {
        if (propertyDescriptor == null) {
            m156322a(17);
        }
        if (annotations == null) {
            m156322a(18);
        }
        if (sourceElement == null) {
            m156322a(19);
        }
        return new PropertyGetterDescriptorImpl(propertyDescriptor, annotations, propertyDescriptor.mo152525i(), propertyDescriptor.getVisibility(), z2, z3, z4, CallableMemberDescriptor.Kind.DECLARATION, null, sourceElement);
    }

    /* JADX INFO: renamed from: l */
    public static ClassConstructorDescriptorImpl m156333l(ClassDescriptor classDescriptor, SourceElement sourceElement) {
        if (classDescriptor == null) {
            m156322a(20);
        }
        if (sourceElement == null) {
            m156322a(21);
        }
        return new DefaultClassConstructorDescriptor(classDescriptor, sourceElement, false);
    }

    /* JADX INFO: renamed from: m */
    public static PropertySetterDescriptorImpl m156334m(PropertyDescriptor propertyDescriptor, Annotations annotations, Annotations annotations2, boolean z2, boolean z3, boolean z4, DescriptorVisibility descriptorVisibility, SourceElement sourceElement) {
        if (propertyDescriptor == null) {
            m156322a(7);
        }
        if (annotations == null) {
            m156322a(8);
        }
        if (annotations2 == null) {
            m156322a(9);
        }
        if (descriptorVisibility == null) {
            m156322a(10);
        }
        if (sourceElement == null) {
            m156322a(11);
        }
        PropertySetterDescriptorImpl propertySetterDescriptorImpl = new PropertySetterDescriptorImpl(propertyDescriptor, annotations, propertyDescriptor.mo152525i(), descriptorVisibility, z2, z3, z4, CallableMemberDescriptor.Kind.DECLARATION, null, sourceElement);
        propertySetterDescriptorImpl.m153112N0(PropertySetterDescriptorImpl.m153109L0(propertySetterDescriptorImpl, propertyDescriptor.getType(), annotations2));
        return propertySetterDescriptorImpl;
    }

    /* JADX INFO: renamed from: n */
    public static PropertySetterDescriptorImpl m156335n(PropertyDescriptor propertyDescriptor, Annotations annotations, Annotations annotations2, boolean z2, boolean z3, boolean z4, SourceElement sourceElement) {
        if (propertyDescriptor == null) {
            m156322a(3);
        }
        if (annotations == null) {
            m156322a(4);
        }
        if (annotations2 == null) {
            m156322a(5);
        }
        if (sourceElement == null) {
            m156322a(6);
        }
        return m156334m(propertyDescriptor, annotations, annotations2, z2, z3, z4, propertyDescriptor.getVisibility(), sourceElement);
    }

    /* JADX INFO: renamed from: o */
    private static boolean m156336o(FunctionDescriptor functionDescriptor) {
        if (functionDescriptor == null) {
            m156322a(29);
        }
        return functionDescriptor.getKind() == CallableMemberDescriptor.Kind.SYNTHESIZED && DescriptorUtils.m156340A(functionDescriptor.mo152520b());
    }

    /* JADX INFO: renamed from: p */
    public static boolean m156337p(FunctionDescriptor functionDescriptor) {
        if (functionDescriptor == null) {
            m156322a(28);
        }
        return functionDescriptor.getName().equals(StandardNames.f176477f) && m156336o(functionDescriptor);
    }

    /* JADX INFO: renamed from: q */
    public static boolean m156338q(FunctionDescriptor functionDescriptor) {
        if (functionDescriptor == null) {
            m156322a(27);
        }
        return functionDescriptor.getName().equals(StandardNames.f176475d) && m156336o(functionDescriptor);
    }
}
