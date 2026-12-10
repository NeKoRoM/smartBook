package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes9.dex */
public final class SimpleTypeWithEnhancement extends DelegatingSimpleType implements TypeWithEnhancement {

    /* JADX INFO: renamed from: c */
    private final SimpleType f179825c;

    /* JADX INFO: renamed from: d */
    private final KotlinType f179826d;

    public SimpleTypeWithEnhancement(SimpleType delegate, KotlinType enhancement) {
        Intrinsics.m151744j(delegate, "delegate");
        Intrinsics.m151744j(enhancement, "enhancement");
        this.f179825c = delegate;
        this.f179826d = enhancement;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: Q0 */
    public SimpleType mo153881N0(boolean z2) {
        UnwrappedType unwrappedTypeM157414d = TypeWithEnhancementKt.m157414d(mo157198S().mo153881N0(z2), mo157201o0().mo157219M0().mo153881N0(z2));
        Intrinsics.m151742h(unwrappedTypeM157414d, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (SimpleType) unwrappedTypeM157414d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: R0 */
    public SimpleType mo153883P0(TypeAttributes newAttributes) {
        Intrinsics.m151744j(newAttributes, "newAttributes");
        UnwrappedType unwrappedTypeM157414d = TypeWithEnhancementKt.m157414d(mo157198S().mo153883P0(newAttributes), mo157201o0());
        Intrinsics.m151742h(unwrappedTypeM157414d, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (SimpleType) unwrappedTypeM157414d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
    /* JADX INFO: renamed from: S0 */
    protected SimpleType mo153955S0() {
        return this.f179825c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancement
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public SimpleType mo157198S() {
        return mo153955S0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public SimpleTypeWithEnhancement mo157098T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType kotlinTypeMo157160a = kotlinTypeRefiner.mo157160a(mo153955S0());
        Intrinsics.m151742h(kotlinTypeMo157160a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new SimpleTypeWithEnhancement((SimpleType) kotlinTypeMo157160a, kotlinTypeRefiner.mo157160a(mo157201o0()));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public SimpleTypeWithEnhancement mo153956U0(SimpleType delegate) {
        Intrinsics.m151744j(delegate, "delegate");
        return new SimpleTypeWithEnhancement(delegate, mo157201o0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancement
    /* JADX INFO: renamed from: o0 */
    public KotlinType mo157201o0() {
        return this.f179826d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.SimpleType
    public String toString() {
        return "[@EnhancedForWarnings(" + mo157201o0() + ")] " + mo157198S();
    }
}
