package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.compose.material3.i */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC1318i {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m13627a(TooltipState tooltipState, MutatePriority mutatePriority, Continuation continuation, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: show");
        }
        if ((i3 & 1) != 0) {
            mutatePriority = MutatePriority.Default;
        }
        return tooltipState.mo11942c(mutatePriority, continuation);
    }
}
