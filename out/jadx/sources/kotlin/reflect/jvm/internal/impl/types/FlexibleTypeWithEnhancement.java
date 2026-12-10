package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes3.dex */
public final class FlexibleTypeWithEnhancement extends FlexibleType implements TypeWithEnhancement {

    /* JADX INFO: renamed from: f */
    private final FlexibleType f179787f;

    /* JADX INFO: renamed from: g */
    private final KotlinType f179788g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexibleTypeWithEnhancement(FlexibleType origin, KotlinType enhancement) {
        super(origin.m157194R0(), origin.m157195S0());
        Intrinsics.m151744j(origin, "origin");
        Intrinsics.m151744j(enhancement, "enhancement");
        this.f179787f = origin;
        this.f179788g = enhancement;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: N0 */
    public UnwrappedType mo153881N0(boolean z2) {
        return TypeWithEnhancementKt.m157414d(mo157198S().mo153881N0(z2), mo157201o0().mo157219M0().mo153881N0(z2));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: P0 */
    public UnwrappedType mo153883P0(TypeAttributes newAttributes) {
        Intrinsics.m151744j(newAttributes, "newAttributes");
        return TypeWithEnhancementKt.m157414d(mo157198S().mo153883P0(newAttributes), mo157201o0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType
    /* JADX INFO: renamed from: Q0 */
    public SimpleType mo153884Q0() {
        return mo157198S().mo153884Q0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType
    /* JADX INFO: renamed from: T0 */
    public String mo153885T0(DescriptorRenderer renderer, DescriptorRendererOptions options) {
        Intrinsics.m151744j(renderer, "renderer");
        Intrinsics.m151744j(options, "options");
        return options.mo156176b() ? renderer.mo156052w(mo157201o0()) : mo157198S().mo153885T0(renderer, options);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancement
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public FlexibleType mo157198S() {
        return this.f179787f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public FlexibleTypeWithEnhancement mo157098T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType kotlinTypeMo157160a = kotlinTypeRefiner.mo157160a(mo157198S());
        Intrinsics.m151742h(kotlinTypeMo157160a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return new FlexibleTypeWithEnhancement((FlexibleType) kotlinTypeMo157160a, kotlinTypeRefiner.mo157160a(mo157201o0()));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancement
    /* JADX INFO: renamed from: o0 */
    public KotlinType mo157201o0() {
        return this.f179788g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType
    public String toString() {
        return "[@EnhancedForWarnings(" + mo157201o0() + ")] " + mo157198S();
    }
}
