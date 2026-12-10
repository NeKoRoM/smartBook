package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptorKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class KotlinTypeFactory {

    /* JADX INFO: renamed from: a */
    public static final KotlinTypeFactory f179800a = new KotlinTypeFactory();

    /* JADX INFO: renamed from: b */
    private static final Function1 f179801b = new Function1() { // from class: kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory$EMPTY_REFINED_TYPE_FACTORY$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Void invoke(KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.m151744j(kotlinTypeRefiner, "<anonymous parameter 0>");
            return null;
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes7.dex */
    static final class ExpandedTypeOrRefinedConstructor {

        /* JADX INFO: renamed from: a */
        private final SimpleType f179803a;

        /* JADX INFO: renamed from: b */
        private final TypeConstructor f179804b;

        public ExpandedTypeOrRefinedConstructor(SimpleType simpleType, TypeConstructor typeConstructor) {
            this.f179803a = simpleType;
            this.f179804b = typeConstructor;
        }

        /* JADX INFO: renamed from: a */
        public final SimpleType m157233a() {
            return this.f179803a;
        }

        /* JADX INFO: renamed from: b */
        public final TypeConstructor m157234b() {
            return this.f179804b;
        }
    }

    private KotlinTypeFactory() {
    }

    /* JADX INFO: renamed from: b */
    public static final SimpleType m157221b(TypeAliasDescriptor typeAliasDescriptor, List arguments) {
        Intrinsics.m151744j(typeAliasDescriptor, "<this>");
        Intrinsics.m151744j(arguments, "arguments");
        return new TypeAliasExpander(TypeAliasExpansionReportStrategy.DO_NOTHING.f179843a, false).m157283i(TypeAliasExpansion.f179838e.m157290a(null, typeAliasDescriptor, arguments), TypeAttributes.f179844c.m157306h());
    }

    /* JADX INFO: renamed from: c */
    private final MemberScope m157222c(TypeConstructor typeConstructor, List list, KotlinTypeRefiner kotlinTypeRefiner) {
        ClassifierDescriptor classifierDescriptorMo152538d = typeConstructor.mo152538d();
        if (classifierDescriptorMo152538d instanceof TypeParameterDescriptor) {
            return ((TypeParameterDescriptor) classifierDescriptorMo152538d).mo152678r().mo153889q();
        }
        if (classifierDescriptorMo152538d instanceof ClassDescriptor) {
            if (kotlinTypeRefiner == null) {
                kotlinTypeRefiner = DescriptorUtilsKt.m156626o(DescriptorUtilsKt.m156627p(classifierDescriptorMo152538d));
            }
            return list.isEmpty() ? ModuleAwareClassDescriptorKt.m153024b((ClassDescriptor) classifierDescriptorMo152538d, kotlinTypeRefiner) : ModuleAwareClassDescriptorKt.m153023a((ClassDescriptor) classifierDescriptorMo152538d, TypeConstructorSubstitution.f179864c.m157336b(typeConstructor, list), kotlinTypeRefiner);
        }
        if (classifierDescriptorMo152538d instanceof TypeAliasDescriptor) {
            ErrorScopeKind errorScopeKind = ErrorScopeKind.SCOPE_FOR_ABBREVIATION_TYPE;
            String string = ((TypeAliasDescriptor) classifierDescriptorMo152538d).getName().toString();
            Intrinsics.m151743i(string, "descriptor.name.toString()");
            return ErrorUtils.m157575a(errorScopeKind, true, string);
        }
        if (typeConstructor instanceof IntersectionTypeConstructor) {
            return ((IntersectionTypeConstructor) typeConstructor).m157209f();
        }
        throw new IllegalStateException("Unsupported classifier: " + classifierDescriptorMo152538d + " for constructor: " + typeConstructor);
    }

    /* JADX INFO: renamed from: d */
    public static final UnwrappedType m157223d(SimpleType lowerBound, SimpleType upperBound) {
        Intrinsics.m151744j(lowerBound, "lowerBound");
        Intrinsics.m151744j(upperBound, "upperBound");
        return Intrinsics.m151739e(lowerBound, upperBound) ? lowerBound : new FlexibleTypeImpl(lowerBound, upperBound);
    }

    /* JADX INFO: renamed from: e */
    public static final SimpleType m157224e(TypeAttributes attributes, IntegerLiteralTypeConstructor constructor, boolean z2) {
        Intrinsics.m151744j(attributes, "attributes");
        Intrinsics.m151744j(constructor, "constructor");
        return m157230k(attributes, constructor, CollectionsKt.m151042n(), z2, ErrorUtils.m157575a(ErrorScopeKind.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final ExpandedTypeOrRefinedConstructor m157225f(TypeConstructor typeConstructor, KotlinTypeRefiner kotlinTypeRefiner, List list) {
        ClassifierDescriptor classifierDescriptorMo157501f;
        ClassifierDescriptor classifierDescriptorMo152538d = typeConstructor.mo152538d();
        if (classifierDescriptorMo152538d == null || (classifierDescriptorMo157501f = kotlinTypeRefiner.mo157501f(classifierDescriptorMo152538d)) == null) {
            return null;
        }
        if (classifierDescriptorMo157501f instanceof TypeAliasDescriptor) {
            return new ExpandedTypeOrRefinedConstructor(m157221b((TypeAliasDescriptor) classifierDescriptorMo157501f, list), null);
        }
        TypeConstructor typeConstructorMo152895a = classifierDescriptorMo157501f.mo152527m().mo152895a(kotlinTypeRefiner);
        Intrinsics.m151743i(typeConstructorMo152895a, "descriptor.typeConstruct…refine(kotlinTypeRefiner)");
        return new ExpandedTypeOrRefinedConstructor(null, typeConstructorMo152895a);
    }

    /* JADX INFO: renamed from: g */
    public static final SimpleType m157226g(TypeAttributes attributes, ClassDescriptor descriptor, List arguments) {
        Intrinsics.m151744j(attributes, "attributes");
        Intrinsics.m151744j(descriptor, "descriptor");
        Intrinsics.m151744j(arguments, "arguments");
        TypeConstructor typeConstructorMo152527m = descriptor.mo152527m();
        Intrinsics.m151743i(typeConstructorMo152527m, "descriptor.typeConstructor");
        return m157229j(attributes, typeConstructorMo152527m, arguments, false, null, 16, null);
    }

    /* JADX INFO: renamed from: h */
    public static final SimpleType m157227h(TypeAttributes attributes, TypeConstructor constructor, List arguments, boolean z2) {
        Intrinsics.m151744j(attributes, "attributes");
        Intrinsics.m151744j(constructor, "constructor");
        Intrinsics.m151744j(arguments, "arguments");
        return m157229j(attributes, constructor, arguments, z2, null, 16, null);
    }

    /* JADX INFO: renamed from: i */
    public static final SimpleType m157228i(final TypeAttributes attributes, final TypeConstructor constructor, final List arguments, final boolean z2, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(attributes, "attributes");
        Intrinsics.m151744j(constructor, "constructor");
        Intrinsics.m151744j(arguments, "arguments");
        if (!attributes.isEmpty() || !arguments.isEmpty() || z2 || constructor.mo152538d() == null) {
            return m157231l(attributes, constructor, arguments, z2, f179800a.m157222c(constructor, arguments, kotlinTypeRefiner), new Function1<KotlinTypeRefiner, SimpleType>() { // from class: kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory$simpleType$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final SimpleType invoke(KotlinTypeRefiner refiner) {
                    Intrinsics.m151744j(refiner, "refiner");
                    KotlinTypeFactory.ExpandedTypeOrRefinedConstructor expandedTypeOrRefinedConstructorM157225f = KotlinTypeFactory.f179800a.m157225f(constructor, refiner, arguments);
                    if (expandedTypeOrRefinedConstructorM157225f == null) {
                        return null;
                    }
                    SimpleType simpleTypeM157233a = expandedTypeOrRefinedConstructorM157225f.m157233a();
                    if (simpleTypeM157233a != null) {
                        return simpleTypeM157233a;
                    }
                    TypeAttributes typeAttributes = attributes;
                    TypeConstructor typeConstructorM157234b = expandedTypeOrRefinedConstructorM157225f.m157234b();
                    Intrinsics.m151741g(typeConstructorM157234b);
                    return KotlinTypeFactory.m157228i(typeAttributes, typeConstructorM157234b, arguments, z2, refiner);
                }
            });
        }
        ClassifierDescriptor classifierDescriptorMo152538d = constructor.mo152538d();
        Intrinsics.m151741g(classifierDescriptorMo152538d);
        SimpleType simpleTypeMo152678r = classifierDescriptorMo152538d.mo152678r();
        Intrinsics.m151743i(simpleTypeMo152678r, "constructor.declarationDescriptor!!.defaultType");
        return simpleTypeMo152678r;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ SimpleType m157229j(TypeAttributes typeAttributes, TypeConstructor typeConstructor, List list, boolean z2, KotlinTypeRefiner kotlinTypeRefiner, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            kotlinTypeRefiner = null;
        }
        return m157228i(typeAttributes, typeConstructor, list, z2, kotlinTypeRefiner);
    }

    /* JADX INFO: renamed from: k */
    public static final SimpleType m157230k(final TypeAttributes attributes, final TypeConstructor constructor, final List arguments, final boolean z2, final MemberScope memberScope) {
        Intrinsics.m151744j(attributes, "attributes");
        Intrinsics.m151744j(constructor, "constructor");
        Intrinsics.m151744j(arguments, "arguments");
        Intrinsics.m151744j(memberScope, "memberScope");
        SimpleTypeImpl simpleTypeImpl = new SimpleTypeImpl(constructor, arguments, z2, memberScope, new Function1<KotlinTypeRefiner, SimpleType>() { // from class: kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory$simpleTypeWithNonTrivialMemberScope$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SimpleType invoke(KotlinTypeRefiner kotlinTypeRefiner) {
                Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
                KotlinTypeFactory.ExpandedTypeOrRefinedConstructor expandedTypeOrRefinedConstructorM157225f = KotlinTypeFactory.f179800a.m157225f(constructor, kotlinTypeRefiner, arguments);
                if (expandedTypeOrRefinedConstructorM157225f == null) {
                    return null;
                }
                SimpleType simpleTypeM157233a = expandedTypeOrRefinedConstructorM157225f.m157233a();
                if (simpleTypeM157233a != null) {
                    return simpleTypeM157233a;
                }
                TypeAttributes typeAttributes = attributes;
                TypeConstructor typeConstructorM157234b = expandedTypeOrRefinedConstructorM157225f.m157234b();
                Intrinsics.m151741g(typeConstructorM157234b);
                return KotlinTypeFactory.m157230k(typeAttributes, typeConstructorM157234b, arguments, z2, memberScope);
            }
        });
        return attributes.isEmpty() ? simpleTypeImpl : new SimpleTypeWithAttributes(simpleTypeImpl, attributes);
    }

    /* JADX INFO: renamed from: l */
    public static final SimpleType m157231l(TypeAttributes attributes, TypeConstructor constructor, List arguments, boolean z2, MemberScope memberScope, Function1 refinedTypeFactory) {
        Intrinsics.m151744j(attributes, "attributes");
        Intrinsics.m151744j(constructor, "constructor");
        Intrinsics.m151744j(arguments, "arguments");
        Intrinsics.m151744j(memberScope, "memberScope");
        Intrinsics.m151744j(refinedTypeFactory, "refinedTypeFactory");
        SimpleTypeImpl simpleTypeImpl = new SimpleTypeImpl(constructor, arguments, z2, memberScope, refinedTypeFactory);
        return attributes.isEmpty() ? simpleTypeImpl : new SimpleTypeWithAttributes(simpleTypeImpl, attributes);
    }
}
