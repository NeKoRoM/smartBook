package kotlin.reflect.jvm.internal.impl.types;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes5.dex */
public class DescriptorSubstitutor {
    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m157182a(int i3) {
        String str = i3 != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i3 != 4 ? 3 : 2];
        switch (i3) {
            case 1:
            case 6:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case 7:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = "result";
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case 5:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i3 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i3 != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String str2 = String.format(str, objArr);
        if (i3 == 4) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static TypeSubstitutor m157183b(List list, TypeSubstitution typeSubstitution, DeclarationDescriptor declarationDescriptor, List list2) {
        if (list == null) {
            m157182a(0);
        }
        if (typeSubstitution == null) {
            m157182a(1);
        }
        if (declarationDescriptor == null) {
            m157182a(2);
        }
        if (list2 == null) {
            m157182a(3);
        }
        TypeSubstitutor typeSubstitutorM157184c = m157184c(list, typeSubstitution, declarationDescriptor, list2, null);
        if (typeSubstitutorM157184c != null) {
            return typeSubstitutorM157184c;
        }
        throw new AssertionError("Substitution failed");
    }

    /* JADX INFO: renamed from: c */
    public static TypeSubstitutor m157184c(List list, TypeSubstitution typeSubstitution, DeclarationDescriptor declarationDescriptor, List list2, boolean[] zArr) {
        if (list == null) {
            m157182a(5);
        }
        if (typeSubstitution == null) {
            m157182a(6);
        }
        if (declarationDescriptor == null) {
            m157182a(7);
        }
        if (list2 == null) {
            m157182a(8);
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Iterator it = list.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) it.next();
            TypeParameterDescriptorImpl typeParameterDescriptorImplM153136M0 = TypeParameterDescriptorImpl.m153136M0(declarationDescriptor, typeParameterDescriptor.getAnnotations(), typeParameterDescriptor.mo152679v(), typeParameterDescriptor.mo152677j(), typeParameterDescriptor.getName(), i3, SourceElement.f176800a, typeParameterDescriptor.mo152676c0());
            map.put(typeParameterDescriptor.mo152527m(), new TypeProjectionImpl(typeParameterDescriptorImplM153136M0.mo152678r()));
            map2.put(typeParameterDescriptor, typeParameterDescriptorImplM153136M0);
            list2.add(typeParameterDescriptorImplM153136M0);
            i3++;
        }
        TypeConstructorSubstitution typeConstructorSubstitutionM157333j = TypeConstructorSubstitution.m157333j(map);
        TypeSubstitutor typeSubstitutorM157369h = TypeSubstitutor.m157369h(typeSubstitution, typeConstructorSubstitutionM157333j);
        TypeSubstitutor typeSubstitutorM157369h2 = TypeSubstitutor.m157369h(typeSubstitution.m157354h(), typeConstructorSubstitutionM157333j);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            TypeParameterDescriptor typeParameterDescriptor2 = (TypeParameterDescriptor) it2.next();
            TypeParameterDescriptorImpl typeParameterDescriptorImpl = (TypeParameterDescriptorImpl) map2.get(typeParameterDescriptor2);
            for (KotlinType kotlinType : typeParameterDescriptor2.getUpperBounds()) {
                ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
                KotlinType kotlinTypeM157380p = (((classifierDescriptorMo152538d instanceof TypeParameterDescriptor) && TypeUtilsKt.m157610k((TypeParameterDescriptor) classifierDescriptorMo152538d)) ? typeSubstitutorM157369h : typeSubstitutorM157369h2).m157380p(kotlinType, Variance.OUT_VARIANCE);
                if (kotlinTypeM157380p == null) {
                    return null;
                }
                if (kotlinTypeM157380p != kotlinType && zArr != null) {
                    zArr[0] = true;
                }
                typeParameterDescriptorImpl.m153141I0(kotlinTypeM157380p);
            }
            typeParameterDescriptorImpl.m153143R0();
        }
        return typeSubstitutorM157369h;
    }
}
