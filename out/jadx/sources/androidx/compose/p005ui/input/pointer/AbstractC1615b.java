package androidx.compose.p005ui.input.pointer;

import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.compose.ui.input.pointer.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class AbstractC1615b {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m19519a(AwaitPointerEventScope awaitPointerEventScope, PointerEventPass pointerEventPass, Continuation continuation, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: awaitPointerEvent");
        }
        if ((i3 & 1) != 0) {
            pointerEventPass = PointerEventPass.Main;
        }
        return awaitPointerEventScope.mo19267k1(pointerEventPass, continuation);
    }
}
