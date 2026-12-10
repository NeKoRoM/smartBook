package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class TypeParameterUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final PossiblyInnerType m152825a(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
        return m152826b(kotlinType, classifierDescriptorMo152538d instanceof ClassifierDescriptorWithTypeParameters ? (ClassifierDescriptorWithTypeParameters) classifierDescriptorMo152538d : null, 0);
    }

    /* JADX INFO: renamed from: b */
    private static final PossiblyInnerType m152826b(KotlinType kotlinType, ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters, int i3) {
        if (classifierDescriptorWithTypeParameters == null || ErrorUtils.m157578m(classifierDescriptorWithTypeParameters)) {
            return null;
        }
        int size = classifierDescriptorWithTypeParameters.mo152533s().size() + i3;
        if (classifierDescriptorWithTypeParameters.mo152536w()) {
            List listSubList = kotlinType.mo156537H0().subList(i3, size);
            DeclarationDescriptor declarationDescriptorMo152520b = classifierDescriptorWithTypeParameters.mo152520b();
            return new PossiblyInnerType(classifierDescriptorWithTypeParameters, listSubList, m152826b(kotlinType, declarationDescriptorMo152520b instanceof ClassifierDescriptorWithTypeParameters ? (ClassifierDescriptorWithTypeParameters) declarationDescriptorMo152520b : null, size));
        }
        if (size != kotlinType.mo156537H0().size()) {
            DescriptorUtils.m156344E(classifierDescriptorWithTypeParameters);
        }
        return new PossiblyInnerType(classifierDescriptorWithTypeParameters, kotlinType.mo156537H0().subList(i3, kotlinType.mo156537H0().size()), null);
    }

    /* JADX INFO: renamed from: c */
    private static final CapturedTypeParameterDescriptor m152827c(TypeParameterDescriptor typeParameterDescriptor, DeclarationDescriptor declarationDescriptor, int i3) {
        return new CapturedTypeParameterDescriptor(typeParameterDescriptor, declarationDescriptor, i3);
    }

    /* JADX INFO: renamed from: d */
    public static final List m152828d(ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters) {
        List listN;
        Object next;
        TypeConstructor typeConstructorMo152527m;
        Intrinsics.m151744j(classifierDescriptorWithTypeParameters, "<this>");
        List declaredTypeParameters = classifierDescriptorWithTypeParameters.mo152533s();
        Intrinsics.m151743i(declaredTypeParameters, "declaredTypeParameters");
        if (!classifierDescriptorWithTypeParameters.mo152536w() && !(classifierDescriptorWithTypeParameters.mo152520b() instanceof CallableDescriptor)) {
            return declaredTypeParameters;
        }
        List listO = SequencesKt.m157807O(SequencesKt.m157820w(SequencesKt.m157815r(SequencesKt.m157805M(DescriptorUtilsKt.m156628q(classifierDescriptorWithTypeParameters), new Function1<DeclarationDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt$computeConstructorTypeParameters$parametersFromContainingFunctions$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(DeclarationDescriptor it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof CallableDescriptor);
            }
        }), new Function1<DeclarationDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt$computeConstructorTypeParameters$parametersFromContainingFunctions$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(DeclarationDescriptor it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(!(it instanceof ConstructorDescriptor));
            }
        }), new Function1<DeclarationDescriptor, Sequence<? extends TypeParameterDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt$computeConstructorTypeParameters$parametersFromContainingFunctions$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Sequence invoke(DeclarationDescriptor it) {
                Intrinsics.m151744j(it, "it");
                List typeParameters = ((CallableDescriptor) it).getTypeParameters();
                Intrinsics.m151743i(typeParameters, "it as CallableDescriptor).typeParameters");
                return CollectionsKt.m151120g0(typeParameters);
            }
        }));
        Iterator f180295a = DescriptorUtilsKt.m156628q(classifierDescriptorWithTypeParameters).getF180295a();
        do {
            listN = null;
            if (!f180295a.hasNext()) {
                next = null;
                break;
            }
            next = f180295a.next();
        } while (!(next instanceof ClassDescriptor));
        ClassDescriptor classDescriptor = (ClassDescriptor) next;
        if (classDescriptor != null && (typeConstructorMo152527m = classDescriptor.mo152527m()) != null) {
            listN = typeConstructorMo152527m.getParameters();
        }
        if (listN == null) {
            listN = CollectionsKt.m151042n();
        }
        if (listO.isEmpty() && listN.isEmpty()) {
            List declaredTypeParameters2 = classifierDescriptorWithTypeParameters.mo152533s();
            Intrinsics.m151743i(declaredTypeParameters2, "declaredTypeParameters");
            return declaredTypeParameters2;
        }
        List<TypeParameterDescriptor> listT0 = CollectionsKt.m151106T0(listO, listN);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listT0, 10));
        for (TypeParameterDescriptor it : listT0) {
            Intrinsics.m151743i(it, "it");
            arrayList.add(m152827c(it, classifierDescriptorWithTypeParameters, declaredTypeParameters.size()));
        }
        return CollectionsKt.m151106T0(declaredTypeParameters, arrayList);
    }
}
