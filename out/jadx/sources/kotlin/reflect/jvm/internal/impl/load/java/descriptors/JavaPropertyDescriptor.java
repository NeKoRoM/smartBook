package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstUtil;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeEnhancementKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes13.dex */
public class JavaPropertyDescriptor extends PropertyDescriptorImpl implements JavaCallableMemberDescriptor {

    /* JADX INFO: renamed from: E */
    private final boolean f177500E;

    /* JADX INFO: renamed from: F */
    private final Pair f177501F;

    /* JADX INFO: renamed from: G */
    private KotlinType f177502G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected JavaPropertyDescriptor(DeclarationDescriptor declarationDescriptor, Annotations annotations, Modality modality, DescriptorVisibility descriptorVisibility, boolean z2, Name name, SourceElement sourceElement, PropertyDescriptor propertyDescriptor, CallableMemberDescriptor.Kind kind, boolean z3, Pair pair) {
        super(declarationDescriptor, propertyDescriptor, annotations, modality, descriptorVisibility, z2, name, kind, sourceElement, false, false, false, false, false, false);
        if (declarationDescriptor == null) {
            m153571S(0);
        }
        if (annotations == null) {
            m153571S(1);
        }
        if (modality == null) {
            m153571S(2);
        }
        if (descriptorVisibility == null) {
            m153571S(3);
        }
        if (name == null) {
            m153571S(4);
        }
        if (sourceElement == null) {
            m153571S(5);
        }
        if (kind == null) {
            m153571S(6);
        }
        this.f177502G = null;
        this.f177500E = z3;
        this.f177501F = pair;
    }

    /* JADX INFO: renamed from: S */
    private static /* synthetic */ void m153571S(int i3) {
        String str = i3 != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i3 != 21 ? 3 : 2];
        switch (i3) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 18:
                objArr[0] = "source";
                break;
            case 6:
            case 16:
                objArr[0] = "kind";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i3 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i3) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 == 21) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX INFO: renamed from: c1 */
    public static JavaPropertyDescriptor m153572c1(DeclarationDescriptor declarationDescriptor, Annotations annotations, Modality modality, DescriptorVisibility descriptorVisibility, boolean z2, Name name, SourceElement sourceElement, boolean z3) {
        if (declarationDescriptor == null) {
            m153571S(7);
        }
        if (annotations == null) {
            m153571S(8);
        }
        if (modality == null) {
            m153571S(9);
        }
        if (descriptorVisibility == null) {
            m153571S(10);
        }
        if (name == null) {
            m153571S(11);
        }
        if (sourceElement == null) {
            m153571S(12);
        }
        return new JavaPropertyDescriptor(declarationDescriptor, annotations, modality, descriptorVisibility, z2, name, sourceElement, null, CallableMemberDescriptor.Kind.DECLARATION, z3, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* JADX INFO: renamed from: M */
    public Object mo152664M(CallableDescriptor.UserDataKey userDataKey) {
        Pair pair = this.f177501F;
        if (pair == null || !((CallableDescriptor.UserDataKey) pair.m150681e()).equals(userDataKey)) {
            return null;
        }
        return this.f177501F.m150682f();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl
    /* JADX INFO: renamed from: M0 */
    protected PropertyDescriptorImpl mo153072M0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility descriptorVisibility, PropertyDescriptor propertyDescriptor, CallableMemberDescriptor.Kind kind, Name name, SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m153571S(13);
        }
        if (modality == null) {
            m153571S(14);
        }
        if (descriptorVisibility == null) {
            m153571S(15);
        }
        if (kind == null) {
            m153571S(16);
        }
        if (name == null) {
            m153571S(17);
        }
        if (sourceElement == null) {
            m153571S(18);
        }
        return new JavaPropertyDescriptor(declarationDescriptor, getAnnotations(), modality, descriptorVisibility, mo152838B(), name, sourceElement, propertyDescriptor, kind, this.f177500E, this.f177501F);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl
    /* JADX INFO: renamed from: W0 */
    public void mo153079W0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m153571S(22);
        }
        this.f177502G = kotlinType;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor
    public boolean isConst() {
        KotlinType type = getType();
        return this.f177500E && ConstUtil.m152688a(type) && (!TypeEnhancementKt.m154038i(type) || KotlinBuiltIns.m152413v0(type));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor
    /* JADX INFO: renamed from: j0 */
    public JavaCallableMemberDescriptor mo153558j0(KotlinType kotlinType, List list, KotlinType kotlinType2, Pair pair) {
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl;
        PropertySetterDescriptorImpl propertySetterDescriptorImpl;
        if (list == null) {
            m153571S(19);
        }
        if (kotlinType2 == null) {
            m153571S(20);
        }
        PropertyDescriptor propertyDescriptorMo152665a = mo152665a() == this ? null : mo152665a();
        JavaPropertyDescriptor javaPropertyDescriptor = new JavaPropertyDescriptor(mo152520b(), getAnnotations(), mo152525i(), getVisibility(), mo152838B(), getName(), mo152521f(), propertyDescriptorMo152665a, getKind(), this.f177500E, pair);
        PropertyGetterDescriptorImpl getter = getGetter();
        if (getter != null) {
            propertyGetterDescriptorImpl = propertyGetterDescriptorImpl;
            PropertyGetterDescriptorImpl propertyGetterDescriptorImpl2 = new PropertyGetterDescriptorImpl(javaPropertyDescriptor, getter.getAnnotations(), getter.mo152525i(), getter.getVisibility(), getter.mo152807X(), getter.isExternal(), getter.isInline(), getKind(), propertyDescriptorMo152665a == null ? null : propertyDescriptorMo152665a.getGetter(), getter.mo152521f());
            propertyGetterDescriptorImpl.m153060J0(getter.mo152742x0());
            propertyGetterDescriptorImpl.m153108M0(kotlinType2);
        } else {
            propertyGetterDescriptorImpl = null;
        }
        PropertySetterDescriptor setter = getSetter();
        if (setter != null) {
            PropertySetterDescriptorImpl propertySetterDescriptorImpl2 = new PropertySetterDescriptorImpl(javaPropertyDescriptor, setter.getAnnotations(), setter.mo152525i(), setter.getVisibility(), setter.mo152807X(), setter.isExternal(), setter.isInline(), getKind(), propertyDescriptorMo152665a == null ? null : propertyDescriptorMo152665a.getSetter(), setter.mo152521f());
            propertySetterDescriptorImpl2.m153060J0(propertySetterDescriptorImpl2.mo152742x0());
            propertySetterDescriptorImpl2.m153112N0((ValueParameterDescriptor) setter.mo152669h().get(0));
            propertySetterDescriptorImpl = propertySetterDescriptorImpl2;
        } else {
            propertySetterDescriptorImpl = null;
        }
        javaPropertyDescriptor.m153076S0(propertyGetterDescriptorImpl, propertySetterDescriptorImpl, mo152810N(), mo152809C());
        javaPropertyDescriptor.m153080X0(m153077T0());
        Function0 function0 = this.f177164j;
        if (function0 != null) {
            javaPropertyDescriptor.m153152H0(this.f177163i, function0);
        }
        javaPropertyDescriptor.mo152671Q(mo152667e());
        javaPropertyDescriptor.m153081Y0(kotlinType2, getTypeParameters(), mo152666b0(), kotlinType == null ? null : DescriptorFactory.m156330i(this, kotlinType, Annotations.f176841A8.m152862b()), CollectionsKt.m151042n());
        return javaPropertyDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* JADX INFO: renamed from: n0 */
    public boolean mo152670n0() {
        return false;
    }
}
