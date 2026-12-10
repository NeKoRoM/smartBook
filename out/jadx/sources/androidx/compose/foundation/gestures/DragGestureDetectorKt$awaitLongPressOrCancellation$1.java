package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", m151441f = "DragGestureDetector.kt", m151442l = {898}, m151443m = "awaitLongPressOrCancellation-rnUCldI")
final class DragGestureDetectorKt$awaitLongPressOrCancellation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6463l;

    /* JADX INFO: renamed from: m */
    Object f6464m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f6465n;

    /* JADX INFO: renamed from: o */
    int f6466o;

    DragGestureDetectorKt$awaitLongPressOrCancellation$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6465n = obj;
        this.f6466o |= Integer.MIN_VALUE;
        return DragGestureDetectorKt.m4584f(null, 0L, this);
    }
}
