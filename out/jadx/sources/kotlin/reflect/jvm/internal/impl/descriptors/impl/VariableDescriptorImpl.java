package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

/* JADX INFO: loaded from: classes8.dex */
public abstract class VariableDescriptorImpl extends DeclarationDescriptorNonRootImpl implements VariableDescriptor {

    /* JADX INFO: renamed from: g */
    protected KotlinType f177161g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VariableDescriptorImpl(DeclarationDescriptor declarationDescriptor, Annotations annotations, Name name, KotlinType kotlinType, SourceElement sourceElement) {
        super(declarationDescriptor, annotations, name, sourceElement);
        if (declarationDescriptor == null) {
            m153149S(0);
        }
        if (annotations == null) {
            m153149S(1);
        }
        if (name == null) {
            m153149S(2);
        }
        if (sourceElement == null) {
            m153149S(3);
        }
        this.f177161g = kotlinType;
    }

    /* JADX INFO: renamed from: S */
    private static /* synthetic */ void m153149S(int i3) {
        String str;
        int i4;
        switch (i3) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i3) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                i4 = 2;
                break;
            default:
                i4 = 3;
                break;
        }
        Object[] objArr = new Object[i4];
        switch (i3) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i3) {
            case 4:
                objArr[1] = "getType";
                break;
            case 5:
                objArr[1] = "getOriginal";
                break;
            case 6:
                objArr[1] = "getValueParameters";
                break;
            case 7:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 10:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
        }
        switch (i3) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i3) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl
    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
    public VariableDescriptor mo152665a() {
        VariableDescriptor variableDescriptor = (VariableDescriptor) super.mo152665a();
        if (variableDescriptor == null) {
            m153149S(5);
        }
        return variableDescriptor;
    }

    /* JADX INFO: renamed from: G0 */
    public void m153150G0(KotlinType kotlinType) {
        this.f177161g = kotlinType;
    }

    /* JADX INFO: renamed from: b0 */
    public ReceiverParameterDescriptor mo152666b0() {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ DeclarationDescriptorNonRoot mo152680c(TypeSubstitutor typeSubstitutor) {
        return mo152680c(typeSubstitutor);
    }

    /* JADX INFO: renamed from: e */
    public Collection mo152667e() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            m153149S(7);
        }
        return setEmptySet;
    }

    /* JADX INFO: renamed from: e0 */
    public ReceiverParameterDescriptor mo152668e0() {
        return null;
    }

    public KotlinType getReturnType() {
        KotlinType type = getType();
        if (type == null) {
            m153149S(10);
        }
        return type;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ValueDescriptor
    public KotlinType getType() {
        KotlinType kotlinType = this.f177161g;
        if (kotlinType == null) {
            m153149S(4);
        }
        return kotlinType;
    }

    public List getTypeParameters() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m153149S(8);
        }
        return listEmptyList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* JADX INFO: renamed from: h */
    public List mo152669h() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m153149S(6);
        }
        return listEmptyList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* JADX INFO: renamed from: n0 */
    public boolean mo152670n0() {
        return false;
    }
}
