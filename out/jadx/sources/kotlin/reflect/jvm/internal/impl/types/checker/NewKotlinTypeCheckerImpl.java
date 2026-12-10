package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;

/* JADX INFO: loaded from: classes13.dex */
public final class NewKotlinTypeCheckerImpl implements NewKotlinTypeChecker {

    /* JADX INFO: renamed from: c */
    private final KotlinTypeRefiner f179932c;

    /* JADX INFO: renamed from: d */
    private final KotlinTypePreparator f179933d;

    /* JADX INFO: renamed from: e */
    private final OverridingUtil f179934e;

    public NewKotlinTypeCheckerImpl(KotlinTypeRefiner kotlinTypeRefiner, KotlinTypePreparator kotlinTypePreparator) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        Intrinsics.m151744j(kotlinTypePreparator, "kotlinTypePreparator");
        this.f179932c = kotlinTypeRefiner;
        this.f179933d = kotlinTypePreparator;
        OverridingUtil overridingUtilM156415m = OverridingUtil.m156415m(mo157522c());
        Intrinsics.m151743i(overridingUtilM156415m, "createWithTypeRefiner(kotlinTypeRefiner)");
        this.f179934e = overridingUtilM156415m;
    }

    public /* synthetic */ NewKotlinTypeCheckerImpl(KotlinTypeRefiner kotlinTypeRefiner, KotlinTypePreparator kotlinTypePreparator, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(kotlinTypeRefiner, (i3 & 2) != 0 ? KotlinTypePreparator.Default.f179910a : kotlinTypePreparator);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker
    /* JADX INFO: renamed from: a */
    public boolean mo157492a(KotlinType a3, KotlinType b3) {
        Intrinsics.m151744j(a3, "a");
        Intrinsics.m151744j(b3, "b");
        return m157524e(ClassicTypeCheckerStateKt.m157419b(false, false, null, m157525f(), mo157522c(), 6, null), a3.mo157219M0(), b3.mo157219M0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker
    /* JADX INFO: renamed from: b */
    public OverridingUtil mo157521b() {
        return this.f179934e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker
    /* JADX INFO: renamed from: c */
    public KotlinTypeRefiner mo157522c() {
        return this.f179932c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker
    /* JADX INFO: renamed from: d */
    public boolean mo157493d(KotlinType subtype, KotlinType supertype) {
        Intrinsics.m151744j(subtype, "subtype");
        Intrinsics.m151744j(supertype, "supertype");
        return m157526g(ClassicTypeCheckerStateKt.m157419b(true, false, null, m157525f(), mo157522c(), 6, null), subtype.mo157219M0(), supertype.mo157219M0());
    }

    /* JADX INFO: renamed from: e */
    public final boolean m157524e(TypeCheckerState typeCheckerState, UnwrappedType a3, UnwrappedType b3) {
        Intrinsics.m151744j(typeCheckerState, "<this>");
        Intrinsics.m151744j(a3, "a");
        Intrinsics.m151744j(b3, "b");
        return AbstractTypeChecker.f179734a.m157135k(typeCheckerState, a3, b3);
    }

    /* JADX INFO: renamed from: f */
    public KotlinTypePreparator m157525f() {
        return this.f179933d;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m157526g(TypeCheckerState typeCheckerState, UnwrappedType subType, UnwrappedType superType) {
        Intrinsics.m151744j(typeCheckerState, "<this>");
        Intrinsics.m151744j(subType, "subType");
        Intrinsics.m151744j(superType, "superType");
        return AbstractTypeChecker.m157130t(AbstractTypeChecker.f179734a, typeCheckerState, subType, superType, false, 8, null);
    }
}
