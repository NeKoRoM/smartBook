package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

/* JADX INFO: loaded from: classes6.dex */
public class ClassConstructorDescriptorImpl extends FunctionDescriptorImpl implements ClassConstructorDescriptor {

    /* JADX INFO: renamed from: G */
    protected final boolean f176956G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected ClassConstructorDescriptorImpl(ClassDescriptor classDescriptor, ConstructorDescriptor constructorDescriptor, Annotations annotations, boolean z2, CallableMemberDescriptor.Kind kind, SourceElement sourceElement) {
        super(classDescriptor, constructorDescriptor, annotations, SpecialNames.f178779j, kind, sourceElement);
        if (classDescriptor == null) {
            m152911S(0);
        }
        if (annotations == null) {
            m152911S(1);
        }
        if (kind == null) {
            m152911S(2);
        }
        if (sourceElement == null) {
            m152911S(3);
        }
        this.f176956G = z2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001a  */
    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    /* JADX INFO: renamed from: S */
    private static /* synthetic */ void m152911S(int i3) {
        String str;
        int i4;
        if (i3 != 21 && i3 != 27) {
            switch (i3) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i3 != 21 && i3 != 27) {
            switch (i3) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    i4 = 2;
                    break;
                default:
                    i4 = 3;
                    break;
            }
        } else {
            i4 = 2;
        }
        Object[] objArr = new Object[i4];
        switch (i3) {
            case 1:
            case 5:
            case 8:
            case 25:
                objArr[0] = "annotations";
                break;
            case 2:
            case 24:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 9:
            case 26:
                objArr[0] = "source";
                break;
            case 4:
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 13:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 11:
            case 14:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "typeParameterDescriptors";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                break;
            case 20:
                objArr[0] = "originalSubstitutor";
                break;
            case 22:
                objArr[0] = "overriddenDescriptors";
                break;
            case 23:
                objArr[0] = "newOwner";
                break;
        }
        if (i3 == 21) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i3 != 27) {
            switch (i3) {
                case 15:
                case 16:
                    objArr[1] = "calculateContextReceiverParameters";
                    break;
                case 17:
                    objArr[1] = "getContainingDeclaration";
                    break;
                case 18:
                    objArr[1] = "getConstructedClass";
                    break;
                case 19:
                    objArr[1] = "getOriginal";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i3) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "create";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSynthesized";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                objArr[2] = MobileAdsBridgeBase.initializeMethodName;
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                break;
            case 20:
                objArr[2] = "substitute";
                break;
            case 22:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 23:
            case 24:
            case 25:
            case 26:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 21 && i3 != 27) {
            switch (i3) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: g1 */
    private List m152912g1() {
        ClassDescriptor classDescriptorMo152520b = mo152520b();
        if (classDescriptorMo152520b.mo152684i0().isEmpty()) {
            List listEmptyList = Collections.emptyList();
            if (listEmptyList == null) {
                m152911S(16);
            }
            return listEmptyList;
        }
        List listMo152684i0 = classDescriptorMo152520b.mo152684i0();
        if (listMo152684i0 == null) {
            m152911S(15);
        }
        return listMo152684i0;
    }

    /* JADX INFO: renamed from: j1 */
    public static ClassConstructorDescriptorImpl m152913j1(ClassDescriptor classDescriptor, Annotations annotations, boolean z2, SourceElement sourceElement) {
        if (classDescriptor == null) {
            m152911S(4);
        }
        if (annotations == null) {
            m152911S(5);
        }
        if (sourceElement == null) {
            m152911S(6);
        }
        return new ClassConstructorDescriptorImpl(classDescriptor, null, annotations, z2, CallableMemberDescriptor.Kind.DECLARATION, sourceElement);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor
    /* JADX INFO: renamed from: I */
    public ClassDescriptor mo152690I() {
        ClassDescriptor classDescriptorMo152520b = mo152520b();
        if (classDescriptorMo152520b == null) {
            m152911S(18);
        }
        return classDescriptorMo152520b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    /* JADX INFO: renamed from: Q */
    public void mo152671Q(Collection collection) {
        if (collection == null) {
            m152911S(22);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: V */
    public Object mo152675V(DeclarationDescriptorVisitor declarationDescriptorVisitor, Object obj) {
        return declarationDescriptorVisitor.mo152154f(this, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl
    /* JADX INFO: renamed from: a */
    public ClassConstructorDescriptor mo152665a() {
        ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor) super.mo152665a();
        if (classConstructorDescriptor == null) {
            m152911S(19);
        }
        return classConstructorDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    /* JADX INFO: renamed from: c */
    public ClassConstructorDescriptor mo152680c(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m152911S(20);
        }
        return (ClassConstructorDescriptor) super.mo152680c(typeSubstitutor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* JADX INFO: renamed from: e */
    public Collection mo152667e() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            m152911S(21);
        }
        return setEmptySet;
    }

    /* JADX INFO: renamed from: h1 */
    public ReceiverParameterDescriptor m152915h1() {
        ClassDescriptor classDescriptorMo152520b = mo152520b();
        if (!classDescriptorMo152520b.mo152536w()) {
            return null;
        }
        DeclarationDescriptor declarationDescriptorMo152520b = classDescriptorMo152520b.mo152520b();
        if (declarationDescriptorMo152520b instanceof ClassDescriptor) {
            return ((ClassDescriptor) declarationDescriptorMo152520b).mo152683U();
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    /* JADX INFO: renamed from: i1, reason: merged with bridge method [inline-methods] */
    public ClassConstructorDescriptor mo152672d0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility descriptorVisibility, CallableMemberDescriptor.Kind kind, boolean z2) {
        ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor) super.mo152672d0(declarationDescriptor, modality, descriptorVisibility, kind, z2);
        if (classConstructorDescriptor == null) {
            m152911S(27);
        }
        return classConstructorDescriptor;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl
    /* JADX INFO: renamed from: k1, reason: merged with bridge method [inline-methods] */
    public ClassConstructorDescriptorImpl mo152557H0(DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.Kind kind, Name name, Annotations annotations, SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m152911S(23);
        }
        if (kind == null) {
            m152911S(24);
        }
        if (annotations == null) {
            m152911S(25);
        }
        if (sourceElement == null) {
            m152911S(26);
        }
        CallableMemberDescriptor.Kind kind2 = CallableMemberDescriptor.Kind.DECLARATION;
        if (kind == kind2 || kind == CallableMemberDescriptor.Kind.SYNTHESIZED) {
            return new ClassConstructorDescriptorImpl((ClassDescriptor) declarationDescriptor, this, annotations, this.f176956G, kind2, sourceElement);
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + declarationDescriptor + "\nkind: " + kind);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor
    /* JADX INFO: renamed from: l0 */
    public boolean mo152691l0() {
        return this.f176956G;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor mo152520b() {
        ClassDescriptor classDescriptor = (ClassDescriptor) super.mo152520b();
        if (classDescriptor == null) {
            m152911S(17);
        }
        return classDescriptor;
    }

    /* JADX INFO: renamed from: m1 */
    public ClassConstructorDescriptorImpl m152919m1(List list, DescriptorVisibility descriptorVisibility) {
        if (list == null) {
            m152911S(13);
        }
        if (descriptorVisibility == null) {
            m152911S(14);
        }
        m152920n1(list, descriptorVisibility, mo152520b().mo152533s());
        return this;
    }

    /* JADX INFO: renamed from: n1 */
    public ClassConstructorDescriptorImpl m152920n1(List list, DescriptorVisibility descriptorVisibility, List list2) {
        if (list == null) {
            m152911S(10);
        }
        if (descriptorVisibility == null) {
            m152911S(11);
        }
        if (list2 == null) {
            m152911S(12);
        }
        super.mo152964N0(null, m152915h1(), m152912g1(), list2, list, null, Modality.FINAL, descriptorVisibility);
        return this;
    }
}
