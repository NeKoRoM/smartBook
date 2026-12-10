package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;

/* JADX INFO: loaded from: classes4.dex */
public final class ClassicTypeCheckerStateKt {
    /* JADX INFO: renamed from: a */
    public static final TypeCheckerState m157418a(boolean z2, boolean z3, ClassicTypeSystemContext typeSystemContext, KotlinTypePreparator kotlinTypePreparator, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(typeSystemContext, "typeSystemContext");
        Intrinsics.m151744j(kotlinTypePreparator, "kotlinTypePreparator");
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new TypeCheckerState(z2, z3, true, typeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ TypeCheckerState m157419b(boolean z2, boolean z3, ClassicTypeSystemContext classicTypeSystemContext, KotlinTypePreparator kotlinTypePreparator, KotlinTypeRefiner kotlinTypeRefiner, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z3 = true;
        }
        if ((i3 & 4) != 0) {
            classicTypeSystemContext = SimpleClassicTypeSystemContext.f179937a;
        }
        if ((i3 & 8) != 0) {
            kotlinTypePreparator = KotlinTypePreparator.Default.f179910a;
        }
        if ((i3 & 16) != 0) {
            kotlinTypeRefiner = KotlinTypeRefiner.Default.f179911a;
        }
        return m157418a(z2, z3, classicTypeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
    }
}
