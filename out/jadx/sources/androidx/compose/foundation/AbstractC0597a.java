package androidx.compose.foundation;

import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.compose.foundation.a */
/* JADX INFO: loaded from: classes12.dex */
public abstract /* synthetic */ class AbstractC0597a {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m4257a(BasicTooltipState basicTooltipState, MutatePriority mutatePriority, Continuation continuation, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: show");
        }
        if ((i3 & 1) != 0) {
            mutatePriority = MutatePriority.Default;
        }
        return basicTooltipState.mo3873c(mutatePriority, continuation);
    }
}
