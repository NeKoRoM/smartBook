package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class TypeAliasExpander {

    /* JADX INFO: renamed from: c */
    public static final Companion f179834c = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static final TypeAliasExpander f179835d = new TypeAliasExpander(TypeAliasExpansionReportStrategy.DO_NOTHING.f179843a, false);

    /* JADX INFO: renamed from: a */
    private final TypeAliasExpansionReportStrategy f179836a;

    /* JADX INFO: renamed from: b */
    private final boolean f179837b;

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final void m157285b(int i3, TypeAliasDescriptor typeAliasDescriptor) {
            if (i3 <= 100) {
                return;
            }
            throw new AssertionError("Too deep recursion while expanding type alias " + typeAliasDescriptor.getName());
        }
    }

    public TypeAliasExpander(TypeAliasExpansionReportStrategy reportStrategy, boolean z2) {
        Intrinsics.m151744j(reportStrategy, "reportStrategy");
        this.f179836a = reportStrategy;
        this.f179837b = z2;
    }

    /* JADX INFO: renamed from: a */
    private final void m157271a(Annotations annotations, Annotations annotations2) {
        HashSet hashSet = new HashSet();
        Iterator<AnnotationDescriptor> it = annotations.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().mo152850d());
        }
        for (AnnotationDescriptor annotationDescriptor : annotations2) {
            if (hashSet.contains(annotationDescriptor.mo152850d())) {
                this.f179836a.mo157293c(annotationDescriptor);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m157272b(KotlinType kotlinType, KotlinType kotlinType2) {
        TypeSubstitutor typeSubstitutorM157367f = TypeSubstitutor.m157367f(kotlinType2);
        Intrinsics.m151743i(typeSubstitutorM157367f, "create(substitutedType)");
        int i3 = 0;
        for (Object obj : kotlinType2.mo156537H0()) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            TypeProjection typeProjection = (TypeProjection) obj;
            if (!typeProjection.mo157263b()) {
                KotlinType type = typeProjection.getType();
                Intrinsics.m151743i(type, "substitutedArgument.type");
                if (!TypeUtilsKt.m157603d(type)) {
                    TypeProjection typeProjection2 = (TypeProjection) kotlinType.mo156537H0().get(i3);
                    TypeParameterDescriptor typeParameter = (TypeParameterDescriptor) kotlinType.mo156539J0().getParameters().get(i3);
                    if (this.f179837b) {
                        TypeAliasExpansionReportStrategy typeAliasExpansionReportStrategy = this.f179836a;
                        KotlinType type2 = typeProjection2.getType();
                        Intrinsics.m151743i(type2, "unsubstitutedArgument.type");
                        KotlinType type3 = typeProjection.getType();
                        Intrinsics.m151743i(type3, "substitutedArgument.type");
                        Intrinsics.m151743i(typeParameter, "typeParameter");
                        typeAliasExpansionReportStrategy.mo157291a(typeSubstitutorM157367f, type2, type3, typeParameter);
                    }
                }
            }
            i3 = i4;
        }
    }

    /* JADX INFO: renamed from: c */
    private final DynamicType m157273c(DynamicType dynamicType, TypeAttributes typeAttributes) {
        return dynamicType.mo153883P0(m157278h(dynamicType, typeAttributes));
    }

    /* JADX INFO: renamed from: d */
    private final SimpleType m157274d(SimpleType simpleType, TypeAttributes typeAttributes) {
        return KotlinTypeKt.m157237a(simpleType) ? simpleType : TypeSubstitutionKt.m157361f(simpleType, null, m157278h(simpleType, typeAttributes), 1, null);
    }

    /* JADX INFO: renamed from: e */
    private final SimpleType m157275e(SimpleType simpleType, KotlinType kotlinType) {
        SimpleType simpleTypeM157403r = TypeUtils.m157403r(simpleType, kotlinType.mo153952K0());
        Intrinsics.m151743i(simpleTypeM157403r, "makeNullableIfNeeded(thi…romType.isMarkedNullable)");
        return simpleTypeM157403r;
    }

    /* JADX INFO: renamed from: f */
    private final SimpleType m157276f(SimpleType simpleType, KotlinType kotlinType) {
        return m157274d(m157275e(simpleType, kotlinType), kotlinType.mo156538I0());
    }

    /* JADX INFO: renamed from: g */
    private final SimpleType m157277g(TypeAliasExpansion typeAliasExpansion, TypeAttributes typeAttributes, boolean z2) {
        TypeConstructor typeConstructorMo152527m = typeAliasExpansion.m157287b().mo152527m();
        Intrinsics.m151743i(typeConstructorMo152527m, "descriptor.typeConstructor");
        return KotlinTypeFactory.m157230k(typeAttributes, typeConstructorMo152527m, typeAliasExpansion.m157286a(), z2, MemberScope.Empty.f179350b);
    }

    /* JADX INFO: renamed from: h */
    private final TypeAttributes m157278h(KotlinType kotlinType, TypeAttributes typeAttributes) {
        return KotlinTypeKt.m157237a(kotlinType) ? kotlinType.mo156538I0() : typeAttributes.m157298h(kotlinType.mo156538I0());
    }

    /* JADX INFO: renamed from: j */
    private final TypeProjection m157279j(TypeProjection typeProjection, TypeAliasExpansion typeAliasExpansion, int i3) {
        UnwrappedType unwrappedTypeMo157219M0 = typeProjection.getType().mo157219M0();
        if (DynamicTypesKt.m157190a(unwrappedTypeMo157219M0)) {
            return typeProjection;
        }
        SimpleType simpleTypeM157356a = TypeSubstitutionKt.m157356a(unwrappedTypeMo157219M0);
        if (KotlinTypeKt.m157237a(simpleTypeM157356a) || !TypeUtilsKt.m157625z(simpleTypeM157356a)) {
            return typeProjection;
        }
        TypeConstructor typeConstructorMo156539J0 = simpleTypeM157356a.mo156539J0();
        ClassifierDescriptor classifierDescriptorMo152538d = typeConstructorMo156539J0.mo152538d();
        typeConstructorMo156539J0.getParameters().size();
        simpleTypeM157356a.mo156537H0().size();
        if (classifierDescriptorMo152538d instanceof TypeParameterDescriptor) {
            return typeProjection;
        }
        if (!(classifierDescriptorMo152538d instanceof TypeAliasDescriptor)) {
            SimpleType simpleTypeM157282m = m157282m(simpleTypeM157356a, typeAliasExpansion, i3);
            m157272b(simpleTypeM157356a, simpleTypeM157282m);
            return new TypeProjectionImpl(typeProjection.mo157264c(), simpleTypeM157282m);
        }
        TypeAliasDescriptor typeAliasDescriptor = (TypeAliasDescriptor) classifierDescriptorMo152538d;
        if (typeAliasExpansion.m157289d(typeAliasDescriptor)) {
            this.f179836a.mo157292b(typeAliasDescriptor);
            Variance variance = Variance.INVARIANT;
            ErrorTypeKind errorTypeKind = ErrorTypeKind.f180064u;
            String string = typeAliasDescriptor.getName().toString();
            Intrinsics.m151743i(string, "typeDescriptor.name.toString()");
            return new TypeProjectionImpl(variance, ErrorUtils.m157577d(errorTypeKind, string));
        }
        List listMo156537H0 = simpleTypeM157356a.mo156537H0();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listMo156537H0, 10));
        int i4 = 0;
        for (Object obj : listMo156537H0) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.m151052x();
            }
            arrayList.add(m157281l((TypeProjection) obj, typeAliasExpansion, (TypeParameterDescriptor) typeConstructorMo156539J0.getParameters().get(i4), i3 + 1));
            i4 = i5;
        }
        SimpleType simpleTypeM157280k = m157280k(TypeAliasExpansion.f179838e.m157290a(typeAliasExpansion, typeAliasDescriptor, arrayList), simpleTypeM157356a.mo156538I0(), simpleTypeM157356a.mo153952K0(), i3 + 1, false);
        SimpleType simpleTypeM157282m2 = m157282m(simpleTypeM157356a, typeAliasExpansion, i3);
        if (!DynamicTypesKt.m157190a(simpleTypeM157280k)) {
            simpleTypeM157280k = SpecialTypesKt.m157260j(simpleTypeM157280k, simpleTypeM157282m2);
        }
        return new TypeProjectionImpl(typeProjection.mo157264c(), simpleTypeM157280k);
    }

    /* JADX INFO: renamed from: k */
    private final SimpleType m157280k(TypeAliasExpansion typeAliasExpansion, TypeAttributes typeAttributes, boolean z2, int i3, boolean z3) {
        TypeProjection typeProjectionM157281l = m157281l(new TypeProjectionImpl(Variance.INVARIANT, typeAliasExpansion.m157287b().mo152824y0()), typeAliasExpansion, null, i3);
        KotlinType type = typeProjectionM157281l.getType();
        Intrinsics.m151743i(type, "expandedProjection.type");
        SimpleType simpleTypeM157356a = TypeSubstitutionKt.m157356a(type);
        if (KotlinTypeKt.m157237a(simpleTypeM157356a)) {
            return simpleTypeM157356a;
        }
        typeProjectionM157281l.mo157264c();
        m157271a(simpleTypeM157356a.getAnnotations(), AnnotationsTypeAttributeKt.m157167a(typeAttributes));
        SimpleType simpleTypeM157403r = TypeUtils.m157403r(m157274d(simpleTypeM157356a, typeAttributes), z2);
        Intrinsics.m151743i(simpleTypeM157403r, "expandedType.combineAttr…fNeeded(it, isNullable) }");
        return z3 ? SpecialTypesKt.m157260j(simpleTypeM157403r, m157277g(typeAliasExpansion, typeAttributes, z2)) : simpleTypeM157403r;
    }

    /* JADX INFO: renamed from: l */
    private final TypeProjection m157281l(TypeProjection typeProjection, TypeAliasExpansion typeAliasExpansion, TypeParameterDescriptor typeParameterDescriptor, int i3) {
        Variance varianceMo152677j;
        Variance variance;
        Variance variance2;
        f179834c.m157285b(i3, typeAliasExpansion.m157287b());
        if (typeProjection.mo157263b()) {
            Intrinsics.m151741g(typeParameterDescriptor);
            TypeProjection typeProjectionM157404s = TypeUtils.m157404s(typeParameterDescriptor);
            Intrinsics.m151743i(typeProjectionM157404s, "makeStarProjection(typeParameterDescriptor!!)");
            return typeProjectionM157404s;
        }
        KotlinType type = typeProjection.getType();
        Intrinsics.m151743i(type, "underlyingProjection.type");
        TypeProjection typeProjectionM157288c = typeAliasExpansion.m157288c(type.mo156539J0());
        if (typeProjectionM157288c == null) {
            return m157279j(typeProjection, typeAliasExpansion, i3);
        }
        if (typeProjectionM157288c.mo157263b()) {
            Intrinsics.m151741g(typeParameterDescriptor);
            TypeProjection typeProjectionM157404s2 = TypeUtils.m157404s(typeParameterDescriptor);
            Intrinsics.m151743i(typeProjectionM157404s2, "makeStarProjection(typeParameterDescriptor!!)");
            return typeProjectionM157404s2;
        }
        UnwrappedType unwrappedTypeMo157219M0 = typeProjectionM157288c.getType().mo157219M0();
        Variance varianceMo157264c = typeProjectionM157288c.mo157264c();
        Intrinsics.m151743i(varianceMo157264c, "argument.projectionKind");
        Variance varianceMo157264c2 = typeProjection.mo157264c();
        Intrinsics.m151743i(varianceMo157264c2, "underlyingProjection.projectionKind");
        if (varianceMo157264c2 != varianceMo157264c && varianceMo157264c2 != (variance2 = Variance.INVARIANT)) {
            if (varianceMo157264c == variance2) {
                varianceMo157264c = varianceMo157264c2;
            } else {
                this.f179836a.mo157294d(typeAliasExpansion.m157287b(), typeParameterDescriptor, unwrappedTypeMo157219M0);
            }
        }
        if (typeParameterDescriptor == null || (varianceMo152677j = typeParameterDescriptor.mo152677j()) == null) {
            varianceMo152677j = Variance.INVARIANT;
        }
        Intrinsics.m151743i(varianceMo152677j, "typeParameterDescriptor?…nce ?: Variance.INVARIANT");
        if (varianceMo152677j != varianceMo157264c && varianceMo152677j != (variance = Variance.INVARIANT)) {
            if (varianceMo157264c == variance) {
                varianceMo157264c = variance;
            } else {
                this.f179836a.mo157294d(typeAliasExpansion.m157287b(), typeParameterDescriptor, unwrappedTypeMo157219M0);
            }
        }
        m157271a(type.getAnnotations(), unwrappedTypeMo157219M0.getAnnotations());
        return new TypeProjectionImpl(varianceMo157264c, unwrappedTypeMo157219M0 instanceof DynamicType ? m157273c((DynamicType) unwrappedTypeMo157219M0, type.mo156538I0()) : m157276f(TypeSubstitutionKt.m157356a(unwrappedTypeMo157219M0), type));
    }

    /* JADX INFO: renamed from: m */
    private final SimpleType m157282m(SimpleType simpleType, TypeAliasExpansion typeAliasExpansion, int i3) {
        TypeConstructor typeConstructorMo156539J0 = simpleType.mo156539J0();
        List listMo156537H0 = simpleType.mo156537H0();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listMo156537H0, 10));
        int i4 = 0;
        for (Object obj : listMo156537H0) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.m151052x();
            }
            TypeProjection typeProjection = (TypeProjection) obj;
            TypeProjection typeProjectionM157281l = m157281l(typeProjection, typeAliasExpansion, (TypeParameterDescriptor) typeConstructorMo156539J0.getParameters().get(i4), i3 + 1);
            if (!typeProjectionM157281l.mo157263b()) {
                typeProjectionM157281l = new TypeProjectionImpl(typeProjectionM157281l.mo157264c(), TypeUtils.m157402q(typeProjectionM157281l.getType(), typeProjection.getType().mo153952K0()));
            }
            arrayList.add(typeProjectionM157281l);
            i4 = i5;
        }
        return TypeSubstitutionKt.m157361f(simpleType, arrayList, null, 2, null);
    }

    /* JADX INFO: renamed from: i */
    public final SimpleType m157283i(TypeAliasExpansion typeAliasExpansion, TypeAttributes attributes) {
        Intrinsics.m151744j(typeAliasExpansion, "typeAliasExpansion");
        Intrinsics.m151744j(attributes, "attributes");
        return m157280k(typeAliasExpansion, attributes, false, 0, true);
    }
}
