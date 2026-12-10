package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.foundation.gestures.d */
/* JADX INFO: loaded from: classes10.dex */
public abstract /* synthetic */ class AbstractC0651d {
    /* JADX INFO: renamed from: a */
    public static boolean m4878a(ScrollableState scrollableState) {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4879b(ScrollableState scrollableState) {
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m4880c(ScrollableState scrollableState, MutatePriority mutatePriority, Function2 function2, Continuation continuation, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scroll");
        }
        if ((i3 & 1) != 0) {
            mutatePriority = MutatePriority.Default;
        }
        return scrollableState.mo4235e(mutatePriority, function2, continuation);
    }
}
