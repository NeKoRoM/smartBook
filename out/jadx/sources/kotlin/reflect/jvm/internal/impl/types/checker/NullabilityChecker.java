package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.AbstractNullabilityChecker;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;

/* JADX INFO: loaded from: classes11.dex */
public final class NullabilityChecker {

    /* JADX INFO: renamed from: a */
    public static final NullabilityChecker f179935a = new NullabilityChecker();

    private NullabilityChecker() {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m157528a(UnwrappedType type) {
        Intrinsics.m151744j(type, "type");
        return AbstractNullabilityChecker.f179728a.m157108a(SimpleClassicTypeSystemContext.f179937a.m157530G0(false, true), FlexibleTypesKt.m157204c(type), TypeCheckerState.SupertypesPolicy.LowerIfFlexible.f179861a);
    }
}
