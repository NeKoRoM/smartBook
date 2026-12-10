package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.foundation.gestures.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC0650c {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m4877a(DraggableState draggableState, MutatePriority mutatePriority, Function2 function2, Continuation continuation, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drag");
        }
        if ((i3 & 1) != 0) {
            mutatePriority = MutatePriority.Default;
        }
        return draggableState.mo4552b(mutatePriority, function2, continuation);
    }
}
