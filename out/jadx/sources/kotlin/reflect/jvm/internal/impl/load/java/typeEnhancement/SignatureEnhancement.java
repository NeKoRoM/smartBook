package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.DeprecationCausedByFunctionNInfo;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.JavaDescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureBuildingUtilsKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.deprecation.DescriptorBasedDeprecationInfoKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class SignatureEnhancement {

    /* JADX INFO: renamed from: a */
    private final JavaTypeEnhancement f177808a;

    public SignatureEnhancement(JavaTypeEnhancement typeEnhancement) {
        Intrinsics.m151744j(typeEnhancement, "typeEnhancement");
        this.f177808a = typeEnhancement;
    }

    /* JADX INFO: renamed from: a */
    private final boolean m153999a(KotlinType kotlinType) {
        return TypeUtils.m157388c(kotlinType, new Function1<UnwrappedType, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$containsFunctionN$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(UnwrappedType unwrappedType) {
                ClassifierDescriptor classifierDescriptorMo152538d = unwrappedType.mo156539J0().mo152538d();
                if (classifierDescriptorMo152538d == null) {
                    return Boolean.FALSE;
                }
                Name name = classifierDescriptorMo152538d.getName();
                JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f176642a;
                return Boolean.valueOf(Intrinsics.m151739e(name, javaToKotlinClassMap.m152575h().m155636g()) && Intrinsics.m151739e(DescriptorUtilsKt.m156619h(classifierDescriptorMo152538d), javaToKotlinClassMap.m152575h()));
            }
        });
    }

    /* JADX INFO: renamed from: b */
    private final KotlinType m154000b(CallableMemberDescriptor callableMemberDescriptor, Annotated annotated, boolean z2, LazyJavaResolverContext lazyJavaResolverContext, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, TypeEnhancementInfo typeEnhancementInfo, boolean z3, Function1 function1) {
        SignatureParts signatureParts = new SignatureParts(annotated, z2, lazyJavaResolverContext, annotationQualifierApplicabilityType, false, 16, null);
        KotlinType kotlinType = (KotlinType) function1.invoke(callableMemberDescriptor);
        Collection overriddenDescriptors = callableMemberDescriptor.mo152667e();
        Intrinsics.m151743i(overriddenDescriptors, "overriddenDescriptors");
        Collection<CallableMemberDescriptor> collection = overriddenDescriptors;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(collection, 10));
        for (CallableMemberDescriptor it : collection) {
            Intrinsics.m151743i(it, "it");
            arrayList.add((KotlinType) function1.invoke(it));
        }
        return m154001c(signatureParts, kotlinType, arrayList, typeEnhancementInfo, z3);
    }

    /* JADX INFO: renamed from: c */
    private final KotlinType m154001c(SignatureParts signatureParts, KotlinType kotlinType, List list, TypeEnhancementInfo typeEnhancementInfo, boolean z2) {
        return this.f177808a.m153937a(kotlinType, signatureParts.m153907b(kotlinType, list, typeEnhancementInfo, z2), signatureParts.mo153919u());
    }

    /* JADX INFO: renamed from: d */
    static /* synthetic */ KotlinType m154002d(SignatureEnhancement signatureEnhancement, CallableMemberDescriptor callableMemberDescriptor, Annotated annotated, boolean z2, LazyJavaResolverContext lazyJavaResolverContext, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, TypeEnhancementInfo typeEnhancementInfo, boolean z3, Function1 function1, int i3, Object obj) {
        return signatureEnhancement.m154000b(callableMemberDescriptor, annotated, z2, lazyJavaResolverContext, annotationQualifierApplicabilityType, typeEnhancementInfo, (i3 & 32) != 0 ? false : z3, function1);
    }

    /* JADX INFO: renamed from: e */
    static /* synthetic */ KotlinType m154003e(SignatureEnhancement signatureEnhancement, SignatureParts signatureParts, KotlinType kotlinType, List list, TypeEnhancementInfo typeEnhancementInfo, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            typeEnhancementInfo = null;
        }
        return signatureEnhancement.m154001c(signatureParts, kotlinType, list, typeEnhancementInfo, (i3 & 8) != 0 ? false : z2);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d8  */
    /* JADX INFO: renamed from: f */
    private final CallableMemberDescriptor m154004f(CallableMemberDescriptor callableMemberDescriptor, LazyJavaResolverContext lazyJavaResolverContext) {
        CallableMemberDescriptor callableMemberDescriptor2;
        KotlinType kotlinTypeM154005j;
        PredefinedFunctionEnhancementInfo predefinedFunctionEnhancementInfo;
        boolean z2;
        KotlinType type;
        boolean z3;
        KotlinType type2;
        List listM153997a;
        JavaPropertyDescriptor javaPropertyDescriptor;
        PropertyGetterDescriptorImpl propertyGetterDescriptorImplM153074O0;
        if (!(callableMemberDescriptor instanceof JavaCallableMemberDescriptor)) {
            return callableMemberDescriptor;
        }
        JavaCallableMemberDescriptor javaCallableMemberDescriptor = (JavaCallableMemberDescriptor) callableMemberDescriptor;
        boolean z4 = true;
        if (javaCallableMemberDescriptor.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE && javaCallableMemberDescriptor.mo152665a().mo152667e().size() == 1) {
            return callableMemberDescriptor;
        }
        LazyJavaResolverContext lazyJavaResolverContextM153582h = ContextKt.m153582h(lazyJavaResolverContext, m154006k(callableMemberDescriptor, lazyJavaResolverContext));
        if (!(callableMemberDescriptor instanceof JavaPropertyDescriptor) || (propertyGetterDescriptorImplM153074O0 = (javaPropertyDescriptor = (JavaPropertyDescriptor) callableMemberDescriptor).getGetter()) == null || propertyGetterDescriptorImplM153074O0.mo152807X()) {
            callableMemberDescriptor2 = callableMemberDescriptor;
        } else {
            PropertyGetterDescriptorImpl propertyGetterDescriptorImplM153074O1 = javaPropertyDescriptor.getGetter();
            Intrinsics.m151741g(propertyGetterDescriptorImplM153074O1);
            callableMemberDescriptor2 = propertyGetterDescriptorImplM153074O1;
        }
        TypeEnhancementInfo typeEnhancementInfo = null;
        if (javaCallableMemberDescriptor.mo152668e0() != null) {
            FunctionDescriptor functionDescriptor = callableMemberDescriptor2 instanceof FunctionDescriptor ? (FunctionDescriptor) callableMemberDescriptor2 : null;
            kotlinTypeM154005j = m154005j(callableMemberDescriptor, functionDescriptor != null ? (ValueParameterDescriptor) functionDescriptor.mo152664M(JavaMethodDescriptor.f177489I) : null, lazyJavaResolverContextM153582h, null, false, new Function1<CallableMemberDescriptor, KotlinType>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$enhanceSignature$receiverTypeEnhancement$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final KotlinType invoke(CallableMemberDescriptor it) {
                    Intrinsics.m151744j(it, "it");
                    ReceiverParameterDescriptor receiverParameterDescriptorMo152668e0 = it.mo152668e0();
                    Intrinsics.m151741g(receiverParameterDescriptorMo152668e0);
                    KotlinType type3 = receiverParameterDescriptorMo152668e0.getType();
                    Intrinsics.m151743i(type3, "it.extensionReceiverParameter!!.type");
                    return type3;
                }
            });
        } else {
            kotlinTypeM154005j = null;
        }
        JavaMethodDescriptor javaMethodDescriptor = callableMemberDescriptor instanceof JavaMethodDescriptor ? (JavaMethodDescriptor) callableMemberDescriptor : null;
        if (javaMethodDescriptor != null) {
            SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f177932a;
            DeclarationDescriptor declarationDescriptorMo152520b = javaMethodDescriptor.mo152520b();
            Intrinsics.m151742h(declarationDescriptorMo152520b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            String strM154197a = MethodSignatureBuildingUtilsKt.m154197a(signatureBuildingComponents, (ClassDescriptor) declarationDescriptorMo152520b, MethodSignatureMappingKt.m154200c(javaMethodDescriptor, false, false, 3, null));
            if (strM154197a != null) {
                predefinedFunctionEnhancementInfo = (PredefinedFunctionEnhancementInfo) PredefinedEnhancementInfoKt.m153968d().get(strM154197a);
            } else {
                predefinedFunctionEnhancementInfo = null;
            }
        } else {
            predefinedFunctionEnhancementInfo = null;
        }
        if (predefinedFunctionEnhancementInfo != null) {
            predefinedFunctionEnhancementInfo.m153997a().size();
            javaCallableMemberDescriptor.mo152669h().size();
        }
        boolean z5 = (UtilsKt.m153513c(lazyJavaResolverContext.m153622a().m153594i()) || lazyJavaResolverContextM153582h.m153622a().m153602q().mo153611b()) && UtilsKt.m153512b(callableMemberDescriptor);
        List listMo152669h = callableMemberDescriptor2.mo152669h();
        Intrinsics.m151743i(listMo152669h, "annotationOwnerForMember.valueParameters");
        List<ValueParameterDescriptor> list = listMo152669h;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        for (final ValueParameterDescriptor valueParameterDescriptor : list) {
            TypeEnhancementInfo typeEnhancementInfo2 = (predefinedFunctionEnhancementInfo == null || (listM153997a = predefinedFunctionEnhancementInfo.m153997a()) == null) ? typeEnhancementInfo : (TypeEnhancementInfo) CollectionsKt.m151154x0(listM153997a, valueParameterDescriptor.getIndex());
            ArrayList arrayList2 = arrayList;
            arrayList2.add(m154005j(callableMemberDescriptor, valueParameterDescriptor, lazyJavaResolverContextM153582h, typeEnhancementInfo2, z5, new Function1<CallableMemberDescriptor, KotlinType>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$enhanceSignature$valueParameterEnhancements$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final KotlinType invoke(CallableMemberDescriptor it) {
                    Intrinsics.m151744j(it, "it");
                    KotlinType type3 = ((ValueParameterDescriptor) it.mo152669h().get(valueParameterDescriptor.getIndex())).getType();
                    Intrinsics.m151743i(type3, "it.valueParameters[p.index].type");
                    return type3;
                }
            }));
            arrayList = arrayList2;
            typeEnhancementInfo = null;
        }
        ArrayList arrayList3 = arrayList;
        PropertyDescriptor propertyDescriptor = callableMemberDescriptor instanceof PropertyDescriptor ? (PropertyDescriptor) callableMemberDescriptor : null;
        KotlinType kotlinTypeM154002d = m154002d(this, callableMemberDescriptor, callableMemberDescriptor2, true, lazyJavaResolverContextM153582h, (propertyDescriptor == null || !JavaDescriptorUtilKt.m153647a(propertyDescriptor)) ? AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE : AnnotationQualifierApplicabilityType.FIELD, predefinedFunctionEnhancementInfo != null ? predefinedFunctionEnhancementInfo.m153998b() : null, false, new Function1<CallableMemberDescriptor, KotlinType>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$enhanceSignature$returnTypeEnhancement$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final KotlinType invoke(CallableMemberDescriptor it) {
                Intrinsics.m151744j(it, "it");
                KotlinType returnType = it.getReturnType();
                Intrinsics.m151741g(returnType);
                return returnType;
            }
        }, 32, null);
        KotlinType returnType = javaCallableMemberDescriptor.getReturnType();
        Intrinsics.m151741g(returnType);
        if (m153999a(returnType)) {
            z2 = true;
        } else {
            ReceiverParameterDescriptor receiverParameterDescriptorMo152668e0 = javaCallableMemberDescriptor.mo152668e0();
            if ((receiverParameterDescriptorMo152668e0 == null || (type2 = receiverParameterDescriptorMo152668e0.getType()) == null) ? false : m153999a(type2)) {
                z2 = true;
            } else {
                List valueParameters = javaCallableMemberDescriptor.mo152669h();
                Intrinsics.m151743i(valueParameters, "valueParameters");
                List list2 = valueParameters;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z3 = false;
                            break;
                        }
                        KotlinType type3 = ((ValueParameterDescriptor) it.next()).getType();
                        Intrinsics.m151743i(type3, "it.type");
                        if (m153999a(type3)) {
                            z3 = true;
                            break;
                        }
                    }
                } else {
                    z3 = false;
                    break;
                }
                if (z3) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
        }
        Pair pairM150704a = z2 ? TuplesKt.m150704a(DescriptorBasedDeprecationInfoKt.m156611a(), new DeprecationCausedByFunctionNInfo(callableMemberDescriptor)) : null;
        if (kotlinTypeM154005j == null && kotlinTypeM154002d == null) {
            if (arrayList3.isEmpty()) {
                z4 = false;
                break;
            }
            Iterator it2 = arrayList3.iterator();
            do {
                if (!it2.hasNext()) {
                    z4 = false;
                    break;
                }
            } while (!(((KotlinType) it2.next()) != null));
            if (!z4 && pairM150704a == null) {
                return callableMemberDescriptor;
            }
        }
        if (kotlinTypeM154005j == null) {
            ReceiverParameterDescriptor receiverParameterDescriptorMo152668e1 = javaCallableMemberDescriptor.mo152668e0();
            type = receiverParameterDescriptorMo152668e1 != null ? receiverParameterDescriptorMo152668e1.getType() : null;
        } else {
            type = kotlinTypeM154005j;
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.m151055y(arrayList3, 10));
        int i3 = 0;
        for (Object obj : arrayList3) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            KotlinType type4 = (KotlinType) obj;
            if (type4 == null) {
                type4 = ((ValueParameterDescriptor) javaCallableMemberDescriptor.mo152669h().get(i3)).getType();
                Intrinsics.m151743i(type4, "valueParameters[index].type");
            }
            arrayList4.add(type4);
            i3 = i4;
        }
        if (kotlinTypeM154002d == null) {
            kotlinTypeM154002d = javaCallableMemberDescriptor.getReturnType();
            Intrinsics.m151741g(kotlinTypeM154002d);
        }
        JavaCallableMemberDescriptor javaCallableMemberDescriptorMo153558j0 = javaCallableMemberDescriptor.mo153558j0(type, arrayList4, kotlinTypeM154002d, pairM150704a);
        Intrinsics.m151742h(javaCallableMemberDescriptorMo153558j0, "null cannot be cast to non-null type D of org.jetbrains.kotlin.load.java.typeEnhancement.SignatureEnhancement.enhanceSignature");
        return javaCallableMemberDescriptorMo153558j0;
    }

    /* JADX INFO: renamed from: j */
    private final KotlinType m154005j(CallableMemberDescriptor callableMemberDescriptor, ValueParameterDescriptor valueParameterDescriptor, LazyJavaResolverContext lazyJavaResolverContext, TypeEnhancementInfo typeEnhancementInfo, boolean z2, Function1 function1) {
        LazyJavaResolverContext lazyJavaResolverContextM153582h;
        return m154000b(callableMemberDescriptor, valueParameterDescriptor, false, (valueParameterDescriptor == null || (lazyJavaResolverContextM153582h = ContextKt.m153582h(lazyJavaResolverContext, valueParameterDescriptor.getAnnotations())) == null) ? lazyJavaResolverContext : lazyJavaResolverContextM153582h, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, typeEnhancementInfo, z2, function1);
    }

    /* JADX INFO: renamed from: k */
    private final Annotations m154006k(CallableMemberDescriptor callableMemberDescriptor, LazyJavaResolverContext lazyJavaResolverContext) {
        ClassifierDescriptor classifierDescriptorM152705a = DescriptorUtilKt.m152705a(callableMemberDescriptor);
        if (classifierDescriptorM152705a == null) {
            return callableMemberDescriptor.getAnnotations();
        }
        LazyJavaClassDescriptor lazyJavaClassDescriptor = classifierDescriptorM152705a instanceof LazyJavaClassDescriptor ? (LazyJavaClassDescriptor) classifierDescriptorM152705a : null;
        List listM153677M0 = lazyJavaClassDescriptor != null ? lazyJavaClassDescriptor.m153677M0() : null;
        List list = listM153677M0;
        if (list == null || list.isEmpty()) {
            return callableMemberDescriptor.getAnnotations();
        }
        List list2 = listM153677M0;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new LazyJavaAnnotationDescriptor(lazyJavaResolverContext, (JavaAnnotation) it.next(), true));
        }
        return Annotations.f176841A8.m152861a(CollectionsKt.m151104R0(callableMemberDescriptor.getAnnotations(), arrayList));
    }

    /* JADX INFO: renamed from: g */
    public final Collection m154007g(LazyJavaResolverContext c3, Collection platformSignatures) {
        Intrinsics.m151744j(c3, "c");
        Intrinsics.m151744j(platformSignatures, "platformSignatures");
        Collection collection = platformSignatures;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(m154004f((CallableMemberDescriptor) it.next(), c3));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public final KotlinType m154008h(KotlinType type, LazyJavaResolverContext context) {
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(context, "context");
        KotlinType kotlinTypeM154003e = m154003e(this, new SignatureParts(null, false, context, AnnotationQualifierApplicabilityType.TYPE_USE, true), type, CollectionsKt.m151042n(), null, false, 12, null);
        return kotlinTypeM154003e == null ? type : kotlinTypeM154003e;
    }

    /* JADX INFO: renamed from: i */
    public final List m154009i(TypeParameterDescriptor typeParameter, List bounds, LazyJavaResolverContext context) {
        Intrinsics.m151744j(typeParameter, "typeParameter");
        Intrinsics.m151744j(bounds, "bounds");
        Intrinsics.m151744j(context, "context");
        List<KotlinType> list = bounds;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        for (KotlinType kotlinType : list) {
            if (!TypeUtilsKt.m157601b(kotlinType, new Function1<UnwrappedType, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$enhanceTypeParameterBounds$1$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(UnwrappedType it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof RawType);
                }
            })) {
                KotlinType kotlinTypeM154003e = m154003e(this, new SignatureParts(typeParameter, false, context, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, false, 16, null), kotlinType, CollectionsKt.m151042n(), null, false, 12, null);
                if (kotlinTypeM154003e != null) {
                    kotlinType = kotlinTypeM154003e;
                }
            }
            arrayList.add(kotlinType);
        }
        return arrayList;
    }
}
