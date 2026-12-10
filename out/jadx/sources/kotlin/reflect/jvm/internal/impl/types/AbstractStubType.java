package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractStubType extends SimpleType {

    /* JADX INFO: renamed from: g */
    public static final Companion f179730g = new Companion(null);

    /* JADX INFO: renamed from: c */
    private final NewTypeVariableConstructor f179731c;

    /* JADX INFO: renamed from: d */
    private final boolean f179732d;

    /* JADX INFO: renamed from: f */
    private final MemberScope f179733f;

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AbstractStubType(NewTypeVariableConstructor originalTypeVariable, boolean z2) {
        Intrinsics.m151744j(originalTypeVariable, "originalTypeVariable");
        this.f179731c = originalTypeVariable;
        this.f179732d = z2;
        this.f179733f = ErrorUtils.m157576b(ErrorScopeKind.STUB_TYPE_SCOPE, originalTypeVariable.toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: H0 */
    public List mo156537H0() {
        return CollectionsKt.m151042n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes mo156538I0() {
        return TypeAttributes.f179844c.m157306h();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: K0 */
    public boolean mo153952K0() {
        return this.f179732d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: Q0 */
    public SimpleType mo153881N0(boolean z2) {
        return z2 == mo153952K0() ? this : mo157115T0(z2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: R0 */
    public SimpleType mo153883P0(TypeAttributes newAttributes) {
        Intrinsics.m151744j(newAttributes, "newAttributes");
        return this;
    }

    /* JADX INFO: renamed from: S0 */
    public final NewTypeVariableConstructor m157114S0() {
        return this.f179731c;
    }

    /* JADX INFO: renamed from: T0 */
    public abstract AbstractStubType mo157115T0(boolean z2);

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public AbstractStubType mo157098T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: q */
    public MemberScope mo153889q() {
        return this.f179733f;
    }
}
