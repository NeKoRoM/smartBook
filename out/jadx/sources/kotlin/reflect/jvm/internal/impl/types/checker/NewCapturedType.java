package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class NewCapturedType extends SimpleType implements CapturedTypeMarker {

    /* JADX INFO: renamed from: c */
    private final CaptureStatus f179913c;

    /* JADX INFO: renamed from: d */
    private final NewCapturedTypeConstructor f179914d;

    /* JADX INFO: renamed from: f */
    private final UnwrappedType f179915f;

    /* JADX INFO: renamed from: g */
    private final TypeAttributes f179916g;

    /* JADX INFO: renamed from: h */
    private final boolean f179917h;

    /* JADX INFO: renamed from: i */
    private final boolean f179918i;

    /* JADX WARN: Illegal instructions before constructor call */
    public NewCapturedType(CaptureStatus captureStatus, UnwrappedType unwrappedType, TypeProjection projection, TypeParameterDescriptor typeParameter) {
        Intrinsics.m151744j(captureStatus, "captureStatus");
        Intrinsics.m151744j(projection, "projection");
        Intrinsics.m151744j(typeParameter, "typeParameter");
        TypeAttributes typeAttributes = null;
        boolean z2 = false;
        boolean z3 = false;
        this(captureStatus, new NewCapturedTypeConstructor(projection, null, null, typeParameter, 6, null), unwrappedType, typeAttributes, z2, z3, 56, null);
    }

    public NewCapturedType(CaptureStatus captureStatus, NewCapturedTypeConstructor constructor, UnwrappedType unwrappedType, TypeAttributes attributes, boolean z2, boolean z3) {
        Intrinsics.m151744j(captureStatus, "captureStatus");
        Intrinsics.m151744j(constructor, "constructor");
        Intrinsics.m151744j(attributes, "attributes");
        this.f179913c = captureStatus;
        this.f179914d = constructor;
        this.f179915f = unwrappedType;
        this.f179916g = attributes;
        this.f179917h = z2;
        this.f179918i = z3;
    }

    public /* synthetic */ NewCapturedType(CaptureStatus captureStatus, NewCapturedTypeConstructor newCapturedTypeConstructor, UnwrappedType unwrappedType, TypeAttributes typeAttributes, boolean z2, boolean z3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(captureStatus, newCapturedTypeConstructor, unwrappedType, (i3 & 8) != 0 ? TypeAttributes.f179844c.m157306h() : typeAttributes, (i3 & 16) != 0 ? false : z2, (i3 & 32) != 0 ? false : z3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: H0 */
    public List mo156537H0() {
        return CollectionsKt.m151042n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes mo156538I0() {
        return this.f179916g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: K0 */
    public boolean mo153952K0() {
        return this.f179917h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: R0 */
    public SimpleType mo153883P0(TypeAttributes newAttributes) {
        Intrinsics.m151744j(newAttributes, "newAttributes");
        return new NewCapturedType(this.f179913c, mo156539J0(), this.f179915f, newAttributes, mo153952K0(), this.f179918i);
    }

    /* JADX INFO: renamed from: S0 */
    public final CaptureStatus m157507S0() {
        return this.f179913c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public NewCapturedTypeConstructor mo156539J0() {
        return this.f179914d;
    }

    /* JADX INFO: renamed from: U0 */
    public final UnwrappedType m157509U0() {
        return this.f179915f;
    }

    /* JADX INFO: renamed from: V0 */
    public final boolean m157510V0() {
        return this.f179918i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.SimpleType
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public NewCapturedType mo153881N0(boolean z2) {
        return new NewCapturedType(this.f179913c, mo156539J0(), this.f179915f, mo156538I0(), z2, false, 32, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public NewCapturedType mo157098T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        CaptureStatus captureStatus = this.f179913c;
        NewCapturedTypeConstructor newCapturedTypeConstructorM157517k = mo156539J0().mo152895a(kotlinTypeRefiner);
        UnwrappedType unwrappedType = this.f179915f;
        return new NewCapturedType(captureStatus, newCapturedTypeConstructorM157517k, unwrappedType != null ? kotlinTypeRefiner.mo157160a(unwrappedType).mo157219M0() : null, mo156538I0(), mo153952K0(), false, 32, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: q */
    public MemberScope mo153889q() {
        return ErrorUtils.m157575a(ErrorScopeKind.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }
}
