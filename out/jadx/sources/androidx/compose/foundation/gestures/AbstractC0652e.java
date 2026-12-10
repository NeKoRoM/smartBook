package androidx.compose.foundation.gestures;

import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.compose.foundation.gestures.e */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class AbstractC0652e {
    /* JADX INFO: renamed from: a */
    public static Object m4881a(TargetedFlingBehavior targetedFlingBehavior, ScrollScope scrollScope, float f3, Continuation continuation) {
        return m4882b(targetedFlingBehavior, scrollScope, f3, continuation);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m4882b(TargetedFlingBehavior targetedFlingBehavior, ScrollScope scrollScope, float f3, Continuation continuation) {
        return targetedFlingBehavior.mo4815a(scrollScope, f3, TargetedFlingBehaviorKt.f6982a, continuation);
    }
}
