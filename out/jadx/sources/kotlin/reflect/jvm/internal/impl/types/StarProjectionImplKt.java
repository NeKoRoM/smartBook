package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class StarProjectionImplKt {
    /* JADX INFO: renamed from: a */
    private static final KotlinType m157268a(final List list, List list2, KotlinBuiltIns kotlinBuiltIns) {
        KotlinType kotlinTypeM157380p = TypeSubstitutor.m157368g(new TypeConstructorSubstitution() { // from class: kotlin.reflect.jvm.internal.impl.types.StarProjectionImplKt$buildStarProjectionTypeByTypeParameters$1
            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution
            /* JADX INFO: renamed from: k */
            public TypeProjection mo157270k(TypeConstructor key) {
                Intrinsics.m151744j(key, "key");
                if (!list.contains(key)) {
                    return null;
                }
                ClassifierDescriptor classifierDescriptorMo152538d = key.mo152538d();
                Intrinsics.m151742h(classifierDescriptorMo152538d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
                return TypeUtils.m157404s((TypeParameterDescriptor) classifierDescriptorMo152538d);
            }
        }).m157380p((KotlinType) CollectionsKt.m151148u0(list2), Variance.OUT_VARIANCE);
        if (kotlinTypeM157380p == null) {
            kotlinTypeM157380p = kotlinBuiltIns.m152457y();
        }
        Intrinsics.m151743i(kotlinTypeM157380p, "typeParameters: List<Typ… ?: builtIns.defaultBound");
        return kotlinTypeM157380p;
    }

    /* JADX INFO: renamed from: b */
    public static final KotlinType m157269b(TypeParameterDescriptor typeParameterDescriptor) {
        Intrinsics.m151744j(typeParameterDescriptor, "<this>");
        DeclarationDescriptor declarationDescriptorMo152520b = typeParameterDescriptor.mo152520b();
        Intrinsics.m151743i(declarationDescriptorMo152520b, "this.containingDeclaration");
        if (declarationDescriptorMo152520b instanceof ClassifierDescriptorWithTypeParameters) {
            List parameters = ((ClassifierDescriptorWithTypeParameters) declarationDescriptorMo152520b).mo152527m().getParameters();
            Intrinsics.m151743i(parameters, "descriptor.typeConstructor.parameters");
            List list = parameters;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TypeConstructor typeConstructorMo152527m = ((TypeParameterDescriptor) it.next()).mo152527m();
                Intrinsics.m151743i(typeConstructorMo152527m, "it.typeConstructor");
                arrayList.add(typeConstructorMo152527m);
            }
            List upperBounds = typeParameterDescriptor.getUpperBounds();
            Intrinsics.m151743i(upperBounds, "upperBounds");
            return m157268a(arrayList, upperBounds, DescriptorUtilsKt.m156621j(typeParameterDescriptor));
        }
        if (!(declarationDescriptorMo152520b instanceof FunctionDescriptor)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
        List typeParameters = ((FunctionDescriptor) declarationDescriptorMo152520b).getTypeParameters();
        Intrinsics.m151743i(typeParameters, "descriptor.typeParameters");
        List list2 = typeParameters;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            TypeConstructor typeConstructorMo152527m2 = ((TypeParameterDescriptor) it2.next()).mo152527m();
            Intrinsics.m151743i(typeConstructorMo152527m2, "it.typeConstructor");
            arrayList2.add(typeConstructorMo152527m2);
        }
        List upperBounds2 = typeParameterDescriptor.getUpperBounds();
        Intrinsics.m151743i(upperBounds2, "upperBounds");
        return m157268a(arrayList2, upperBounds2, DescriptorUtilsKt.m156621j(typeParameterDescriptor));
    }
}
