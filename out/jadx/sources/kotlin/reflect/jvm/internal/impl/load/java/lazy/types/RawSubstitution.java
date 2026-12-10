package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.ErasureProjectionComputer;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class RawSubstitution extends TypeSubstitution {

    /* JADX INFO: renamed from: e */
    public static final Companion f177722e = new Companion(null);

    /* JADX INFO: renamed from: f */
    private static final JavaTypeAttributes f177723f;

    /* JADX INFO: renamed from: g */
    private static final JavaTypeAttributes f177724g;

    /* JADX INFO: renamed from: c */
    private final RawProjectionComputer f177725c;

    /* JADX INFO: renamed from: d */
    private final TypeParameterUpperBoundEraser f177726d;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        TypeUsage typeUsage = TypeUsage.COMMON;
        f177723f = JavaTypeAttributesKt.m153848b(typeUsage, false, true, null, 5, null).m153845l(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND);
        f177724g = JavaTypeAttributesKt.m153848b(typeUsage, false, true, null, 5, null).m153845l(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND);
    }

    public RawSubstitution(TypeParameterUpperBoundEraser typeParameterUpperBoundEraser) {
        RawProjectionComputer rawProjectionComputer = new RawProjectionComputer();
        this.f177725c = rawProjectionComputer;
        this.f177726d = typeParameterUpperBoundEraser == null ? new TypeParameterUpperBoundEraser(rawProjectionComputer, null, 2, null) : typeParameterUpperBoundEraser;
    }

    public /* synthetic */ RawSubstitution(TypeParameterUpperBoundEraser typeParameterUpperBoundEraser, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : typeParameterUpperBoundEraser);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final Pair m153870j(final SimpleType simpleType, final ClassDescriptor classDescriptor, final JavaTypeAttributes javaTypeAttributes) {
        if (simpleType.mo156539J0().getParameters().isEmpty()) {
            return TuplesKt.m150704a(simpleType, Boolean.FALSE);
        }
        if (KotlinBuiltIns.m152390c0(simpleType)) {
            TypeProjection typeProjection = (TypeProjection) simpleType.mo156537H0().get(0);
            Variance varianceMo157264c = typeProjection.mo157264c();
            KotlinType type = typeProjection.getType();
            Intrinsics.m151743i(type, "componentTypeProjection.type");
            return TuplesKt.m150704a(KotlinTypeFactory.m157229j(simpleType.mo156538I0(), simpleType.mo156539J0(), CollectionsKt.m151033e(new TypeProjectionImpl(varianceMo157264c, m153871k(type, javaTypeAttributes))), simpleType.mo153952K0(), null, 16, null), Boolean.FALSE);
        }
        if (KotlinTypeKt.m157237a(simpleType)) {
            return TuplesKt.m150704a(ErrorUtils.m157577d(ErrorTypeKind.f180014M, simpleType.mo156539J0().toString()), Boolean.FALSE);
        }
        MemberScope memberScopeMo152685v0 = classDescriptor.mo152685v0(this);
        Intrinsics.m151743i(memberScopeMo152685v0, "declaration.getMemberScope(this)");
        TypeAttributes typeAttributesMo156538I0 = simpleType.mo156538I0();
        TypeConstructor typeConstructorMo152527m = classDescriptor.mo152527m();
        Intrinsics.m151743i(typeConstructorMo152527m, "declaration.typeConstructor");
        List parameters = classDescriptor.mo152527m().getParameters();
        Intrinsics.m151743i(parameters, "declaration.typeConstructor.parameters");
        List<TypeParameterDescriptor> list = parameters;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        for (TypeParameterDescriptor parameter : list) {
            RawProjectionComputer rawProjectionComputer = this.f177725c;
            Intrinsics.m151743i(parameter, "parameter");
            arrayList.add(ErasureProjectionComputer.m157191b(rawProjectionComputer, parameter, javaTypeAttributes, this.f177726d, null, 8, null));
        }
        return TuplesKt.m150704a(KotlinTypeFactory.m157231l(typeAttributesMo156538I0, typeConstructorMo152527m, arrayList, simpleType.mo153952K0(), memberScopeMo152685v0, new Function1<KotlinTypeRefiner, SimpleType>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawSubstitution$eraseInflexibleBasedOnClassDescriptor$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SimpleType invoke(KotlinTypeRefiner kotlinTypeRefiner) {
                ClassId classIdM156622k;
                ClassDescriptor classDescriptorMo157497b;
                Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
                ClassDescriptor classDescriptor2 = classDescriptor;
                if (!(classDescriptor2 instanceof ClassDescriptor)) {
                    classDescriptor2 = null;
                }
                if (classDescriptor2 == null || (classIdM156622k = DescriptorUtilsKt.m156622k(classDescriptor2)) == null || (classDescriptorMo157497b = kotlinTypeRefiner.mo157497b(classIdM156622k)) == null || Intrinsics.m151739e(classDescriptorMo157497b, classDescriptor)) {
                    return null;
                }
                return (SimpleType) this.m153870j(simpleType, classDescriptorMo157497b, javaTypeAttributes).m150681e();
            }
        }), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: k */
    private final KotlinType m153871k(KotlinType kotlinType, JavaTypeAttributes javaTypeAttributes) {
        ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
        if (classifierDescriptorMo152538d instanceof TypeParameterDescriptor) {
            return m153871k(this.f177726d.m157346c((TypeParameterDescriptor) classifierDescriptorMo152538d, javaTypeAttributes.m153843j(true)), javaTypeAttributes);
        }
        if (!(classifierDescriptorMo152538d instanceof ClassDescriptor)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + classifierDescriptorMo152538d).toString());
        }
        ClassifierDescriptor classifierDescriptorMo152538d2 = FlexibleTypesKt.m157205d(kotlinType).mo156539J0().mo152538d();
        if (classifierDescriptorMo152538d2 instanceof ClassDescriptor) {
            Pair pairM153870j = m153870j(FlexibleTypesKt.m157204c(kotlinType), (ClassDescriptor) classifierDescriptorMo152538d, f177723f);
            SimpleType simpleType = (SimpleType) pairM153870j.getFirst();
            boolean zBooleanValue = ((Boolean) pairM153870j.getSecond()).booleanValue();
            Pair pairM153870j2 = m153870j(FlexibleTypesKt.m157205d(kotlinType), (ClassDescriptor) classifierDescriptorMo152538d2, f177724g);
            SimpleType simpleType2 = (SimpleType) pairM153870j2.getFirst();
            return (zBooleanValue || ((Boolean) pairM153870j2.getSecond()).booleanValue()) ? new RawTypeImpl(simpleType, simpleType2) : KotlinTypeFactory.m157223d(simpleType, simpleType2);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + classifierDescriptorMo152538d2 + "\" while for lower it's \"" + classifierDescriptorMo152538d + '\"').toString());
    }

    /* JADX INFO: renamed from: l */
    static /* synthetic */ KotlinType m153872l(RawSubstitution rawSubstitution, KotlinType kotlinType, JavaTypeAttributes javaTypeAttributes, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            javaTypeAttributes = new JavaTypeAttributes(TypeUsage.COMMON, null, false, false, null, null, 62, null);
        }
        return rawSubstitution.m153871k(kotlinType, javaTypeAttributes);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* JADX INFO: renamed from: f */
    public boolean mo153874f() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public TypeProjectionImpl mo153873e(KotlinType key) {
        Intrinsics.m151744j(key, "key");
        return new TypeProjectionImpl(m153872l(this, key, null, 2, null));
    }
}
