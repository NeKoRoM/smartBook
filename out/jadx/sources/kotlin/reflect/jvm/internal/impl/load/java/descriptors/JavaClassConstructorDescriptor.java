package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes5.dex */
public class JavaClassConstructorDescriptor extends ClassConstructorDescriptorImpl implements JavaCallableMemberDescriptor {

    /* JADX INFO: renamed from: H */
    private Boolean f177484H;

    /* JADX INFO: renamed from: I */
    private Boolean f177485I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected JavaClassConstructorDescriptor(ClassDescriptor classDescriptor, JavaClassConstructorDescriptor javaClassConstructorDescriptor, Annotations annotations, boolean z2, CallableMemberDescriptor.Kind kind, SourceElement sourceElement) {
        super(classDescriptor, javaClassConstructorDescriptor, annotations, z2, kind, sourceElement);
        if (classDescriptor == null) {
            m153559S(0);
        }
        if (annotations == null) {
            m153559S(1);
        }
        if (kind == null) {
            m153559S(2);
        }
        if (sourceElement == null) {
            m153559S(3);
        }
        this.f177484H = null;
        this.f177485I = null;
    }

    /* JADX INFO: renamed from: S */
    private static /* synthetic */ void m153559S(int i3) {
        String str = (i3 == 11 || i3 == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 11 || i3 == 18) ? 2 : 3];
        switch (i3) {
            case 1:
            case 5:
            case 9:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 10:
                objArr[0] = "source";
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 7:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i3 == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i3 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i3) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "createJavaConstructor";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 11 && i3 != 18) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: p1 */
    public static JavaClassConstructorDescriptor m153560p1(ClassDescriptor classDescriptor, Annotations annotations, boolean z2, SourceElement sourceElement) {
        if (classDescriptor == null) {
            m153559S(4);
        }
        if (annotations == null) {
            m153559S(5);
        }
        if (sourceElement == null) {
            m153559S(6);
        }
        return new JavaClassConstructorDescriptor(classDescriptor, null, annotations, z2, CallableMemberDescriptor.Kind.DECLARATION, sourceElement);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl
    /* JADX INFO: renamed from: M0 */
    public boolean mo152963M0() {
        return this.f177484H.booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl
    /* JADX INFO: renamed from: U0 */
    public void mo152970U0(boolean z2) {
        this.f177484H = Boolean.valueOf(z2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl
    /* JADX INFO: renamed from: V0 */
    public void mo152971V0(boolean z2) {
        this.f177485I = Boolean.valueOf(z2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* JADX INFO: renamed from: n0 */
    public boolean mo152670n0() {
        return this.f177485I.booleanValue();
    }

    /* JADX INFO: renamed from: o1 */
    protected JavaClassConstructorDescriptor m153561o1(ClassDescriptor classDescriptor, JavaClassConstructorDescriptor javaClassConstructorDescriptor, CallableMemberDescriptor.Kind kind, SourceElement sourceElement, Annotations annotations) {
        if (classDescriptor == null) {
            m153559S(12);
        }
        if (kind == null) {
            m153559S(13);
        }
        if (sourceElement == null) {
            m153559S(14);
        }
        if (annotations == null) {
            m153559S(15);
        }
        return new JavaClassConstructorDescriptor(classDescriptor, javaClassConstructorDescriptor, annotations, this.f176956G, kind, sourceElement);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl
    /* JADX INFO: renamed from: q1, reason: merged with bridge method [inline-methods] */
    public JavaClassConstructorDescriptor mo152557H0(DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.Kind kind, Name name, Annotations annotations, SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m153559S(7);
        }
        if (kind == null) {
            m153559S(8);
        }
        if (annotations == null) {
            m153559S(9);
        }
        if (sourceElement == null) {
            m153559S(10);
        }
        if (kind == CallableMemberDescriptor.Kind.DECLARATION || kind == CallableMemberDescriptor.Kind.SYNTHESIZED) {
            JavaClassConstructorDescriptor javaClassConstructorDescriptorM153561o1 = m153561o1((ClassDescriptor) declarationDescriptor, (JavaClassConstructorDescriptor) functionDescriptor, kind, sourceElement, annotations);
            javaClassConstructorDescriptorM153561o1.mo152970U0(mo152963M0());
            javaClassConstructorDescriptorM153561o1.mo152971V0(mo152670n0());
            return javaClassConstructorDescriptorM153561o1;
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + declarationDescriptor + "\nkind: " + kind);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor
    /* JADX INFO: renamed from: r1, reason: merged with bridge method [inline-methods] */
    public JavaClassConstructorDescriptor mo153558j0(KotlinType kotlinType, List list, KotlinType kotlinType2, Pair pair) {
        if (list == null) {
            m153559S(16);
        }
        if (kotlinType2 == null) {
            m153559S(17);
        }
        JavaClassConstructorDescriptor javaClassConstructorDescriptorMo152557H0 = mo152557H0(mo152520b(), null, getKind(), null, getAnnotations(), mo152521f());
        javaClassConstructorDescriptorMo152557H0.mo152964N0(kotlinType == null ? null : DescriptorFactory.m156330i(javaClassConstructorDescriptorMo152557H0, kotlinType, Annotations.f176841A8.m152862b()), mo152666b0(), CollectionsKt.m151042n(), getTypeParameters(), UtilKt.m153573a(list, mo152669h(), javaClassConstructorDescriptorMo152557H0), kotlinType2, mo152525i(), getVisibility());
        if (pair != null) {
            javaClassConstructorDescriptorMo152557H0.m152966Q0((CallableDescriptor.UserDataKey) pair.m150681e(), pair.m150682f());
        }
        return javaClassConstructorDescriptorMo152557H0;
    }
}
