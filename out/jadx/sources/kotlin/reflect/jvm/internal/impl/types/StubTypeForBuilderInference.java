package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import kotlin.reflect.jvm.internal.impl.types.model.StubTypeMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class StubTypeForBuilderInference extends AbstractStubType implements StubTypeMarker {

    /* JADX INFO: renamed from: h */
    private final TypeConstructor f179832h;

    /* JADX INFO: renamed from: i */
    private final MemberScope f179833i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StubTypeForBuilderInference(NewTypeVariableConstructor originalTypeVariable, boolean z2, TypeConstructor constructor) {
        super(originalTypeVariable, z2);
        Intrinsics.m151744j(originalTypeVariable, "originalTypeVariable");
        Intrinsics.m151744j(constructor, "constructor");
        this.f179832h = constructor;
        this.f179833i = originalTypeVariable.mo152898o().m152443i().mo153889q();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: J0 */
    public TypeConstructor mo156539J0() {
        return this.f179832h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractStubType
    /* JADX INFO: renamed from: T0 */
    public AbstractStubType mo157115T0(boolean z2) {
        return new StubTypeForBuilderInference(m157114S0(), z2, mo156539J0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractStubType, kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: q */
    public MemberScope mo153889q() {
        return this.f179833i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.SimpleType
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Stub (BI): ");
        sb.append(m157114S0());
        sb.append(mo153952K0() ? "?" : "");
        return sb.toString();
    }
}
