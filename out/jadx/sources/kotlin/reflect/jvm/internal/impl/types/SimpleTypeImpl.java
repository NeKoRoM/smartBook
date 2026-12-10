package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScope;
import kotlin.reflect.jvm.internal.impl.types.error.ThrowingScope;

/* JADX INFO: loaded from: classes5.dex */
final class SimpleTypeImpl extends SimpleType {

    /* JADX INFO: renamed from: c */
    private final TypeConstructor f179819c;

    /* JADX INFO: renamed from: d */
    private final List f179820d;

    /* JADX INFO: renamed from: f */
    private final boolean f179821f;

    /* JADX INFO: renamed from: g */
    private final MemberScope f179822g;

    /* JADX INFO: renamed from: h */
    private final Function1 f179823h;

    public SimpleTypeImpl(TypeConstructor constructor, List arguments, boolean z2, MemberScope memberScope, Function1 refinedTypeFactory) {
        Intrinsics.m151744j(constructor, "constructor");
        Intrinsics.m151744j(arguments, "arguments");
        Intrinsics.m151744j(memberScope, "memberScope");
        Intrinsics.m151744j(refinedTypeFactory, "refinedTypeFactory");
        this.f179819c = constructor;
        this.f179820d = arguments;
        this.f179821f = z2;
        this.f179822g = memberScope;
        this.f179823h = refinedTypeFactory;
        if (!(mo153889q() instanceof ErrorScope) || (mo153889q() instanceof ThrowingScope)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + mo153889q() + '\n' + mo156539J0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: H0 */
    public List mo156537H0() {
        return this.f179820d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes mo156538I0() {
        return TypeAttributes.f179844c.m157306h();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: J0 */
    public TypeConstructor mo156539J0() {
        return this.f179819c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: K0 */
    public boolean mo153952K0() {
        return this.f179821f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: Q0 */
    public SimpleType mo153881N0(boolean z2) {
        if (z2 == mo153952K0()) {
            return this;
        }
        return z2 ? new NullableSimpleType(this) : new NotNullSimpleType(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: R0 */
    public SimpleType mo153883P0(TypeAttributes newAttributes) {
        Intrinsics.m151744j(newAttributes, "newAttributes");
        return newAttributes.isEmpty() ? this : new SimpleTypeWithAttributes(this, newAttributes);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public SimpleType mo157098T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        SimpleType simpleType = (SimpleType) this.f179823h.invoke(kotlinTypeRefiner);
        return simpleType == null ? this : simpleType;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: q */
    public MemberScope mo153889q() {
        return this.f179822g;
    }
}
