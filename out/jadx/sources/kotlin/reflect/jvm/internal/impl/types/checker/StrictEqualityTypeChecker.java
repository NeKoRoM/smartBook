package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.AbstractStrictEqualityTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;

/* JADX INFO: loaded from: classes10.dex */
public final class StrictEqualityTypeChecker {

    /* JADX INFO: renamed from: a */
    public static final StrictEqualityTypeChecker f179938a = new StrictEqualityTypeChecker();

    private StrictEqualityTypeChecker() {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m157531a(UnwrappedType a3, UnwrappedType b3) {
        Intrinsics.m151744j(a3, "a");
        Intrinsics.m151744j(b3, "b");
        return AbstractStrictEqualityTypeChecker.f179729a.m157113b(SimpleClassicTypeSystemContext.f179937a, a3, b3);
    }
}
