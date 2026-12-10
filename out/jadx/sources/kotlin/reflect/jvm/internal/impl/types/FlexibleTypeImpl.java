package kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class FlexibleTypeImpl extends FlexibleType implements CustomTypeParameter {

    /* JADX INFO: renamed from: g */
    public static final Companion f179784g = new Companion(null);

    /* JADX INFO: renamed from: h */
    public static boolean f179785h;

    /* JADX INFO: renamed from: f */
    private boolean f179786f;

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexibleTypeImpl(SimpleType lowerBound, SimpleType upperBound) {
        super(lowerBound, upperBound);
        Intrinsics.m151744j(lowerBound, "lowerBound");
        Intrinsics.m151744j(upperBound, "upperBound");
    }

    /* JADX INFO: renamed from: V0 */
    private final void m157196V0() {
        if (!f179785h || this.f179786f) {
            return;
        }
        this.f179786f = true;
        FlexibleTypesKt.m157203b(m157194R0());
        FlexibleTypesKt.m157203b(m157195S0());
        Intrinsics.m151739e(m157194R0(), m157195S0());
        KotlinTypeChecker.f179909a.mo157493d(m157194R0(), m157195S0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.CustomTypeParameter
    /* JADX INFO: renamed from: E0 */
    public boolean mo153951E0() {
        return (m157194R0().mo156539J0().mo152538d() instanceof TypeParameterDescriptor) && Intrinsics.m151739e(m157194R0().mo156539J0(), m157195S0().mo156539J0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: N0 */
    public UnwrappedType mo153881N0(boolean z2) {
        return KotlinTypeFactory.m157223d(m157194R0().mo153881N0(z2), m157195S0().mo153881N0(z2));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: P0 */
    public UnwrappedType mo153883P0(TypeAttributes newAttributes) {
        Intrinsics.m151744j(newAttributes, "newAttributes");
        return KotlinTypeFactory.m157223d(m157194R0().mo153883P0(newAttributes), m157195S0().mo153883P0(newAttributes));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType
    /* JADX INFO: renamed from: Q0 */
    public SimpleType mo153884Q0() {
        m157196V0();
        return m157194R0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType
    /* JADX INFO: renamed from: T0 */
    public String mo153885T0(DescriptorRenderer renderer, DescriptorRendererOptions options) {
        Intrinsics.m151744j(renderer, "renderer");
        Intrinsics.m151744j(options, "options");
        if (!options.getDebugMode()) {
            return renderer.mo156049t(renderer.mo156052w(m157194R0()), renderer.mo156052w(m157195S0()), TypeUtilsKt.m157608i(this));
        }
        return '(' + renderer.mo156052w(m157194R0()) + ".." + renderer.mo156052w(m157195S0()) + ')';
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public FlexibleType mo157098T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType kotlinTypeMo157160a = kotlinTypeRefiner.mo157160a(m157194R0());
        Intrinsics.m151742h(kotlinTypeMo157160a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        KotlinType kotlinTypeMo157160a2 = kotlinTypeRefiner.mo157160a(m157195S0());
        Intrinsics.m151742h(kotlinTypeMo157160a2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new FlexibleTypeImpl((SimpleType) kotlinTypeMo157160a, (SimpleType) kotlinTypeMo157160a2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.CustomTypeParameter
    /* JADX INFO: renamed from: p0 */
    public KotlinType mo153959p0(KotlinType replacement) {
        UnwrappedType unwrappedTypeM157223d;
        Intrinsics.m151744j(replacement, "replacement");
        UnwrappedType unwrappedTypeMo157219M0 = replacement.mo157219M0();
        if (unwrappedTypeMo157219M0 instanceof FlexibleType) {
            unwrappedTypeM157223d = unwrappedTypeMo157219M0;
        } else {
            if (!(unwrappedTypeMo157219M0 instanceof SimpleType)) {
                throw new NoWhenBranchMatchedException();
            }
            SimpleType simpleType = (SimpleType) unwrappedTypeMo157219M0;
            unwrappedTypeM157223d = KotlinTypeFactory.m157223d(simpleType, simpleType.mo153881N0(true));
        }
        return TypeWithEnhancementKt.m157412b(unwrappedTypeM157223d, unwrappedTypeMo157219M0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType
    public String toString() {
        return '(' + m157194R0() + ".." + m157195S0() + ')';
    }
}
