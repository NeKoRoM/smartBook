package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

/* JADX INFO: loaded from: classes13.dex */
public abstract class WrappedType extends KotlinType {
    public WrappedType() {
        super(null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: H0 */
    public List mo156537H0() {
        return mo157240N0().mo156537H0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes mo156538I0() {
        return mo157240N0().mo156538I0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: J0 */
    public TypeConstructor mo156539J0() {
        return mo157240N0().mo156539J0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: K0 */
    public boolean mo153952K0() {
        return mo157240N0().mo153952K0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: M0 */
    public final UnwrappedType mo157219M0() {
        KotlinType kotlinTypeMo157240N0 = mo157240N0();
        while (kotlinTypeMo157240N0 instanceof WrappedType) {
            kotlinTypeMo157240N0 = ((WrappedType) kotlinTypeMo157240N0).mo157240N0();
        }
        Intrinsics.m151742h(kotlinTypeMo157240N0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (UnwrappedType) kotlinTypeMo157240N0;
    }

    /* JADX INFO: renamed from: N0 */
    protected abstract KotlinType mo157240N0();

    /* JADX INFO: renamed from: O0 */
    public boolean mo157241O0() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: q */
    public MemberScope mo153889q() {
        return mo157240N0().mo153889q();
    }

    public String toString() {
        return mo157241O0() ? mo157240N0().toString() : "<Not computed yet>";
    }
}
