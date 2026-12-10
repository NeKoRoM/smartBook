package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes3.dex */
public final class AbbreviatedType extends DelegatingSimpleType {

    /* JADX INFO: renamed from: c */
    private final SimpleType f179726c;

    /* JADX INFO: renamed from: d */
    private final SimpleType f179727d;

    public AbbreviatedType(SimpleType delegate, SimpleType abbreviation) {
        Intrinsics.m151744j(delegate, "delegate");
        Intrinsics.m151744j(abbreviation, "abbreviation");
        this.f179726c = delegate;
        this.f179727d = abbreviation;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: R0 */
    public SimpleType mo153883P0(TypeAttributes newAttributes) {
        Intrinsics.m151744j(newAttributes, "newAttributes");
        return new AbbreviatedType(mo153955S0().mo153883P0(newAttributes), this.f179727d);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
    /* JADX INFO: renamed from: S0 */
    protected SimpleType mo153955S0() {
        return this.f179726c;
    }

    /* JADX INFO: renamed from: V0 */
    public final SimpleType m157099V0() {
        return this.f179727d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.SimpleType
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public AbbreviatedType mo153881N0(boolean z2) {
        return new AbbreviatedType(mo153955S0().mo153881N0(z2), this.f179727d.mo153881N0(z2));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public AbbreviatedType mo157098T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType kotlinTypeMo157160a = kotlinTypeRefiner.mo157160a(mo153955S0());
        Intrinsics.m151742h(kotlinTypeMo157160a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        KotlinType kotlinTypeMo157160a2 = kotlinTypeRefiner.mo157160a(this.f179727d);
        Intrinsics.m151742h(kotlinTypeMo157160a2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new AbbreviatedType((SimpleType) kotlinTypeMo157160a, (SimpleType) kotlinTypeMo157160a2);
    }

    /* JADX INFO: renamed from: Y */
    public final SimpleType m157102Y() {
        return mo153955S0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public AbbreviatedType mo153956U0(SimpleType delegate) {
        Intrinsics.m151744j(delegate, "delegate");
        return new AbbreviatedType(delegate, this.f179727d);
    }
}
