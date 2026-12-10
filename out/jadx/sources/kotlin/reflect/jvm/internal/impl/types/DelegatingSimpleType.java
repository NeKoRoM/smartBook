package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes13.dex */
public abstract class DelegatingSimpleType extends SimpleType {
    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: H0 */
    public List mo156537H0() {
        return mo153955S0().mo156537H0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes mo156538I0() {
        return mo153955S0().mo156538I0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: J0 */
    public TypeConstructor mo156539J0() {
        return mo153955S0().mo156539J0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: K0 */
    public boolean mo153952K0() {
        return mo153955S0().mo153952K0();
    }

    /* JADX INFO: renamed from: S0 */
    protected abstract SimpleType mo153955S0();

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: T0 */
    public SimpleType mo157098T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType kotlinTypeMo157160a = kotlinTypeRefiner.mo157160a(mo153955S0());
        Intrinsics.m151742h(kotlinTypeMo157160a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return mo153956U0((SimpleType) kotlinTypeMo157160a);
    }

    /* JADX INFO: renamed from: U0 */
    public abstract DelegatingSimpleType mo153956U0(SimpleType simpleType);

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: q */
    public MemberScope mo153889q() {
        return mo153955S0().mo153889q();
    }
}
