package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.NotNullTypeParameter;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes11.dex */
public final class NotNullTypeParameterImpl extends DelegatingSimpleType implements NotNullTypeParameter {

    /* JADX INFO: renamed from: c */
    private final SimpleType f177761c;

    public NotNullTypeParameterImpl(SimpleType delegate) {
        Intrinsics.m151744j(delegate, "delegate");
        this.f177761c = delegate;
    }

    /* JADX INFO: renamed from: V0 */
    private final SimpleType m153950V0(SimpleType simpleType) {
        SimpleType simpleTypeMo153881N0 = simpleType.mo153881N0(false);
        return !TypeUtilsKt.m157619t(simpleType) ? simpleTypeMo153881N0 : new NotNullTypeParameterImpl(simpleTypeMo153881N0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.CustomTypeParameter
    /* JADX INFO: renamed from: E0 */
    public boolean mo153951E0() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType, kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: K0 */
    public boolean mo153952K0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: Q0 */
    public SimpleType mo153881N0(boolean z2) {
        return z2 ? mo153955S0().mo153881N0(true) : this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
    /* JADX INFO: renamed from: S0 */
    protected SimpleType mo153955S0() {
        return this.f177761c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.SimpleType
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public NotNullTypeParameterImpl mo153883P0(TypeAttributes newAttributes) {
        Intrinsics.m151744j(newAttributes, "newAttributes");
        return new NotNullTypeParameterImpl(mo153955S0().mo153883P0(newAttributes));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public NotNullTypeParameterImpl mo153956U0(SimpleType delegate) {
        Intrinsics.m151744j(delegate, "delegate");
        return new NotNullTypeParameterImpl(delegate);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.CustomTypeParameter
    /* JADX INFO: renamed from: p0 */
    public KotlinType mo153959p0(KotlinType replacement) {
        Intrinsics.m151744j(replacement, "replacement");
        UnwrappedType unwrappedTypeMo157219M0 = replacement.mo157219M0();
        if (!TypeUtilsKt.m157619t(unwrappedTypeMo157219M0) && !TypeUtils.m157397l(unwrappedTypeMo157219M0)) {
            return unwrappedTypeMo157219M0;
        }
        if (unwrappedTypeMo157219M0 instanceof SimpleType) {
            return m153950V0((SimpleType) unwrappedTypeMo157219M0);
        }
        if (unwrappedTypeMo157219M0 instanceof FlexibleType) {
            FlexibleType flexibleType = (FlexibleType) unwrappedTypeMo157219M0;
            return TypeWithEnhancementKt.m157414d(KotlinTypeFactory.m157223d(m153950V0(flexibleType.m157194R0()), m153950V0(flexibleType.m157195S0())), TypeWithEnhancementKt.m157411a(unwrappedTypeMo157219M0));
        }
        throw new IllegalStateException(("Incorrect type: " + unwrappedTypeMo157219M0).toString());
    }
}
