package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor;

/* JADX INFO: loaded from: classes6.dex */
public final class CapturedTypeConstructorImpl implements CapturedTypeConstructor {

    /* JADX INFO: renamed from: a */
    private final TypeProjection f179230a;

    /* JADX INFO: renamed from: b */
    private NewCapturedTypeConstructor f179231b;

    public CapturedTypeConstructorImpl(TypeProjection projection) {
        Intrinsics.m151744j(projection, "projection");
        this.f179230a = projection;
        mo156543c().mo157264c();
        Variance variance = Variance.INVARIANT;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructor
    /* JADX INFO: renamed from: c */
    public TypeProjection mo156543c() {
        return this.f179230a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ ClassifierDescriptor mo152538d() {
        return (ClassifierDescriptor) m156544f();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: e */
    public boolean mo152539e() {
        return false;
    }

    /* JADX INFO: renamed from: f */
    public Void m156544f() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final NewCapturedTypeConstructor m156545g() {
        return this.f179231b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    public List getParameters() {
        return CollectionsKt.m151042n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public CapturedTypeConstructorImpl mo152895a(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        TypeProjection typeProjectionMo157262a = mo156543c().mo157262a(kotlinTypeRefiner);
        Intrinsics.m151743i(typeProjectionMo157262a, "projection.refine(kotlinTypeRefiner)");
        return new CapturedTypeConstructorImpl(typeProjectionMo157262a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: i */
    public Collection mo152897i() {
        KotlinType type = mo156543c().mo157264c() == Variance.OUT_VARIANCE ? mo156543c().getType() : mo152898o().m152426I();
        Intrinsics.m151743i(type, "if (projection.projectio… builtIns.nullableAnyType");
        return CollectionsKt.m151033e(type);
    }

    /* JADX INFO: renamed from: j */
    public final void m156547j(NewCapturedTypeConstructor newCapturedTypeConstructor) {
        this.f179231b = newCapturedTypeConstructor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: o */
    public KotlinBuiltIns mo152898o() {
        KotlinBuiltIns kotlinBuiltInsMo152898o = mo156543c().getType().mo156539J0().mo152898o();
        Intrinsics.m151743i(kotlinBuiltInsMo152898o, "projection.type.constructor.builtIns");
        return kotlinBuiltInsMo152898o;
    }

    public String toString() {
        return "CapturedTypeConstructor(" + mo156543c() + ')';
    }
}
