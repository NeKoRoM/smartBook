package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;

/* JADX INFO: loaded from: classes5.dex */
public final class CapturedType extends SimpleType implements CapturedTypeMarker {

    /* JADX INFO: renamed from: c */
    private final TypeProjection f179226c;

    /* JADX INFO: renamed from: d */
    private final CapturedTypeConstructor f179227d;

    /* JADX INFO: renamed from: f */
    private final boolean f179228f;

    /* JADX INFO: renamed from: g */
    private final TypeAttributes f179229g;

    public CapturedType(TypeProjection typeProjection, CapturedTypeConstructor constructor, boolean z2, TypeAttributes attributes) {
        Intrinsics.m151744j(typeProjection, "typeProjection");
        Intrinsics.m151744j(constructor, "constructor");
        Intrinsics.m151744j(attributes, "attributes");
        this.f179226c = typeProjection;
        this.f179227d = constructor;
        this.f179228f = z2;
        this.f179229g = attributes;
    }

    public /* synthetic */ CapturedType(TypeProjection typeProjection, CapturedTypeConstructor capturedTypeConstructor, boolean z2, TypeAttributes typeAttributes, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeProjection, (i3 & 2) != 0 ? new CapturedTypeConstructorImpl(typeProjection) : capturedTypeConstructor, (i3 & 4) != 0 ? false : z2, (i3 & 8) != 0 ? TypeAttributes.f179844c.m157306h() : typeAttributes);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: H0 */
    public List mo156537H0() {
        return CollectionsKt.m151042n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes mo156538I0() {
        return this.f179229g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: K0 */
    public boolean mo153952K0() {
        return this.f179228f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: R0 */
    public SimpleType mo153883P0(TypeAttributes newAttributes) {
        Intrinsics.m151744j(newAttributes, "newAttributes");
        return new CapturedType(this.f179226c, mo156539J0(), mo153952K0(), newAttributes);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public CapturedTypeConstructor mo156539J0() {
        return this.f179227d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.SimpleType
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public CapturedType mo153881N0(boolean z2) {
        return z2 == mo153952K0() ? this : new CapturedType(this.f179226c, mo156539J0(), z2, mo156538I0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public CapturedType mo157098T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        TypeProjection typeProjectionMo157262a = this.f179226c.mo157262a(kotlinTypeRefiner);
        Intrinsics.m151743i(typeProjectionMo157262a, "typeProjection.refine(kotlinTypeRefiner)");
        return new CapturedType(typeProjectionMo157262a, mo156539J0(), mo153952K0(), mo156538I0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: q */
    public MemberScope mo153889q() {
        return ErrorUtils.m157575a(ErrorScopeKind.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.SimpleType
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Captured(");
        sb.append(this.f179226c);
        sb.append(')');
        sb.append(mo153952K0() ? "?" : "");
        return sb.toString();
    }
}
